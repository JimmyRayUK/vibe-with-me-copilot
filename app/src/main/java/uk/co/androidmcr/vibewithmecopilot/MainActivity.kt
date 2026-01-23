package uk.co.androidmcr.vibewithmecopilot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import uk.co.androidmcr.vibewithmecopilot.presentation.WakrViewModel
import uk.co.androidmcr.vibewithmecopilot.ui.theme.BioDigitalMoss
import uk.co.androidmcr.vibewithmecopilot.ui.theme.BlindFaith
import uk.co.androidmcr.vibewithmecopilot.ui.theme.ExistentialVoid
import uk.co.androidmcr.vibewithmecopilot.ui.theme.SyntheticSunrise
import uk.co.androidmcr.vibewithmecopilot.ui.theme.VibeWithMeCopilotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VibeWithMeCopilotTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen(viewModel: WakrViewModel = koinViewModel()) {
    val volume by viewModel.volumeLevel.collectAsState()
    val trackName by viewModel.wakeUpTrack.collectAsState()

    var swipeProgress by remember { mutableFloatStateOf(0f) }

    // Dynamic Background Color based on swipeProgress
    val backgroundColor = lerp(ExistentialVoid, SyntheticSunrise, swipeProgress)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp)
    ) {
        // TOP: Glassmorphism Box
        GlassmorphismHeader(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 48.dp)
        )

        // CENTER: Pulsating Orb
        PulsatingOrb(
            modifier = Modifier.align(Alignment.Center),
            volumeLevel = volume
        )

        // BOTTOM: Controls
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SwipeToExist(
                progress = swipeProgress,
                onProgressChange = {
                    swipeProgress = it
                    if (it == 1f) {
                        viewModel.stopAlarm()
                    }
                }
            )

            // Snooze Button
            Button(
                onClick = { viewModel.onSnooze() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = BlindFaith.copy(alpha = 0.7f)
                ),
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text("SNOOZE", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
fun GlassmorphismHeader(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.1f)) // Simple glass effect
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // Header Requirement: Font family "Montserrat", FontWeight.ExtraBold. LetterSpacing = 4.sp.
        Text(
            text = "BRAINWAVE STATE: DELTA",
            style = MaterialTheme.typography.displayLarge.copy(fontSize = 14.sp),
            color = BlindFaith,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun PulsatingOrb(modifier: Modifier = Modifier, volumeLevel: Float) {
    val infiniteTransition = rememberInfiniteTransition(label = "orb")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000), // Faster pulse for alarm
            repeatMode = RepeatMode.Reverse
        ),
        label = "breathing"
    )

    Canvas(modifier = modifier.fillMaxSize(0.6f)) {
        // Orb Requirement: BioDigitalMoss
        val baseRadius = size.minDimension / 2
        val animatedRadius = baseRadius * scale * (0.5f + volumeLevel * 0.5f) // Reacts to volume

        drawCircle(
            color = BioDigitalMoss.copy(alpha = 0.3f),
            radius = animatedRadius
        )
        drawCircle(
            color = BioDigitalMoss,
            radius = animatedRadius * 0.6f
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeToExist(
    modifier: Modifier = Modifier,
    progress: Float,
    onProgressChange: (Float) -> Unit
) {
    Column(modifier = modifier) {
        Text(
            text = "SWIPE TO EXIST",
            style = MaterialTheme.typography.bodyLarge,
            color = BlindFaith.copy(alpha = 0.6f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            textAlign = TextAlign.Center
        )

        Slider(
            value = progress,
            onValueChange = onProgressChange,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = BioDigitalMoss,
                activeTrackColor = BioDigitalMoss.copy(alpha = 0.5f),
                inactiveTrackColor = BlindFaith.copy(alpha = 0.2f)
            )
        )
    }
}
