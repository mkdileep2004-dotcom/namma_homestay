package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                NammaHomeStayApp()
            }
        }
    }
}

@Composable
fun NammaHomeStayApp() {
    var guestName by remember { mutableStateOf("Guest User") }
    var phoneNumber by remember { mutableStateOf("+91 98765 43210") }
    var checkInDate by remember { mutableStateOf("October 24, 2024") }
    var isConfirmed by remember { mutableStateOf(false) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFF0F4F7))
        ) {
            // Explicitly using maxWidth from the scope
            val isWide = maxWidth > 800.dp
            
            if (isWide) {
                Row(modifier = Modifier.fillMaxSize()) {
                    LeftPanel(modifier = Modifier.weight(1.1f))
                    RightPanel(
                        modifier = Modifier.weight(0.9f),
                        guestName, { guestName = it },
                        phoneNumber, { phoneNumber = it },
                        checkInDate, { checkInDate = it },
                        isConfirmed, { isConfirmed = it }
                    )
                }
            } else {
                Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
                    LeftPanel(modifier = Modifier.fillMaxWidth().heightIn(min = 400.dp))
                    RightPanel(
                        modifier = Modifier.fillMaxWidth(),
                        guestName, { guestName = it },
                        phoneNumber, { phoneNumber = it },
                        checkInDate, { checkInDate = it },
                        isConfirmed, { isConfirmed = it }
                    )
                }
            }
        }
    }
}

@Composable
fun LeftPanel(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(Color(0xFF003D3D))
            .padding(40.dp)
    ) {
        Text(
            text = "Namma\nHomeStay",
            color = Color.White,
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            lineHeight = 52.sp
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Discover local homes in Coastal\nKarnataka. Enjoy authentic food, nature,\nand culture.",
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 18.sp,
            lineHeight = 28.sp
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF004D4D)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Surface(
                    color = Color(0xFFFF9800).copy(alpha = 0.2f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        "FEATURED STAY",
                        color = Color(0xFFFF9800),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text("Coastal Paradise", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFFFF5252), modifier = Modifier.size(14.dp))
                    Text(" Kundapura, Udupi District", color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(14.dp))
                    Text(" 4.9/5 Guest Rating", color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF004D4D)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Today's Specialties", color = Color(0xFFFF9800), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                val items = listOf(
                    "• Fresh Fish Curry (Traditional Style)",
                    "• Warm Neer Dosa with Coconut Chutney",
                    "• Coastal Coconut Pudding"
                )
                items.forEach { item ->
                    Text(item, color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            "© 2024 Namma HomeStay Prototype v1.0.2",
            color = Color.White.copy(alpha = 0.4f),
            fontSize = 12.sp
        )
    }
}

@Composable
fun RightPanel(
    modifier: Modifier = Modifier,
    name: String, onNameChange: (String) -> Unit,
    phone: String, onPhoneChange: (String) -> Unit,
    date: String, onDateChange: (String) -> Unit,
    isConfirmed: Boolean, onConfirmChange: (Boolean) -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .padding(40.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().wrapContentHeight(),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(modifier = Modifier.padding(32.dp)) {
                Text(
                    "Reserve Your Experience",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A3D4C),
                    fontFamily = FontFamily.SansSerif
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                InputField("FULL NAME", name, onNameChange)
                Spacer(modifier = Modifier.height(20.dp))
                InputField("PHONE NUMBER", phone, onPhoneChange)
                Spacer(modifier = Modifier.height(20.dp))
                InputField("CHECK-IN DATE", date, onDateChange)
                
                Spacer(modifier = Modifier.height(40.dp))
                
                Button(
                    onClick = { onConfirmChange(true) },
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF003D3D))
                ) {
                    Text("Confirm Booking", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                
                if (isConfirmed) {
                    Spacer(modifier = Modifier.height(32.dp))
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFE8F5E9),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "Booking Confirmed!",
                                color = Color(0xFF2E7D32),
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Text(
                                "Welcome to Namma HomeStay. Our host will contact\nyou shortly.",
                                color = Color(0xFF2E7D32),
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InputField(label: String, value: String, onValueChange: (String) -> Unit) {
    Column {
        Text(
            label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A3D4C).copy(alpha = 0.6f),
            letterSpacing = 0.5.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF003D3D).copy(alpha = 0.2f),
                unfocusedBorderColor = Color(0xFF003D3D).copy(alpha = 0.1f)
            )
        )
    }
}
