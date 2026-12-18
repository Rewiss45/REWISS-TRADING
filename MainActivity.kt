package com.rewiss.trading

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF101114)
private val Panel = Color(0xFF1B1D22)
private val Gold = Color(0xFFD6AD55)
private val Muted = Color(0xFF9B9DA5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RewissApp() }
    }
}

@Composable
fun RewissApp() {
    var account by remember { mutableStateOf("DEMO") }
    var botEnabled by remember { mutableStateOf(false) }
    var risk by remember { mutableFloatStateOf(0.5f) }
    var dailyLimit by remember { mutableFloatStateOf(1.0f) }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Gold, background = Black, surface = Panel,
        onPrimary = Black, onBackground = Color.White, onSurface = Color.White
    )) {
        Column(
            modifier = Modifier.fillMaxSize().background(Black)
                .verticalScroll(rememberScrollState()).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("REWISS", color = Gold, fontSize = 30.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
                    Text("GOLD SCALPER CONTROL", color = Muted, fontSize = 11.sp, letterSpacing = 1.5.sp)
                }
                Surface(color = Color(0xFF382D16), shape = RoundedCornerShape(30.dp)) {
                    Text("NOT CONNECTED", color = Gold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }

            CardBlock(title = "ACCOUNT MODE") {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf("DEMO", "REAL").forEach { option ->
                        val selected = account == option
                        Button(
                            onClick = { account = option; botEnabled = false },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (selected) Gold else Color(0xFF303239),
                                contentColor = if (selected) Black else Color.White
                            ), modifier = Modifier.weight(1f)
                        ) { Text(option, fontWeight = FontWeight.Bold) }
                    }
                }
                Text(if (account == "REAL") "Real-money mode selected. Live execution remains locked until a secure MT5 connection is configured." else "Demo mode selected. Connect an MT5 demo terminal to enable simulated trading.", color = Muted, fontSize = 12.sp)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard("INSTRUMENT", "XAUUSD", Modifier.weight(1f))
                MetricCard("TIMEFRAME", "M5", Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard("ACCOUNT BALANCE", "—", Modifier.weight(1f))
                MetricCard("TODAY P/L", "—", Modifier.weight(1f))
            }

            CardBlock(title = "BOT CONTROL") {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Automated trading", fontWeight = FontWeight.SemiBold)
                        Text(if (botEnabled) "Armed locally — broker connection required" else "Stopped", color = Muted, fontSize = 12.sp)
                    }
                    Switch(checked = botEnabled, onCheckedChange = { botEnabled = false })
                }
                Text("Trading controls are disabled in this starter build. A verified backend/VPS connection is required before any order can be sent.", color = Muted, fontSize = 12.sp)
                OutlinedButton(onClick = { botEnabled = false }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.outlinedButtonColors(contentColor = Gold)) {
                    Text("EMERGENCY STOP")
                }
            }

            CardBlock(title = "RISK MANAGEMENT") {
                Text("Risk per trade: ${"%.1f".format(risk)}%", color = Color.White)
                Slider(value = risk, onValueChange = { risk = it }, valueRange = 0.1f..1.0f, steps = 8, colors = SliderDefaults.colors(thumbColor = Gold, activeTrackColor = Gold))
                Text("Daily loss limit: ${"%.1f".format(dailyLimit)}%", color = Color.White)
                Slider(value = dailyLimit, onValueChange = { dailyLimit = it }, valueRange = 0.5f..3.0f, steps = 4, colors = SliderDefaults.colors(thumbColor = Gold, activeTrackColor = Gold))
                Text("These are proposed settings only; they are not yet sent to an EA.", color = Muted, fontSize = 11.sp)
            }

            CardBlock(title = "CONNECTION STATUS") {
                StatusLine("Exness MT5", "Not connected")
                StatusLine("REWISS VPS", "Not configured")
                StatusLine("Trade execution", "Disabled")
            }
            Text("REWISS v1.0 • Mobile control dashboard prototype", color = Muted, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
            Text("Trading involves risk. A $10 account may be too small for XAUUSD minimum-volume and margin requirements. Test on demo first.", color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
fun CardBlock(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).border(1.dp, Color(0xFF2C2E34), RoundedCornerShape(18.dp)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(title, color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
        content()
    }
}

@Composable
fun MetricCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Panel, RoundedCornerShape(16.dp)).padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Text(label, color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Text(value, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun StatusLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Color.White, fontSize = 13.sp)
        Text(value, color = Muted, fontSize = 12.sp)
    }
}
