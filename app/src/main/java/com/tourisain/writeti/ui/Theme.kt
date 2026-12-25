package com.tourisain.writeti.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.tourisain.writeti.R

val Limestone = Color(0xFFF2EFE8)
val LimestoneLight = Color(0xFFF8F5EF)
val LimestoneDeep = Color(0xFFE9E4DA)
val SheetIvory = Color(0xFFF8F5EF)
val Ink = Color(0xFF111111)
val Secondary = Color(0xFF6D6860)
val Tertiary = Color(0xFF9C958A)
val Hairline = Color(0x16111111)

val BrandFont = FontFamily(
    Font(R.font.bodoni_regular, FontWeight.Normal),
    Font(R.font.bodoni_medium, FontWeight.Medium)
)

val NumberFont = FontFamily(
    Font(R.font.cormorant_light, FontWeight.Light),
    Font(R.font.cormorant_regular, FontWeight.Normal),
    Font(R.font.cormorant_medium, FontWeight.Medium),
    Font(R.font.cormorant_italic, FontWeight.Normal, FontStyle.Italic)
)

val SansFont = FontFamily(
    Font(R.font.inter_light, FontWeight.Light),
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium)
)

val CjkSansFont = FontFamily(
    Font(R.font.noto_sans_sc_regular, FontWeight.Normal)
)

val CjkSerifFont = FontFamily(
    Font(R.font.noto_serif_sc_regular, FontWeight.Normal)
)

object T {
    val brand = TextStyle(
        fontFamily = BrandFont,
        fontWeight = FontWeight.Medium,
        fontSize = 27.sp,
        letterSpacing = 0.3.sp,
        color = Ink
    )
    val overline = TextStyle(
        fontFamily = SansFont,
        fontWeight = FontWeight.Medium,
        fontSize = 9.5.sp,
        letterSpacing = 2.1.sp,
        color = Secondary
    )
    val section = TextStyle(
        fontFamily = SansFont,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        letterSpacing = 2.0.sp,
        color = Secondary
    )
    val hero = TextStyle(
        fontFamily = NumberFont,
        fontWeight = FontWeight.Light,
        fontSize = 96.sp,
        lineHeight = 104.sp,
        letterSpacing = (-1.5).sp,
        color = Ink
    )
    val heroEmpty = hero.copy(color = Tertiary.copy(alpha = 0.75f))
    val unit = TextStyle(
        fontFamily = SansFont,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        letterSpacing = 0.4.sp,
        color = Secondary
    )
    val body = TextStyle(
        fontFamily = CjkSansFont,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 22.sp,
        color = Secondary
    )
    val small = TextStyle(
        fontFamily = CjkSansFont,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 18.sp,
        color = Secondary
    )
    val micro = TextStyle(
        fontFamily = CjkSansFont,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        letterSpacing = 0.6.sp,
        color = Tertiary
    )
    val button = TextStyle(
        fontFamily = CjkSansFont,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        letterSpacing = 0.7.sp,
        color = Ink
    )
    val title = TextStyle(
        fontFamily = CjkSerifFont,
        fontWeight = FontWeight.Normal,
        fontSize = 27.sp,
        letterSpacing = 0.4.sp,
        color = Ink
    )
    val sheetValue = TextStyle(
        fontFamily = NumberFont,
        fontWeight = FontWeight.Light,
        fontSize = 58.sp,
        lineHeight = 64.sp,
        letterSpacing = (-0.8).sp,
        color = Ink
    )
    val listDate = TextStyle(
        fontFamily = SansFont,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        letterSpacing = 0.2.sp,
        color = Ink
    )
    val listWeight = TextStyle(
        fontFamily = NumberFont,
        fontWeight = FontWeight.Normal,
        fontSize = 25.sp,
        letterSpacing = (-0.2).sp,
        color = Ink
    )
    val rulerLabel = TextStyle(
        fontFamily = SansFont,
        fontWeight = FontWeight.Normal,
        fontSize = 9.sp,
        letterSpacing = 0.4.sp,
        color = Tertiary
    )
    val unitMicro = TextStyle(
        fontFamily = SansFont,
        fontWeight = FontWeight.Normal,
        fontSize = 9.sp,
        letterSpacing = 0.5.sp,
        color = Tertiary
    )
}
