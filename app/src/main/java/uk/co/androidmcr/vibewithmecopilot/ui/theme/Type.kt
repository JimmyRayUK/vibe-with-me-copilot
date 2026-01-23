package uk.co.androidmcr.vibewithmecopilot.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import uk.co.androidmcr.vibewithmecopilot.R

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val Montserrat = FontFamily(
    Font(googleFont = GoogleFont("Montserrat"), fontProvider = provider)
)

val OpenSans = FontFamily(
    Font(googleFont = GoogleFont("Open Sans"), fontProvider = provider)
)

val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = Montserrat,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 32.sp, // Reasonable default for headers
        letterSpacing = 4.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = OpenSans,
        fontWeight = FontWeight.Light,
        fontSize = 16.sp,
        letterSpacing = 0.5.sp,
        color = androidx.compose.ui.graphics.Color.Unspecified.copy(alpha = 0.6f) // Will use LocalContentColor composition local if Unspecified, but here we want to enforce alpha.
        // Better to set color in the specific usages or defining a Color first.
        // The requirement says "Alpha 0.6f".
    )
)