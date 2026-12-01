package id.neotica.neotica.pages.photobooth

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.NeoColor
import id.neotica.neotica.components.layouts.NeoLayoutData
import id.neotica.neotica.components.retro.RainbowDivider
import id.neotica.neotica.components.retro.RetroColor
import id.neotica.neotica.components.retro.StarfieldStars
import id.neotica.neotica.components.retro.retroBevel
import id.neotica.neotica.pages.photobooth.res.pbBackgroundList
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.w3c.dom.HTMLVideoElement

@InitRoute
fun initPhotoboothPage(ctx: InitRouteContext) {
    ctx.data.add(NeoLayoutData("NeoBooth \u2014 Photobooth | Neotica.id", "/photobooth"))
}

@Page(routeOverride = "/photobooth")
@Composable
@Layout(".components.layouts.NeoPageLayout")
fun PhotoboothPage() {
    var currentStage by remember { mutableStateOf(0) }
    var selectedFrame by remember { mutableStateOf(FrameType.STRIP_3) }
    var timerSeconds by remember { mutableStateOf(3) }

    var capturedPhotos by remember { mutableStateOf(listOf<String>()) }
    var videoElement by remember { mutableStateOf<HTMLVideoElement?>(null) }

    var selectedSticker by remember { mutableStateOf("✨") }
    var placedStickers by remember { mutableStateOf(listOf<PlacedSticker>()) }

    // Background options for the final strip
    val backgroundOptions = remember { pbBackgroundList }
    var selectedBackground by remember { mutableStateOf(backgroundOptions.first()) }

    val stickers = listOf("✨", "💖", "✌️", "🕶️", "👑", "🔥", "🌸", "⭐")

    val filterOptions = remember {
        listOf(
            FilterOption("Normal", "none"),
            FilterOption("B&W", "grayscale(100%)"),
            FilterOption("Sepia", "sepia(100%)"),
            FilterOption("Vintage", "sepia(50%) contrast(120%) saturate(80%)"),
            FilterOption("Cool", "hue-rotate(180deg) saturate(120%)")
        )
    }
    var selectedFilter by remember { mutableStateOf(filterOptions.first()) }

    DisposableEffect(currentStage) {
        onDispose {
            if (currentStage != 1) {
                val tracks = videoElement?.srcObject.asDynamic()?.getTracks()
                if (tracks != null) {
                    for (i in 0 until (tracks.length as Int)) {
                        tracks[i].stop()
                    }
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .background {
                color(NeoColor.backgroundPrimary)
                image(StarfieldStars)
            }
            .fillMaxSize()
            .padding(leftRight = 1.5.cssRem, topBottom = 1.2.cssRem)
            .overflow(Overflow.Auto)
            .gap(1.4.cssRem)
            .fontFamily("VT323", "monospace"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().gap(0.35.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SpanText(
                text = "\u2726  NeoBooth  \u2726",
                modifier = Modifier
                    .fontSize(2.6.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .color(RetroColor.babyBlue)
                    .textAlign(TextAlign.Center)
                    .textShadow(3.px, 3.px, color = RetroColor.navy.copy(alpha = 200))
            )
            SpanText(
                text = "Retro Browser Photobooth \u00B7 Snap, Stick & Save",
                modifier = Modifier
                    .fontSize(1.1.cssRem)
                    .color(RetroColor.cyan)
                    .textAlign(TextAlign.Center)
            )
        }

        StageStepper(currentStage)

        RainbowDivider()

        when (currentStage) {
            0 -> SetupStage(
                selectedFrame = selectedFrame,
                selectedTimer = timerSeconds,
                onSelectFrame = { selectedFrame = it },
                onSelectTimer = { timerSeconds = it },
                onStart = {
                    capturedPhotos = emptyList()
                    placedStickers = emptyList()
                    currentStage = 1
                }
            )
            1 -> CaptureStage(
                frameType = selectedFrame,
                capturedCount = capturedPhotos.size,
                timerSeconds = timerSeconds,
                onVideoReady = { videoElement = it },
                onCapture = { photoDataUrl ->
                    capturedPhotos = capturedPhotos + photoDataUrl
                    if (capturedPhotos.size >= selectedFrame.slots) {
                        currentStage = 2
                    }
                }
            )
            2 -> DecorateStage(
                frameType = selectedFrame,
                photos = capturedPhotos,
                stickers = stickers,
                selectedSticker = selectedSticker,
                placedStickers = placedStickers,
                backgroundOptions = backgroundOptions,
                selectedBackground = selectedBackground,
                filterOptions = filterOptions,
                selectedFilter = selectedFilter,
                onSelectFilter = { selectedFilter = it },
                onSelectBackground = { selectedBackground = it },
                onSelectSticker = { selectedSticker = it },
                onPlaceSticker = { x, y ->
                    placedStickers = placedStickers + PlacedSticker(selectedSticker, x, y)
                },
                onUndoSticker = {
                    if (placedStickers.isNotEmpty()) placedStickers = placedStickers.dropLast(1)
                },
                onReset = { currentStage = 0 }
            )
        }
    }
}

@Composable
private fun StageStepper(currentStage: Int) {
    val steps = listOf("1. Setup", "2. Capture", "3. Decorate")
    Row(
        modifier = Modifier.gap(0.6.cssRem).flexWrap(FlexWrap.Wrap),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        steps.forEachIndexed { index, label ->
            val active = index == currentStage
            val completed = index < currentStage
            val chipModifier = if (active) {
                Modifier
                    .retroBevel(RetroColor.babyBlue)
                    .padding(leftRight = 0.8.cssRem, topBottom = 0.25.cssRem)
            } else {
                Modifier
                    .backgroundColor(NeoColor.backgroundPrimaryTransparent)
                    .border(
                        2.px,
                        LineStyle.Solid,
                        if (completed) RetroColor.skyBlue.copy(alpha = 140) else RetroColor.steelBlue.copy(alpha = 80)
                    )
                    .borderRadius(4.px)
                    .padding(leftRight = 0.8.cssRem, topBottom = 0.25.cssRem)
            }
            Box(modifier = chipModifier) {
                SpanText(
                    text = if (completed) "\u2713 $label" else label,
                    modifier = Modifier
                        .fontSize(0.95.cssRem)
                        .fontWeight(FontWeight.Bold)
                        .color(
                            when {
                                active -> NeoColor.backgroundPrimary
                                completed -> RetroColor.skyBlue
                                else -> RetroColor.cream.copy(alpha = 180)
                            }
                        )
                )
            }
        }
    }
}