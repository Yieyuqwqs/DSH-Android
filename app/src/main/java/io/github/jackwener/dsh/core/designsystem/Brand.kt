package io.github.jackwener.dsh.core.designsystem

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.jackwener.dsh.R

/** The DeepSeek whale (dsh FishLogo), drawn in the current text color. */
@Composable
fun Whale(modifier: Modifier = Modifier, width: Dp = 34.dp, tint: Color = Dsh.colors.labelPrimary) =
    Icon(painterResource(R.drawable.dsw_whale), null, modifier.size(width, width * 17.04f / 23.16f), tint = tint)

/**
 * Running indicator whale: dsh animates a 28 px whale sprite; here the vector whale "swims"
 * (gentle bob + tilt, 1.6 s loop). Static when reduced motion is on.
 */
@Composable
fun SwimmingWhale(width: Dp = 14.dp, tint: Color = Dsh.colors.deepDiving) {
    if (LocalReducedMotion.current) { Whale(width = width, tint = tint); return }
    val t = rememberInfiniteTransition(label = "whale")
    val bob by t.animateFloat(-1f, 1f, infiniteRepeatable(tween(800, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "bob")
    Whale(Modifier.wrapContentSize().graphicsLayer { translationY = bob * 1.2f * density; rotationZ = bob * 6f }, width, tint)
}

/** Sidebar brand row: the DeepSeek whale (brand mark, unchanged) + an editorial serif wordmark. */
@Composable
fun Wordmark(modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Whale(width = 24.dp)
        Spacer(Modifier.width(8.dp))
        Text("DeepSeek", style = DshType.display22.copy(fontSize = 19.sp, lineHeight = 24.sp, fontWeight = FontWeight(500)), color = Dsh.colors.labelPrimary)
        Spacer(Modifier.width(5.dp))
        Text("HARNESS", style = DshType.xxxs11m.copy(letterSpacing = 1.sp), color = Dsh.colors.labelTertiary)
    }
}

/**
 * Claude's thinking spinner: the glyph steps through the same frames Claude Code uses
 * (· ✢ ✳ ✶ ✻ ✽), so "thinking" reads the way it does in Claude instead of a generic dot spinner.
 */
@Composable
fun ClaudeSpinner(tint: Color = Dsh.colors.business, modifier: Modifier = Modifier) {
    val frames = listOf("\u00b7", "\u2722", "\u2733", "\u2736", "\u273b", "\u273d")
    if (LocalReducedMotion.current) {
        Text(frames[2], modifier, style = DshType.xs13m, color = tint)
        return
    }
    val t by rememberInfiniteTransition(label = "claude-spinner").animateFloat(
        0f, frames.size.toFloat(),
        infiniteRepeatable(tween(frames.size * 110, easing = LinearEasing)), label = "frame")
    Text(frames[t.toInt().coerceIn(0, frames.lastIndex)], modifier, style = DshType.xs13m, color = tint)
}
