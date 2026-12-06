package id.neotica.neotica.pages.photobooth

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.retroBevel
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.Position
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.Img
import org.jetbrains.compose.web.dom.Video
import org.w3c.dom.CanvasRenderingContext2D
import org.w3c.dom.HTMLCanvasElement
import org.w3c.dom.HTMLVideoElement
import kotlin.js.json
import kotlin.math.min

private fun Modifier.retroPanel(): Modifier = this
    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
    .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 90))
    .borderRadius(4.px)
    .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))

private fun Modifier.retroChoiceButton(selected: Boolean): Modifier =
    if (selected) {
        this
            .retroBevel(RetroColor.babyBlue)
            .color(NeoColor.backgroundPrimary)
            .fontWeight(FontWeight.Bold)
    } else {
        this
            .backgroundColor(NeoColor.backgroundPrimaryTransparent)
            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 120))
            .borderRadius(4.px)
            .color(RetroColor.cream)
    }
        .fontFamily("VT323", "monospace")
        .cursor(Cursor.Pointer)

@Composable
fun SetupStage(
    selectedFrame: FrameType,
    selectedTimer: Int,
    onSelectFrame: (FrameType) -> Unit,
    onSelectTimer: (Int) -> Unit,
    onStart: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .maxWidth(600.px)
            .retroPanel()
            .padding(1.5.cssRem)
            .gap(1.5.cssRem)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().gap(0.75.cssRem)
        ) {
            SpanText(
                text = "\u2726  Choose your frame layout  \u2726",
                modifier = Modifier
                    .color(RetroColor.skyBlue)
                    .fontSize(1.3.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .textAlign(TextAlign.Center)
            )
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth().gap(0.8.cssRem).flexWrap(FlexWrap.Wrap)
            ) {
                FrameType.entries.forEach { frame ->
                    Button(
                        attrs = Modifier
                            .retroChoiceButton(selected = selectedFrame == frame)
                            .padding(leftRight = 1.2.cssRem, topBottom = 0.65.cssRem)
                            .fontSize(1.1.cssRem)
                            .onClick { onSelectFrame(frame) }
                            .toAttrs()
                    ) {
                        SpanText(frame.label)
                    }
                }
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().gap(0.75.cssRem)
        ) {
            SpanText(
                text = "\u2726  Capture Timer  \u2726",
                modifier = Modifier
                    .color(RetroColor.skyBlue)
                    .fontSize(1.3.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .textAlign(TextAlign.Center)
            )
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth().gap(0.8.cssRem).flexWrap(FlexWrap.Wrap)
            ) {
                listOf(0, 3, 5).forEach { time ->
                    Button(
                        attrs = Modifier
                            .retroChoiceButton(selected = selectedTimer == time)
                            .padding(leftRight = 1.4.cssRem, topBottom = 0.6.cssRem)
                            .fontSize(1.1.cssRem)
                            .onClick { onSelectTimer(time) }
                            .toAttrs()
                    ) {
                        SpanText(if (time == 0) "Off" else "${time}s")
                    }
                }
            }
        }

        Button(
            attrs = Modifier
                .retroBevel(RetroColor.skyBlue)
                .color(NeoColor.backgroundPrimary)
                .padding(leftRight = 2.cssRem, topBottom = 0.75.cssRem)
                .fontFamily("VT323", "monospace")
                .fontSize(1.3.cssRem)
                .fontWeight(FontWeight.Bold)
                .cursor(Cursor.Pointer)
                .onClick { onStart() }
                .toAttrs()
        ) {
            SpanText("Start Camera 📸")
        }
    }
}

@Composable
fun CaptureStage(
    frameType: FrameType,
    capturedCount: Int,
    timerSeconds: Int,
    onVideoReady: (HTMLVideoElement) -> Unit,
    onCapture: (String) -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    var countdown by remember { mutableStateOf<Int?>(null) }
    var showBlink by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .maxWidth(420.px)
            .retroPanel()
            .padding(1.4.cssRem)
            .gap(1.2.cssRem)
    ) {
        SpanText(
            text = "Photo ${capturedCount + 1} of ${frameType.slots}",
            modifier = Modifier
                .color(RetroColor.babyBlue)
                .fontSize(1.6.cssRem)
                .fontWeight(FontWeight.Bold)
                .textShadow(2.px, 2.px, color = RetroColor.navy.copy(alpha = 200))
        )

        Row(
            modifier = Modifier.gap(0.45.cssRem),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (slot in 0 until frameType.slots) {
                val color = when {
                    slot < capturedCount -> RetroColor.cyan
                    slot == capturedCount -> RetroColor.babyBlue
                    else -> RetroColor.steelBlue.copy(alpha = 70)
                }
                Box(
                    modifier = Modifier
                        .size(12.px)
                        .backgroundColor(color)
                        .border(1.px, LineStyle.Solid, RetroColor.navy)
                        .borderRadius(2.px)
                )
            }
        }

        Box(
            modifier = Modifier
                .width(300.px)
                .height(400.px)
                .backgroundColor(Colors.Black)
                .border(3.px, LineStyle.Solid, RetroColor.steelBlue)
                .borderRadius(4.px)
                .overflow(Overflow.Hidden)
                .position(Position.Relative)
                .boxShadow(3.px, 3.px, color = Color.rgb(0, 0, 0).copy(alpha = 140)),
            contentAlignment = Alignment.Center
        ) {
            Video(
                attrs = Modifier
                    .fillMaxSize()
                    .objectFit(ObjectFit.Cover)
                    .toAttrs {
                        attr("autoplay", "true")
                        attr("playsinline", "true")
                        ref { video ->
                            onVideoReady(video)
                            window.navigator.asDynamic().mediaDevices.getUserMedia(json("video" to true))
                                .then { stream -> video.srcObject = stream }
                            onDispose { }
                        }
                    }
            )

            if (countdown != null) {
                SpanText(
                    text = countdown.toString(),
                    modifier = Modifier
                        .color(RetroColor.cream)
                        .fontSize(5.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .textShadow(4.px, 4.px, color = RetroColor.navy)
                )
            }

            if (showBlink) {
                Box(modifier = Modifier.fillMaxSize().backgroundColor(Colors.White))
            }
        }

        Button(
            attrs = Modifier
                .retroBevel(if (countdown == null) RetroColor.babyBlue else RetroColor.steelBlue.copy(alpha = 120))
                .color(NeoColor.backgroundPrimary)
                .padding(leftRight = 2.6.cssRem, topBottom = 0.75.cssRem)
                .fontFamily("VT323", "monospace")
                .fontSize(1.4.cssRem)
                .fontWeight(FontWeight.Bold)
                .cursor(if (countdown == null) Cursor.Pointer else Cursor.NotAllowed)
                .onClick {
                    if (countdown != null) return@onClick

                    coroutineScope.launch {
                        if (timerSeconds > 0) {
                            for (i in timerSeconds downTo 1) {
                                countdown = i
                                delay(1000)
                            }
                        }
                        countdown = null

                        showBlink = true
                        delay(100)
                        showBlink = false

                        val video = document.querySelector("video") as? HTMLVideoElement
                        if (video != null) {
                            val canvas = document.createElement("canvas") as HTMLCanvasElement
                            val size = min(video.videoWidth, video.videoHeight)
                            canvas.width = size
                            canvas.height = size
                            val ctx = canvas.getContext("2d") as CanvasRenderingContext2D

                            ctx.translate(canvas.width.toDouble(), 0.0)
                            ctx.scale(-1.0, 1.0)

                            val sourceX = (video.videoWidth - size) / 2.0
                            val sourceY = (video.videoHeight - size) / 2.0

                            ctx.drawImage(
                                video,
                                sourceX, sourceY, size.toDouble(), size.toDouble(),
                                0.0, 0.0, size.toDouble(), size.toDouble()
                            )

                            val dataUrl = canvas.toDataURL("image/png")
                            onCapture(dataUrl)
                        }
                    }
                }
                .toAttrs()
        ) {
            SpanText(if (countdown == null) "📸  SNAP" else "...")
        }
    }
}

@Composable
fun DecorateStage(
    frameType: FrameType,
    photos: List<String>,
    stickers: List<String>,
    selectedSticker: String,
    placedStickers: List<PlacedSticker>,
    backgroundOptions: List<BackgroundOption>,
    selectedBackground: BackgroundOption,
    filterOptions: List<FilterOption>,
    selectedFilter: FilterOption,
    onSelectFilter: (FilterOption) -> Unit,
    onSelectBackground: (BackgroundOption) -> Unit,
    onSelectSticker: (String) -> Unit,
    onPlaceSticker: (Double, Double) -> Unit,
    onUndoSticker: () -> Unit,
    onReset: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth().maxWidth(720.px).gap(1.2.cssRem)
    ) {
        SpanText(
            text = "Decorate your strip! Select a sticker and tap the photo.",
            modifier = Modifier
                .color(RetroColor.cream)
                .fontSize(1.15.cssRem)
                .textAlign(TextAlign.Center)
        )

        // Controls Panel (Stickers, Backgrounds, Filters)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .retroPanel()
                .padding(1.1.cssRem)
                .gap(1.cssRem)
        ) {
            // Sticker Row
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth().gap(0.45.cssRem)
            ) {
                SpanText(
                    text = "Stickers",
                    modifier = Modifier.color(RetroColor.skyBlue).fontSize(1.05.cssRem).fontWeight(FontWeight.Bold)
                )
                Row(
                    modifier = Modifier.gap(0.5.cssRem).flexWrap(FlexWrap.Wrap),
                    horizontalArrangement = Arrangement.Center
                ) {
                    stickers.forEach { sticker ->
                        val selected = sticker == selectedSticker
                        Box(
                            modifier = Modifier
                                .padding(leftRight = 0.55.cssRem, topBottom = 0.35.cssRem)
                                .then(
                                    if (selected) {
                                        Modifier.retroBevel(RetroColor.babyBlue)
                                    } else {
                                        Modifier
                                            .backgroundColor(NeoColor.backgroundPrimary.copy(alpha = 180))
                                            .border(2.px, LineStyle.Solid, RetroColor.steelBlue.copy(alpha = 80))
                                            .borderRadius(4.px)
                                    }
                                )
                                .cursor(Cursor.Pointer)
                                .onClick { onSelectSticker(sticker) }
                        ) {
                            SpanText(sticker, modifier = Modifier.fontSize(1.4.cssRem))
                        }
                    }
                }
            }

            // Background Row
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth().gap(0.45.cssRem)
            ) {
                SpanText(
                    text = "Strip Background",
                    modifier = Modifier.color(RetroColor.skyBlue).fontSize(1.05.cssRem).fontWeight(FontWeight.Bold)
                )
                Row(
                    modifier = Modifier.gap(0.6.cssRem).flexWrap(FlexWrap.Wrap),
                    horizontalArrangement = Arrangement.Center
                ) {
                    backgroundOptions.forEach { option ->
                        val selected = selectedBackground == option
                        Box(
                            modifier = Modifier
                                .padding(0.25.cssRem)
                                .border(
                                    2.px,
                                    LineStyle.Solid,
                                    if (selected) RetroColor.cyan else RetroColor.steelBlue.copy(alpha = 100)
                                )
                                .borderRadius(4.px)
                                .boxShadow(2.px, 2.px, color = Color.rgb(0, 0, 0).copy(alpha = 115))
                                .cursor(Cursor.Pointer)
                                .onClick { onSelectBackground(option) }
                                .styleModifier {
                                    if (option.imageUrl != null) {
                                        property("background-image", "url(${option.imageUrl})")
                                        property("background-size", "cover")
                                        property("background-position", "center")
                                    } else {
                                        property("background-color", option.hexColor)
                                    }
                                }
                        ) {
                            SpanText(
                                text = option.name,
                                modifier = Modifier
                                    .padding(leftRight = 0.6.cssRem, topBottom = 0.25.cssRem)
                                    .fontSize(0.95.cssRem)
                                    .fontWeight(FontWeight.Bold)
                                    .styleModifier {
                                        property("color", option.textColor)
                                        property("text-shadow", "0px 1px 4px rgba(0,0,0,0.8)")
                                    }
                            )
                        }
                    }
                }
            }

            // Photo Filter Row
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth().gap(0.45.cssRem)
            ) {
                SpanText(
                    text = "Photo Filter",
                    modifier = Modifier.color(RetroColor.skyBlue).fontSize(1.05.cssRem).fontWeight(FontWeight.Bold)
                )
                Row(
                    modifier = Modifier.gap(0.6.cssRem).flexWrap(FlexWrap.Wrap),
                    horizontalArrangement = Arrangement.Center
                ) {
                    filterOptions.forEach { filter ->
                        Button(
                            attrs = Modifier
                                .retroChoiceButton(selected = selectedFilter == filter)
                                .padding(leftRight = 0.9.cssRem, topBottom = 0.35.cssRem)
                                .fontSize(1.cssRem)
                                .onClick { onSelectFilter(filter) }
                                .toAttrs()
                        ) {
                            SpanText(filter.name)
                        }
                    }
                }
            }
        }

        // The Strip Frame Box (shadow only — no border so click coordinates stay exact with canvas export)
        Box(
            modifier = Modifier
                .position(Position.Relative)
                .padding(24.px)
                .boxShadow(4.px, 4.px, color = Color.rgb(0, 0, 0).copy(alpha = 160))
                .cursor(Cursor.Crosshair)
                .onClick { event ->
                    val target = event.currentTarget.asDynamic()
                    val rect = target.getBoundingClientRect()
                    val x = event.clientX.toDouble() - (rect.left as Double)
                    val y = event.clientY.toDouble() - (rect.top as Double)
                    onPlaceSticker(x, y)
                }
                .styleModifier {
                    if (selectedBackground.imageUrl != null) {
                        property("background-image", "url(${selectedBackground.imageUrl})")
                        property("background-size", "cover")
                        property("background-position", "center")
                    } else {
                        property("background-color", selectedBackground.hexColor)
                        property("background-image", "none")
                    }
                }
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (frameType == FrameType.GRID_4) {
                    Column(modifier = Modifier.gap(10.px)) {
                        Row(modifier = Modifier.gap(10.px)) {
                            PhotoSlot(photos.getOrNull(0), 150, selectedFilter.cssValue)
                            PhotoSlot(photos.getOrNull(1), 150, selectedFilter.cssValue)
                        }
                        Row(modifier = Modifier.gap(10.px)) {
                            PhotoSlot(photos.getOrNull(2), 150, selectedFilter.cssValue)
                            PhotoSlot(photos.getOrNull(3), 150, selectedFilter.cssValue)
                        }
                    }
                } else {
                    Column(modifier = Modifier.gap(10.px)) {
                        photos.forEach { photoData ->
                            PhotoSlot(photoData, 200, selectedFilter.cssValue)
                        }
                    }
                }

                SpanText(
                    text = "neotica.id",
                    modifier = Modifier
                        .margin(top = 16.px)
                        .fontSize(1.2.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .styleModifier {
                            property("color", selectedBackground.textColor)
                            property("font-family", "monospace")
                        }
                )
            }

            placedStickers.forEach { sticker ->
                SpanText(
                    text = sticker.emoji,
                    modifier = Modifier
                        .position(Position.Absolute)
                        .left((sticker.x - 16.0).px)
                        .top((sticker.y - 16.0).px)
                        .fontSize(2.cssRem)
                        .styleModifier {
                            property("pointer-events", "none")
                        }
                )
            }
        }

        // Action Buttons
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth().gap(0.9.cssRem).flexWrap(FlexWrap.Wrap)
        ) {
            Button(
                attrs = Modifier
                    .retroBevel(RetroColor.steelBlue)
                    .color(NeoColor.backgroundPrimary)
                    .padding(leftRight = 1.2.cssRem, topBottom = 0.6.cssRem)
                    .fontFamily("VT323", "monospace")
                    .fontSize(1.15.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .cursor(Cursor.Pointer)
                    .onClick { onUndoSticker() }
                    .toAttrs()
            ) { SpanText("Undo ↩️") }

            Button(
                attrs = Modifier
                    .retroBevel(RetroColor.babyBlue)
                    .color(NeoColor.backgroundPrimary)
                    .padding(leftRight = 1.6.cssRem, topBottom = 0.6.cssRem)
                    .fontFamily("VT323", "monospace")
                    .fontSize(1.2.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .cursor(Cursor.Pointer)
                    .onClick { downloadPhotobooth(frameType, photos, placedStickers, selectedBackground, selectedFilter) }
                    .toAttrs()
            ) { SpanText("Download 💾") }

            Button(
                attrs = Modifier
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(2.px, LineStyle.Solid, RetroColor.steelBlue)
                    .borderRadius(4.px)
                    .color(RetroColor.cream)
                    .padding(leftRight = 1.2.cssRem, topBottom = 0.6.cssRem)
                    .fontFamily("VT323", "monospace")
                    .fontSize(1.15.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .cursor(Cursor.Pointer)
                    .onClick { onReset() }
                    .toAttrs()
            ) { SpanText("Start Over 🔄") }
        }
    }
}

@Composable
private fun PhotoSlot(dataUrl: String?, sizePx: Int, filterCss: String) {
    if (dataUrl != null) {
        Img(
            src = dataUrl,
            attrs = Modifier
                .width(sizePx.px)
                .height(sizePx.px)
                .objectFit(ObjectFit.Cover)
                .backgroundColor(Colors.Black)
                .styleModifier { property("filter", filterCss) }
                .toAttrs()
        )
    } else {
        Box(modifier = Modifier.width(sizePx.px).height(sizePx.px).backgroundColor(Colors.LightGray))
    }
}