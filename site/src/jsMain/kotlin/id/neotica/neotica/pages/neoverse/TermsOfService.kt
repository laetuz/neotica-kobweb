package id.neotica.neotica.pages.neoverse

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.css.Overflow
import com.varabyte.kobweb.compose.css.TextDecorationLine
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UncoloredLinkVariant
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import id.neotica.neotica.components.layouts.EcosystemHeaderBar
import id.neotica.neotica.components.layouts.EcosystemPortalFooter
import id.neotica.neotica.components.layouts.EcosystemTheme
import id.neotica.neotica.components.layouts.injectEcosystemHead
import id.neotica.neotica.components.retro.RetroColor
import kotlinx.browser.document
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.FlexWrap
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.dom.A
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

private const val TOS_META_TITLE = "Terms of Service \u2014 Neoverse"
private const val CONTACT_EMAIL = "laetuzg@gmail.com"

private sealed interface TosBlock {
    data class Paragraph(val text: String) : TosBlock
    data class BulletList(val items: List<String>) : TosBlock
    data object PrivacyPolicyLink : TosBlock
    data object AcceptingWithEmail : TosBlock
    data object ContactWithEmail : TosBlock
}

private data class TosSection(
    val number: Int,
    val id: String,
    val title: String,
    val blocks: List<TosBlock>,
)

private val TosSections = listOf(
    TosSection(
        number = 1,
        id = "accepting-these-terms",
        title = "Accepting these Terms",
        blocks = listOf(TosBlock.AcceptingWithEmail)
    ),
    TosSection(
        number = 2,
        id = "changes-to-these-terms",
        title = "Changes to these Terms",
        blocks = listOf(
            TosBlock.Paragraph("We reserve the right to modify these Terms at any time. For instance, we may need to change these Terms if we come out with a new feature or for some other reason."),
            TosBlock.Paragraph("Whenever we make changes to these Terms, the changes becomes effective after we post such revised Terms (indicated by revising the date at the top of these Terms) or upon your acceptance if we provide a mechanism for your immediate acceptance of the revised Terms (such as a click-through confirmation or acceptance button). It is your responsibility to check on Neoverse\u2019s Terms and Conditions periodically for changes to these Terms."),
            TosBlock.Paragraph("If you continue to use the Service after the revised Terms go into effect, then you have accepted the changes to these Terms.")
        )
    ),
    TosSection(
        number = 3,
        id = "privacy-policy",
        title = "Privacy Policy",
        blocks = listOf(TosBlock.PrivacyPolicyLink)
    ),
    TosSection(
        number = 4,
        id = "eligibility",
        title = "Eligibility",
        blocks = listOf(
            TosBlock.Paragraph("To use Neoverse, you must:"),
            TosBlock.BulletList(
                listOf(
                    "Be at least 18 years old, or the legal age of majority in your jurisdiction.",
                    "Have the legal capacity to enter into a binding agreement.",
                    "Not be prohibited from using the Service under any applicable law."
                )
            ),
            TosBlock.Paragraph("By using the Service, you represent and warrant that you meet these requirements. If you are under 18, you may not create an account or use the Service.")
        )
    ),
    TosSection(
        number = 5,
        id = "third-party-services",
        title = "Third-Party Services",
        blocks = listOf(
            TosBlock.Paragraph("We may integrate with or link to third-party websites or services. These are governed by their own terms and policies. You are responsible for reviewing them.")
        )
    ),
    TosSection(
        number = 6,
        id = "creating-accounts",
        title = "Creating Accounts",
        blocks = listOf(
            TosBlock.Paragraph("When you create an account or log in, you must keep your credentials secure. You're responsible for all activity under your account."),
            TosBlock.Paragraph("If you discover or suspect any Service security breaches, please let us know as soon as possible.")
        )
    ),
    TosSection(
        number = 7,
        id = "your-content-and-conduct",
        title = "Your Content & Conduct",
        blocks = listOf(
            TosBlock.Paragraph("Our Service allows you and other users to post, link and otherwise make available content. You are responsible for the content that you make available to the Service, including its legality, reliability, and appropriateness."),
            TosBlock.Paragraph("When you post, link or otherwise make available content to the Service, you grant us the right and license to use, reproduce, modify, publicly perform, publicly display and distribute your content on or through the Service. We may format your content for display throughout the Service, but we will not edit or revise the substance of your content itself."),
            TosBlock.Paragraph("Aside from our limited right to your content, you retain all of your rights to the content you post, link and otherwise make available on or through the Service. You can remove the content that you posted by deleting it. Once you delete your content, it will not appear on the Service, but copies of your deleted content may remain in our system or backups for some period of time."),
            TosBlock.Paragraph("You may not post, link and otherwise make available on or through the Service any of the following:"),
            TosBlock.BulletList(
                listOf(
                    "Content that is libelous, defamatory, bigoted, fraudulent or deceptive;",
                    "Content that is illegal or unlawful, that would otherwise create liability;",
                    "Content that may infringe or violate any patent, trademark, trade secret, copyright, right of privacy, right of publicity or other intellectual or other right of any party;",
                    "Mass or repeated promotions, political campaigning or commercial messages directed at users who do not follow you (SPAM);",
                    "Private information of any third party (e.g., addresses, phone numbers, email addresses, Social Security numbers and credit card numbers); and",
                    "Viruses, corrupted data or other harmful, disruptive or destructive files or code."
                )
            ),
            TosBlock.Paragraph("Also, you agree that you will not do any of the following in connection with the Service or other users:"),
            TosBlock.BulletList(
                listOf(
                    "Use the Service in any manner that could interfere with, disrupt, negatively affect or inhibit other users from fully enjoying the Service or that could damage, disable, overburden or impair the functioning of the Service;",
                    "Impersonate or post on behalf of any person or entity or otherwise misrepresent your affiliation with a person or entity;",
                    "Collect any personal information about other users, or intimidate, threaten, stalk or otherwise harass other users of the Service;",
                    "Create an account or post any content if you are not over 13 years of age; and",
                    "Circumvent or attempt to circumvent any filtering, security measures, rate limits or other features designed to protect the Service, users of the Service, or third parties."
                )
            )
        )
    ),
    TosSection(
        number = 8,
        id = "neoverse-materials",
        title = "Neoverse Materials",
        blocks = listOf(
            TosBlock.Paragraph("We put a lot of effort into creating the Service including, the logo and all designs, text, graphics, pictures, information and other content (excluding your content) are owned by PT Neotica Digital Solusi or licensors and are protected by copyright law."),
            TosBlock.Paragraph("You may not:"),
            TosBlock.BulletList(
                listOf(
                    "Modify, copy, or make derivative works",
                    "Scrape, reverse-engineer, or download content (except caching)",
                    "Use materials for unauthorized purposes"
                )
            ),
            TosBlock.Paragraph("Violation may result in termination of access.")
        )
    ),
    TosSection(
        number = 9,
        id = "public-domain-content",
        title = "Public Domain Content",
        blocks = listOf(
            TosBlock.Paragraph("Neoverse may display or make available content that is in the public domain, including literary works sourced from Project Gutenberg. These texts are believed to be free of known copyright restrictions and are offered as-is for reading and educational purposes. While we may reformat, paginate, or visually enhance this content, we make no claims of ownership over the original public domain works."),
            TosBlock.Paragraph("You understand that:"),
            TosBlock.BulletList(
                listOf(
                    "Public domain texts are provided without warranties of any kind, including but not limited to accuracy, completeness, or fitness for any purpose.",
                    "Any modern formatting, annotations, or additional UI features applied to public domain content remain the property of Neoverse and may not be copied or redistributed without permission.",
                    "We do not charge for access to public domain books, nor do we claim exclusive rights to their original content."
                )
            ),
            TosBlock.Paragraph("We respect the spirit and mission of Project Gutenberg and encourage users to explore their vast digital library directly.")
        )
    ),
    TosSection(
        number = 10,
        id = "hyperlinks-and-third-party-content",
        title = "Hyperlinks and Third Party Content",
        blocks = listOf(
            TosBlock.Paragraph("You may create a hyperlink to the Service. But, you may not use, frame or utilize framing techniques to enclose any of our trademarks, logos or other proprietary information without our express written consent."),
            TosBlock.Paragraph("Neotica makes no claim or representation regarding, and accepts no responsibility for third party websites accessible by hyperlink from the Service or websites linking to the Service. When you leave the Service, you should be aware that these Terms and our policies no longer govern."),
            TosBlock.Paragraph("If there is any content on the Service from you and others, we don't review, verify or authenticate it, and it may include inaccuracies or false information. We make no representations, warranties, or guarantees relating to the quality, suitability, truth, accuracy or completeness of any content contained in the Service. You acknowledge sole responsibility for and assume all risk arising from your use of or reliance on any content.")
        )
    ),
    TosSection(
        number = 11,
        id = "disclaimer-of-warranties",
        title = "Disclaimer of Warranties",
        blocks = listOf(
            TosBlock.Paragraph("THE SERVICE AND ANY OTHER SERVICE AND CONTENT INCLUDED ON OR OTHERWISE MADE AVAILABLE TO YOU THROUGH THE SERVICE ARE PROVIDED TO YOU ON AN AS IS OR AS AVAILABLE BASIS WITHOUT ANY REPRESENTATIONS OR WARRANTIES OF ANY KIND. WE DISCLAIM ANY AND ALL WARRANTIES AND REPRESENTATIONS (EXPRESS OR IMPLIED, ORAL OR WRITTEN) WITH RESPECT TO THE SERVICE AND CONTENT INCLUDED ON OR OTHERWISE MADE AVAILABLE TO YOU THROUGH THE SERVICE WHETHER ALLEGED TO ARISE BY OPERATION OF LAW, BY REASON OF CUSTOM OR USAGE IN THE TRADE, BY COURSE OF DEALING OR OTHERWISE."),
            TosBlock.Paragraph("IN NO EVENT WILL PT Neotica Digital Solusi BE LIABLE TO YOU OR ANY THIRD PARTY FOR ANY SPECIAL, INDIRECT, INCIDENTAL, EXEMPLARY OR CONSEQUENTIAL DAMAGES OF ANY KIND ARISING OUT OF OR IN CONNECTION WITH THE SERVICE OR ANY OTHER SERVICE AND/OR CONTENT INCLUDED ON OR OTHERWISE MADE AVAILABLE TO YOU THROUGH THE SERVICE, REGARDLESS OF THE FORM OF ACTION, WHETHER IN CONTRACT, TORT, STRICT LIABILITY OR OTHERWISE, EVEN IF WE HAVE BEEN ADVISED OF THE POSSIBILITY OF SUCH DAMAGES OR ARE AWARE OF THE POSSIBILITY OF SUCH DAMAGES. OUR TOTAL LIABILITY FOR ALL CAUSES OF ACTION AND UNDER ALL THEORIES OF LIABILITY WILL BE LIMITED TO THE AMOUNT YOU PAID TO PT Neotica Digital Solusi. THIS SECTION WILL BE GIVEN FULL EFFECT EVEN IF ANY REMEDY SPECIFIED IN THIS AGREEMENT IS DEEMED TO HAVE FAILED OF ITS ESSENTIAL PURPOSE."),
            TosBlock.Paragraph("You agree to defend, indemnify and hold us harmless from and against any and all costs, damages, liabilities, and expenses (including attorneys' fees, costs, penalties, interest and disbursements) we incur in relation to, arising from, or for the purpose of avoiding, any claim or demand from a third party relating to your use of the Service or the use of the Service by any person using your account, including any claim that your use of the Service violates any applicable law or regulation, or the rights of any third party, and/or your violation of these Terms.")
        )
    ),
    TosSection(
        number = 12,
        id = "copyright-complaints",
        title = "Copyright Complaints",
        blocks = listOf(
            TosBlock.Paragraph("We take intellectual property rights seriously. In accordance with the Digital Millennium Copyright Act (\"DMCA\") and other applicable law, we have adopted a policy of terminating, in appropriate circumstances and, at our sole discretion, access to the service for users who are deemed to be repeat infringers.")
        )
    ),
    TosSection(
        number = 13,
        id = "governing-law",
        title = "Governing Law",
        blocks = listOf(
            TosBlock.Paragraph("These Terms are governed by the laws of the Republic of Indonesia, without regard to conflict of law principles.")
        )
    ),
    TosSection(
        number = 14,
        id = "jurisdiction",
        title = "Jurisdiction",
        blocks = listOf(
            TosBlock.Paragraph("Disputes must be resolved exclusively in the courts of the Republic of Indonesia. You waive the right to initiate or join class actions.")
        )
    ),
    TosSection(
        number = 15,
        id = "termination-and-suspension",
        title = "Termination and Suspension",
        blocks = listOf(
            TosBlock.Paragraph("If you breach any of these Terms, we have the right to suspend or disable your access to or use of the Service.")
        )
    ),
    TosSection(
        number = 16,
        id = "entire-agreement-and-severability",
        title = "Entire Agreement and Severability",
        blocks = listOf(
            TosBlock.Paragraph("These Terms constitute the entire agreement between you and PT Neotica Digital Solusi regarding the use of the Service, superseding any prior agreements between you and PT Neotica Digital Solusi relating to your use of the Service.")
        )
    ),
    TosSection(
        number = 17,
        id = "feedback",
        title = "Feedback",
        blocks = listOf(
            TosBlock.Paragraph("Please let us know what you think of the Service, these Terms and, in general, NEOVERSE. When you provide us with any feedback, comments or suggestions about the Service, these Terms and, in general, NEOVERSE, you irrevocably assign to us all of your right, title and interest in and to your feedback, comments and suggestions.")
        )
    ),
    TosSection(
        number = 18,
        id = "questions-and-contact-information",
        title = "Questions & Contact Information",
        blocks = listOf(TosBlock.ContactWithEmail)
    ),
)

/**
 * Neoverse Terms of Service at /neoverse/terms-of-service.
 * Styled to match the early-2010s Neotica Consumer Portal (/ecosystem, /neoverse).
 */
@Page(routeOverride = "/neoverse/terms-of-service")
@Composable
fun NeoverseTermsOfServicePage() {
    LaunchedEffect(Unit) {
        document.title = TOS_META_TITLE
        injectEcosystemHead(
            title = TOS_META_TITLE,
            description = "Terms of Service governing access and use of Neoverse under PT Neotica Digital Solusi.",
            canonicalUrl = "https://neotica.id/neoverse/terms-of-service"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .backgroundColor(EcosystemTheme.background)
            .color(EcosystemTheme.textPrimary)
            .fontFamily("Trebuchet MS", "Helvetica Neue", "Helvetica", "Arial", "sans-serif"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EcosystemHeaderBar()
        TosHeroStage()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .weight(1f)
                .padding(top = 24.px, right = 20.px, bottom = 36.px, left = 20.px)
                .gap(20.px)
        ) {
            TosTableOfContents()
            TosDocumentCard()
        }

        EcosystemPortalFooter()
    }
}

@Composable
private fun TosHeroStage() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .styleModifier {
                property("background", "linear-gradient(to bottom, #2B3162 0%, #1E2348 100%)")
                property("border-bottom", "1px solid #394178")
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .padding(top = 24.px, bottom = 28.px, left = 20.px, right = 20.px)
                .gap(10.px)
        ) {
            Row(
                modifier = Modifier.gap(10.px).flexWrap(FlexWrap.Wrap),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Link(
                    path = "/neoverse",
                    text = "\u2190 Neoverse",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Bold)
                        .color(EcosystemTheme.primaryBright)
                )
                SpanText(
                    text = "\u00B7",
                    modifier = Modifier.fontSize(12.px).color(EcosystemTheme.textMuted)
                )
                Link(
                    path = "/neoverse/privacy-policy",
                    text = "Privacy Policy",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier
                        .fontSize(12.px)
                        .color(EcosystemTheme.textMuted)
                )
                SpanText(
                    text = "\u00B7",
                    modifier = Modifier.fontSize(12.px).color(EcosystemTheme.textMuted)
                )
                Link(
                    path = "/ecosystem",
                    text = "Neotica Ecosystem",
                    variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                    modifier = Modifier
                        .fontSize(12.px)
                        .color(EcosystemTheme.textMuted)
                )
            }

            Row(
                modifier = Modifier.gap(12.px),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.px)
                        .backgroundColor(EcosystemTheme.surfaceSubtle)
                        .border(1.px, LineStyle.Solid, EcosystemTheme.border)
                        .borderRadius(8.px)
                        .overflow(Overflow.Hidden)
                        .styleModifier { property("flex-shrink", "0") },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        "/projects/neoverse-logo.png",
                        "Neoverse icon",
                        Modifier
                            .fillMaxSize()
                            .objectFit(ObjectFit.Cover)
                            .display(DisplayStyle.Block)
                    )
                }

                Column(modifier = Modifier.gap(2.px)) {
                    SpanText(
                        text = "PT Neotica Digital Solusi \u00B7 Effective as of 23rd of June 2025",
                        modifier = Modifier
                            .fontSize(12.px)
                            .fontWeight(FontWeight.Bold)
                            .color(EcosystemTheme.primaryBright)
                    )
                    SpanText(
                        text = "Neoverse Terms of Service",
                        modifier = Modifier
                            .fontSize(28.px)
                            .fontWeight(FontWeight.Bold)
                            .lineHeight(1.15)
                            .color(EcosystemTheme.textPrimary)
                    )
                }
            }

            SpanText(
                text = "These terms of service (\"Terms\") apply to your access and use of Neoverse (the \"Service\") under the legal entity of PT Neotica Digital Solusi. Please read them carefully.",
                modifier = Modifier
                    .fontSize(14.px)
                    .lineHeight(1.55)
                    .color(EcosystemTheme.textSecondary)
                    .maxWidth(720.px)
            )
        }
    }
}

@Composable
private fun TosTableOfContents() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemTheme.surface)
            .border(1.px, LineStyle.Solid, EcosystemTheme.border)
            .borderRadius(4.px)
            .padding(16.px)
            .gap(10.px)
            .styleModifier {
                property("border-top", "3px solid #5D6EE0")
                property("box-shadow", "0 2px 6px rgba(0,0,0,0.24)")
            }
    ) {
        SpanText(
            text = "Table of Contents",
            modifier = Modifier
                .fontSize(15.px)
                .fontWeight(FontWeight.Bold)
                .color(RetroColor.babyBlue)
        )

        SimpleGrid(
            numColumns = numColumns(base = 1, md = 2),
            modifier = Modifier.fillMaxWidth().gap(6.px)
        ) {
            TosSections.forEach { section ->
                A(
                    href = "#${section.id}",
                    attrs = Modifier
                        .fontSize(12.px)
                        .color(EcosystemTheme.primaryBright)
                        .textDecorationLine(TextDecorationLine.None)
                        .toAttrs()
                ) {
                    Text("${section.number}. ${section.title}")
                }
            }
        }
    }
}

@Composable
private fun TosDocumentCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(EcosystemTheme.surface)
            .border(1.px, LineStyle.Solid, EcosystemTheme.border)
            .borderRadius(4.px)
            .padding(20.px)
            .gap(18.px)
            .styleModifier {
                property("border-top", "3px solid #5D6EE0")
                property("box-shadow", "0 2px 6px rgba(0,0,0,0.24)")
            }
    ) {
        TosSections.forEachIndexed { index, section ->
            Div(
                attrs = Modifier
                    .fillMaxWidth()
                    .toAttrs { attr("id", section.id) }
            ) {
                Column(modifier = Modifier.fillMaxWidth().gap(8.px)) {
                    Row(
                        modifier = Modifier.gap(8.px),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SpanText(
                            text = "${section.number}.",
                            modifier = Modifier
                                .fontSize(15.px)
                                .fontWeight(FontWeight.Bold)
                                .color(EcosystemTheme.primaryBright)
                        )
                        SpanText(
                            text = section.title,
                            modifier = Modifier
                                .fontSize(16.px)
                                .fontWeight(FontWeight.Bold)
                                .color(EcosystemTheme.textPrimary)
                        )
                    }

                    section.blocks.forEach { block ->
                        when (block) {
                            is TosBlock.Paragraph -> {
                                SpanText(
                                    text = block.text,
                                    modifier = Modifier
                                        .fontSize(13.px)
                                        .lineHeight(1.65)
                                        .color(EcosystemTheme.textSecondary)
                                )
                            }

                            is TosBlock.BulletList -> {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(left = 12.px)
                                        .gap(5.px)
                                ) {
                                    block.items.forEach { item ->
                                        Row(
                                            modifier = Modifier.fillMaxWidth().gap(8.px),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            SpanText(
                                                text = "\u2022",
                                                modifier = Modifier
                                                    .fontSize(13.px)
                                                    .fontWeight(FontWeight.Bold)
                                                    .color(EcosystemTheme.primaryBright)
                                            )
                                            SpanText(
                                                text = item,
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .fontSize(13.px)
                                                    .lineHeight(1.6)
                                                    .color(EcosystemTheme.textSecondary)
                                            )
                                        }
                                    }
                                }
                            }

                            TosBlock.AcceptingWithEmail -> {
                                Span(
                                    attrs = Modifier
                                        .fontSize(13.px)
                                        .lineHeight(1.65)
                                        .color(EcosystemTheme.textSecondary)
                                        .toAttrs()
                                ) {
                                    Text("If you access or use the Service, it means you agree to be bound by all of the terms below. So, before you use the Service, please read all of the terms. If you don't agree to all of the terms below, please do not use the Service. Also, if a term does not make sense to you, please let us know by e-mailing ")
                                    A(
                                        href = "mailto:$CONTACT_EMAIL",
                                        attrs = Modifier
                                            .fontWeight(FontWeight.Bold)
                                            .color(EcosystemTheme.primaryBright)
                                            .textDecorationLine(TextDecorationLine.None)
                                            .toAttrs()
                                    ) { Text(CONTACT_EMAIL) }
                                    Text(".")
                                }
                            }

                            TosBlock.PrivacyPolicyLink -> {
                                Span(
                                    attrs = Modifier
                                        .fontSize(13.px)
                                        .lineHeight(1.65)
                                        .color(EcosystemTheme.textSecondary)
                                        .toAttrs()
                                ) {
                                    Text("To understand how we handle your data, please review our ")
                                    Link(
                                        path = "/neoverse/privacy-policy",
                                        text = "Privacy Policy",
                                        variant = UndecoratedLinkVariant.then(UncoloredLinkVariant),
                                        modifier = Modifier
                                            .fontWeight(FontWeight.Bold)
                                            .color(EcosystemTheme.primaryBright)
                                    )
                                    Text(".")
                                }
                            }

                            TosBlock.ContactWithEmail -> {
                                Span(
                                    attrs = Modifier
                                        .fontSize(13.px)
                                        .lineHeight(1.65)
                                        .color(EcosystemTheme.textSecondary)
                                        .toAttrs()
                                ) {
                                    Text("Questions or comments about the Service may be directed to us at the email address ")
                                    A(
                                        href = "mailto:$CONTACT_EMAIL",
                                        attrs = Modifier
                                            .fontWeight(FontWeight.Bold)
                                            .color(EcosystemTheme.primaryBright)
                                            .textDecorationLine(TextDecorationLine.None)
                                            .toAttrs()
                                    ) { Text(CONTACT_EMAIL) }
                                    Text(".")
                                }
                            }
                        }
                    }
                }
            }

            if (index < TosSections.lastIndex) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.px)
                        .backgroundColor(EcosystemTheme.borderSubtle)
                )
            }
        }
    }
}
