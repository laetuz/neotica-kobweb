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

private const val PRIVACY_META_TITLE = "Privacy Policy \u2014 Neoverse"
private const val PRIVACY_CONTACT_EMAIL = "martin@neotica.id"

private sealed interface PolicyBlock {
    data class Subheading(val text: String) : PolicyBlock
    data class Paragraph(val text: String) : PolicyBlock
    data class BulletList(val items: List<String>) : PolicyBlock
    data object ContactWithEmail : PolicyBlock
}

private data class PolicySection(
    val number: Int,
    val id: String,
    val title: String,
    val blocks: List<PolicyBlock>,
)

private val PolicySections = listOf(
    PolicySection(
        number = 1,
        id = "interpretation-and-definitions",
        title = "Interpretation and Definitions",
        blocks = listOf(
            PolicyBlock.Subheading("Interpretation"),
            PolicyBlock.Paragraph("The words of which the initial letter is capitalized have meanings defined under the following conditions. The following definitions shall have the same meaning regardless of whether they appear in singular or in plural."),
            PolicyBlock.Subheading("Definitions"),
            PolicyBlock.Paragraph("For the purposes of this Privacy Policy:"),
            PolicyBlock.BulletList(
                listOf(
                    "Account means a unique account created for You to access our Service or parts of our Service.",
                    "Affiliate means an entity that controls, is controlled by or is under common control with a party, where \"control\" means ownership of 50% or more of the shares, equity interest or other securities entitled to vote for election of directors or other managing authority.",
                    "Application refers to Neoverse, the software program provided by the Company. This includes any entities under the package \u201Cid.neotica.neoverse\u201D.",
                    "Company (referred to as either \"the Company\", \"We\", \"Us\" or \"Our\" in this Agreement) refers to PT Neotica Digital Solusi, Bandar Lampung, Lampung, Indonesia.",
                    "Country refers to: Indonesia.",
                    "Device means any device that can access the Service such as a computer, a cellphone or a digital tablet.",
                    "Personal Data is any information that relates to an identified or identifiable individual.",
                    "Service refers to the features under the Application.",
                    "Service Provider means any natural or legal person who processes the data on behalf of the Company. It refers to third-party companies or individuals employed by the Company to facilitate the Service, to provide the Service on behalf of the Company, to perform services related to the Service or to assist the Company in analyzing how the Service is used.",
                    "Third-party Social Media Service refers to any website or any social network website through which a User can log in or create an account to use the Service.",
                    "Usage Data refers to data collected automatically, either generated by the use of the Service or from the Service infrastructure itself (for example, the duration of a page visit).",
                    "You means the individual accessing or using the Service, or the company, or other legal entity on behalf of which such individual is accessing or using the Service, as applicable."
                )
            )
        )
    ),
    PolicySection(
        number = 2,
        id = "types-of-data-collected",
        title = "Collecting and Using Your Personal Data \u2014 Types of Data Collected",
        blocks = listOf(
            PolicyBlock.Subheading("Personal Data"),
            PolicyBlock.Paragraph("While using Our Service, We may ask You to provide Us with certain personally identifiable information that can be used to contact or identify You. Personally identifiable information may include, but is not limited to:"),
            PolicyBlock.BulletList(
                listOf(
                    "Email address",
                    "First name and last name",
                    "Usage Data",
                    "App Data"
                )
            ),
            PolicyBlock.Subheading("Usage Data"),
            PolicyBlock.Paragraph("Usage Data is collected automatically when using the Service."),
            PolicyBlock.Paragraph("Usage Data may include information such as Your Device's Internet Protocol address (e.g. IP address), browser type, browser version, the pages of our Service that You visit, the time and date of Your visit, the time spent on those pages, unique device identifiers and other diagnostic data."),
            PolicyBlock.Paragraph("When You access the Service by or through a mobile device, We may collect certain information automatically, including, but not limited to, the type of mobile device You use, Your mobile device unique ID, the IP address of Your mobile device, Your mobile operating system, the type of mobile Internet browser You use, unique device identifiers and other diagnostic data."),
            PolicyBlock.Paragraph("We may also collect information that Your browser sends whenever You visit our Service or when You access the Service by or through a mobile device."),
            PolicyBlock.Subheading("Information from Third-Party Social Media Services"),
            PolicyBlock.Paragraph("The Company allows You to create an account and log in to use the Service through the following Third-party Social Media Services:"),
            PolicyBlock.BulletList(
                listOf(
                    "Google",
                    "Instagram",
                    "LinkedIn"
                )
            ),
            PolicyBlock.Paragraph("If You decide to register through or otherwise grant us access to a Third-Party Social Media Service, We may collect Personal data that is already associated with Your Third-Party Social Media Service's account, such as Your name, Your email address, Your activities or Your contact list associated with that account."),
            PolicyBlock.Paragraph("You may also have the option of sharing additional information with the Company through Your Third-Party Social Media Service's account. If You choose to provide such information and Personal Data, during registration or otherwise, You are giving the Company permission to use, share, and store it in a manner consistent with this Privacy Policy."),
            PolicyBlock.Subheading("Information Collected while Using the Application"),
            PolicyBlock.Paragraph("While using Our Application, in order to provide features of Our Application, We may collect, with Your prior permission:"),
            PolicyBlock.BulletList(
                listOf(
                    "Pictures and other information from your Device's camera and photo library"
                )
            ),
            PolicyBlock.Paragraph("We use this information to provide features of Our Service, to improve and customize Our Service. The information may be uploaded to the Company's servers and/or a Service Provider's server or it may be simply stored on Your device."),
            PolicyBlock.Paragraph("You can enable or disable access to this information at any time, through Your Device settings. For the case of Usage data, you can appropriately Delete your account to delete all your Usage data from our services.")
        )
    ),
    PolicySection(
        number = 3,
        id = "use-of-your-personal-data",
        title = "Use of Your Personal Data",
        blocks = listOf(
            PolicyBlock.Paragraph("The Company may use Personal Data for the following purposes:"),
            PolicyBlock.BulletList(
                listOf(
                    "To provide and maintain our Service, including to monitor the usage of our Service.",
                    "To manage Your Account: to manage Your registration as a user of the Service. The Personal Data You provide can give You access to different functionalities of the Service that are available to You as a registered user.",
                    "For the performance of a contract: the development, compliance and undertaking of the purchase contract for the products, items or services You have purchased or of any other contract with Us through the Service.",
                    "To contact You: To contact You by email, telephone calls, SMS, or other equivalent forms of electronic communication, such as a mobile application's push notifications regarding updates or informative communications related to the functionalities, products or contracted services, including the security updates, when necessary or reasonable for their implementation.",
                    "To provide You with news, special offers and general information about other goods, services and events which we offer that are similar to those that you have already purchased or enquired about unless You have opted not to receive such information.",
                    "To manage Your requests: To attend and manage Your requests to Us.",
                    "For business transfers: We may use Your information to evaluate or conduct a merger, divestiture, restructuring, reorganization, dissolution, or other sale or transfer of some or all of Our assets, whether as a going concern or as part of bankruptcy, liquidation, or similar proceeding, in which Personal Data held by Us about our Service users is among the assets transferred.",
                    "For other purposes: We may use Your information for other purposes, such as data analysis, identifying usage trends, determining the effectiveness of our promotional campaigns and to evaluate and improve our Service, products, services, marketing and your experience."
                )
            ),
            PolicyBlock.Paragraph("We may share Your personal information in the following situations:"),
            PolicyBlock.BulletList(
                listOf(
                    "With Service Providers: We may share Your personal information with Service Providers to monitor and analyze the use of our Service, to contact You.",
                    "For business transfers: We may share or transfer Your personal information in connection with, or during negotiations of, any merger, sale of Company assets, financing, or acquisition of all or a portion of Our business to another company.",
                    "With Affiliates: We may share Your information with Our affiliates, in which case we will require those affiliates to honor this Privacy Policy. Affiliates include Our parent company and any other subsidiaries, joint venture partners or other companies that We control or that are under common control with Us.",
                    "With business partners: We may share Your information with Our business partners to offer You certain products, services or promotions.",
                    "With other users: when You share personal information or otherwise interact in the public areas with other users, such information may be viewed by all users and may be publicly distributed outside. If You interact with other users or register through a Third-Party Social Media Service, Your contacts on the Third-Party Social Media Service may see Your name, profile, pictures and description of Your activity. Similarly, other users will be able to view descriptions of Your activity, communicate with You and view Your profile.",
                    "With Your consent: We may disclose Your personal information for any other purpose with Your consent."
                )
            )
        )
    ),
    PolicySection(
        number = 4,
        id = "retention-of-your-personal-data",
        title = "Retention of Your Personal Data",
        blocks = listOf(
            PolicyBlock.Paragraph("The Company will retain Your Personal Data only for as long as is necessary for the purposes set out in this Privacy Policy. We will retain and use Your Personal Data to the extent necessary to comply with our legal obligations (for example, if we are required to retain your data to comply with applicable laws), resolve disputes, and enforce our legal agreements and policies."),
            PolicyBlock.Paragraph("The Company will also retain Usage Data for internal analysis purposes. Usage Data is generally retained for a shorter period of time, except when this data is used to strengthen the security or to improve the functionality of Our Service, or We are legally obligated to retain this data for longer time periods.")
        )
    ),
    PolicySection(
        number = 5,
        id = "transfer-of-your-personal-data",
        title = "Transfer of Your Personal Data",
        blocks = listOf(
            PolicyBlock.Paragraph("Your information, including Personal Data, is processed at the Company's operating offices and in any other places where the parties involved in the processing are located. It means that this information may be transferred to \u2014 and maintained on \u2014 computers located outside of Your state, province, country or other governmental jurisdiction where the data protection laws may differ than those from Your jurisdiction."),
            PolicyBlock.Paragraph("Your consent to this Privacy Policy followed by Your submission of such information represents Your agreement to that transfer."),
            PolicyBlock.Paragraph("The Company will take all steps reasonably necessary to ensure that Your data is treated securely and in accordance with this Privacy Policy and no transfer of Your Personal Data will take place to an organization or a country unless there are adequate controls in place including the security of Your data and other personal information.")
        )
    ),
    PolicySection(
        number = 6,
        id = "delete-your-personal-data",
        title = "Delete Your Personal Data",
        blocks = listOf(
            PolicyBlock.Paragraph("You have the right to delete or request that We assist in deleting the Personal Data that We have collected about You."),
            PolicyBlock.Paragraph("Our Service may give You the ability to delete certain information about You from within the Service."),
            PolicyBlock.Paragraph("You may update, amend, or delete Your information at any time by signing in to Your Account, if you have one, and visiting the account settings section that allows you to manage Your personal information. You may also contact Us to request access to, correct, or delete any personal information that You have provided to Us."),
            PolicyBlock.Paragraph("Please note, however, that We may need to retain certain information when we have a legal obligation or lawful basis to do so.")
        )
    ),
    PolicySection(
        number = 7,
        id = "disclosure-of-your-personal-data",
        title = "Disclosure of Your Personal Data",
        blocks = listOf(
            PolicyBlock.Subheading("Business Transactions"),
            PolicyBlock.Paragraph("If the Company is involved in a merger, acquisition or asset sale, Your Personal Data may be transferred. We will provide notice before Your Personal Data is transferred and becomes subject to a different Privacy Policy."),
            PolicyBlock.Subheading("Law Enforcement"),
            PolicyBlock.Paragraph("Under certain circumstances, the Company may be required to disclose Your Personal Data if required to do so by law or in response to valid requests by public authorities (e.g. a court or a government agency)."),
            PolicyBlock.Subheading("Other Legal Requirements"),
            PolicyBlock.Paragraph("The Company may disclose Your Personal Data in the good faith belief that such action is necessary to:"),
            PolicyBlock.BulletList(
                listOf(
                    "Comply with a legal obligation",
                    "Protect and defend the rights or property of the Company",
                    "Prevent or investigate possible wrongdoing in connection with the Service",
                    "Protect the personal safety of Users of the Service or the public",
                    "Protect against legal liability"
                )
            )
        )
    ),
    PolicySection(
        number = 8,
        id = "security-of-your-personal-data",
        title = "Security of Your Personal Data",
        blocks = listOf(
            PolicyBlock.Paragraph("The security of Your Personal Data is important to Us, but remember that no method of transmission over the Internet, or method of electronic storage is 100% secure. While We strive to use commercially acceptable means to protect Your Personal Data, We cannot guarantee its absolute security.")
        )
    ),
    PolicySection(
        number = 9,
        id = "childrens-privacy",
        title = "Children's Privacy",
        blocks = listOf(
            PolicyBlock.Paragraph("Our Service does not address anyone under the age of 13. We do not knowingly collect personally identifiable information from anyone under the age of 13. If You are a parent or guardian and You are aware that Your child has provided Us with Personal Data, please contact Us. If We become aware that We have collected Personal Data from anyone under the age of 13 without verification of parental consent, We take steps to remove that information from Our servers."),
            PolicyBlock.Paragraph("If We need to rely on consent as a legal basis for processing Your information and Your country requires consent from a parent, We may require Your parent's consent before We collect and use that information.")
        )
    ),
    PolicySection(
        number = 10,
        id = "links-to-other-websites",
        title = "Links to Other Websites",
        blocks = listOf(
            PolicyBlock.Paragraph("Our Service may contain links to other websites that are not operated by Us. If You click on a third party link, You will be directed to that third party's site. We strongly advise You to review the Privacy Policy of every site You visit."),
            PolicyBlock.Paragraph("We have no control over and assume no responsibility for the content, privacy policies or practices of any third party sites or services.")
        )
    ),
    PolicySection(
        number = 11,
        id = "changes-to-this-privacy-policy",
        title = "Changes to this Privacy Policy",
        blocks = listOf(
            PolicyBlock.Paragraph("We may update Our Privacy Policy from time to time. We will notify You of any changes by posting the new Privacy Policy on this page."),
            PolicyBlock.Paragraph("We will let You know via email and/or a prominent notice on Our Service, prior to the change becoming effective and update the \"Last updated\" date at the top of this Privacy Policy."),
            PolicyBlock.Paragraph("You are advised to review this Privacy Policy periodically for any changes. Changes to this Privacy Policy are effective when they are posted on this page.")
        )
    ),
    PolicySection(
        number = 12,
        id = "contact-us",
        title = "Contact Us",
        blocks = listOf(PolicyBlock.ContactWithEmail)
    ),
)

/**
 * Neoverse Privacy Policy at /neoverse/privacy-policy.
 * Styled to match the early-2010s Neotica Consumer Portal (/ecosystem, /neoverse).
 */
@Page(routeOverride = "/neoverse/privacy-policy")
@Composable
fun NeoversePrivacyPolicyPage() {
    LaunchedEffect(Unit) {
        document.title = PRIVACY_META_TITLE
        injectEcosystemHead(
            title = PRIVACY_META_TITLE,
            description = "Privacy Policy describing how PT Neotica Digital Solusi collects, uses, and protects your information in Neoverse.",
            canonicalUrl = "https://neotica.id/neoverse/privacy-policy"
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
        PrivacyHeroStage()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .maxWidth(960.px)
                .weight(1f)
                .padding(top = 24.px, right = 20.px, bottom = 36.px, left = 20.px)
                .gap(20.px)
        ) {
            PrivacyTableOfContents()
            PrivacyDocumentCard()
        }

        EcosystemPortalFooter()
    }
}

@Composable
private fun PrivacyHeroStage() {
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
                    path = "/neoverse/terms-of-service",
                    text = "Terms of Service",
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
                        text = "PT Neotica Digital Solusi \u00B7 Last updated: October 04, 2024",
                        modifier = Modifier
                            .fontSize(12.px)
                            .fontWeight(FontWeight.Bold)
                            .color(EcosystemTheme.primaryBright)
                    )
                    SpanText(
                        text = "Neoverse Privacy Policy",
                        modifier = Modifier
                            .fontSize(28.px)
                            .fontWeight(FontWeight.Bold)
                            .lineHeight(1.15)
                            .color(EcosystemTheme.textPrimary)
                    )
                }
            }

            SpanText(
                text = "This Privacy Policy describes Our policies and procedures on the collection, use and disclosure of Your information when You use the Service and tells You about Your privacy rights and how the law protects You. We use Your Personal data to provide and improve the Service. By using the Service, You agree to the collection and use of information in accordance with this Privacy Policy.",
                modifier = Modifier
                    .fontSize(14.px)
                    .lineHeight(1.55)
                    .color(EcosystemTheme.textSecondary)
                    .maxWidth(760.px)
            )
        }
    }
}

@Composable
private fun PrivacyTableOfContents() {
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
            PolicySections.forEach { section ->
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
private fun PrivacyDocumentCard() {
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
        PolicySections.forEachIndexed { index, section ->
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
                            is PolicyBlock.Subheading -> {
                                SpanText(
                                    text = block.text,
                                    modifier = Modifier
                                        .margin(top = 4.px)
                                        .fontSize(14.px)
                                        .fontWeight(FontWeight.Bold)
                                        .color(RetroColor.babyBlue)
                                )
                            }

                            is PolicyBlock.Paragraph -> {
                                SpanText(
                                    text = block.text,
                                    modifier = Modifier
                                        .fontSize(13.px)
                                        .lineHeight(1.65)
                                        .color(EcosystemTheme.textSecondary)
                                )
                            }

                            is PolicyBlock.BulletList -> {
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

                            PolicyBlock.ContactWithEmail -> {
                                Span(
                                    attrs = Modifier
                                        .fontSize(13.px)
                                        .lineHeight(1.65)
                                        .color(EcosystemTheme.textSecondary)
                                        .toAttrs()
                                ) {
                                    Text("If you have any questions about this Privacy Policy, You can contact us by email at ")
                                    A(
                                        href = "mailto:$PRIVACY_CONTACT_EMAIL",
                                        attrs = Modifier
                                            .fontWeight(FontWeight.Bold)
                                            .color(EcosystemTheme.primaryBright)
                                            .textDecorationLine(TextDecorationLine.None)
                                            .toAttrs()
                                    ) { Text(PRIVACY_CONTACT_EMAIL) }
                                    Text(".")
                                }
                            }
                        }
                    }
                }
            }

            if (index < PolicySections.lastIndex) {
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
