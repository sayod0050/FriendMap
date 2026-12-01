package com.ss.friendmap.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ss.friendmap.app.AppInfo
import com.ss.friendmap.ui.theme.AccentBlue
import com.ss.friendmap.ui.theme.AccentBlueBright
import com.ss.friendmap.ui.theme.AccentPurple
import com.ss.friendmap.ui.theme.AccentPurpleBright
import com.ss.friendmap.ui.theme.NavyBorder
import com.ss.friendmap.ui.theme.NavyDeep
import com.ss.friendmap.ui.theme.NavySurfaceElevated
import com.ss.friendmap.ui.theme.TextMuted
import com.ss.friendmap.ui.theme.TextPrimary

@Composable
fun FriendMapLogo(
    size: Dp = 84.dp,
    animatedPulse: Boolean = true,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pin_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.22f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.size(size)
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height
            val center = Offset(w / 2f, h * 0.45f)

            if (animatedPulse) {
                drawCircle(
                    color = AccentBlue.copy(alpha = 0.14f),
                    radius = (w * 0.42f) * pulseScale,
                    center = Offset(w / 2f, h / 2f)
                )
            }

            // Location Pin Shape
            val pinPath = Path().apply {
                moveTo(w * 0.50f, h * 0.12f)
                cubicTo(w * 0.72f, h * 0.12f, w * 0.84f, h * 0.27f, w * 0.84f, h * 0.44f)
                cubicTo(w * 0.84f, h * 0.64f, w * 0.58f, h * 0.83f, w * 0.52f, h * 0.89f)
                cubicTo(w * 0.505f, h * 0.905f, w * 0.495f, h * 0.905f, w * 0.48f, h * 0.89f)
                cubicTo(w * 0.42f, h * 0.83f, w * 0.16f, h * 0.64f, w * 0.16f, h * 0.44f)
                cubicTo(w * 0.16f, h * 0.27f, w * 0.28f, h * 0.12f, w * 0.50f, h * 0.12f)
                close()
            }

            drawPath(
                path = pinPath,
                brush = Brush.linearGradient(
                    colors = listOf(AccentBlue, AccentPurple),
                    start = Offset(0f, 0f),
                    end = Offset(w, h)
                )
            )

            // Inner dark circle
            drawCircle(
                color = NavyDeep,
                radius = w * 0.22f,
                center = center
            )

            // Connected friendship nodes
            val leftNode = Offset(w * 0.40f, h * 0.47f)
            val topNode = Offset(w * 0.50f, h * 0.37f)
            val rightNode = Offset(w * 0.60f, h * 0.47f)

            drawLine(
                color = AccentBlueBright,
                start = leftNode,
                end = topNode,
                strokeWidth = w * 0.032f,
                cap = StrokeCap.Round
            )
            drawLine(
                color = AccentPurpleBright,
                start = topNode,
                end = rightNode,
                strokeWidth = w * 0.032f,
                cap = StrokeCap.Round
            )

            drawCircle(color = AccentBlueBright, radius = w * 0.038f, center = leftNode)
            drawCircle(color = AccentPurpleBright, radius = w * 0.038f, center = rightNode)
            drawCircle(color = Color.White, radius = w * 0.042f, center = topNode)

            // Subtle S&S smile arc
            drawArc(
                color = AccentPurpleBright.copy(alpha = 0.85f),
                startAngle = 20f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(w * 0.39f, h * 0.44f),
                size = androidx.compose.ui.geometry.Size(w * 0.22f, h * 0.14f),
                style = Stroke(width = w * 0.025f, cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
fun SSDeveloperBadge(
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(NavySurfaceElevated.copy(alpha = 0.85f))
            .border(1.dp, NavyBorder, RoundedCornerShape(14.dp))
            .padding(horizontal = if (compact) 10.dp else 14.dp, vertical = if (compact) 6.dp else 8.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(if (compact) 22.dp else 26.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(listOf(AccentBlue, AccentPurple)))
        ) {
            Text(
                text = AppInfo.DEVELOPER_BRAND,
                color = TextPrimary,
                fontSize = if (compact) 9.sp else 10.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = AppInfo.OFFICIAL_CREDIT,
                style = MaterialTheme.typography.labelMedium,
                color = TextPrimary,
                fontWeight = FontWeight.SemiBold
            )
            if (!compact) {
                Text(
                    text = "${AppInfo.APP_NAME} • v${AppInfo.VERSION_NAME}",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted
                )
            }
        }
    }
}
