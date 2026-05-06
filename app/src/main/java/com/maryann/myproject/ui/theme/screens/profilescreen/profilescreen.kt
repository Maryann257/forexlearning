package com.maryann.myproject.ui.theme.screens.profilescreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maryann.myproject.R
import com.maryann.myproject.ui.theme.MyProjectTheme

@Composable
fun ProfileScreen(onLogout: () -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        // Top Bar - Duolingo Blue Actions
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            IconButton(onClick = { /* TODO: Share */ }) {
                Icon(Icons.Default.Share, contentDescription = "Share", tint = Color(0xFF1CB0F6))
            }
            IconButton(onClick = { /* TODO: Settings */ }) {
                Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color(0xFF1CB0F6))
            }
        }

        // Profile Header Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Mary Ann",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4B4B4B)
                    )
                    Text(
                        text = "maryann_trader",
                        fontSize = 16.sp,
                        color = Color(0xFFAFAFAF)
                    )
                    Text(
                        text = "Joined August 2023",
                        fontSize = 16.sp,
                        color = Color(0xFF4B4B4B),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
                
                // Duolingo Style Avatar with thick border
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color(0xFFE5E5E5), CircleShape)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.pipthebull),
                        contentDescription = "Profile Picture",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Edit Profile Button - Bold blue text, gray border
            OutlinedButton(
                onClick = { /* TODO: Edit logic */ },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(2.dp, Color(0xFFE5E5E5)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF1CB0F6))
            ) {
                Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "EDIT PROFILE", fontWeight = FontWeight.Bold)
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 24.dp, horizontal = 16.dp),
            thickness = 2.dp,
            color = Color(0xFFE5E5E5)
        )

        // Statistics Section
        Text(
            text = "Statistics",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4B4B4B),
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                DuolingoStatCard(
                    icon = Icons.Default.Star,
                    iconColor = Color(0xFFFF9600),
                    value = "15",
                    label = "Day streak",
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(16.dp))
                DuolingoStatCard(
                    icon = Icons.Default.Star,
                    iconColor = Color(0xFFEE82EE),
                    value = "1250",
                    label = "Total XP",
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                DuolingoStatCard(
                    icon = Icons.Default.Info,
                    iconColor = Color(0xFFFFD700),
                    value = "Gold",
                    label = "League",
                    modifier = Modifier.weight(1f)
                )
                DuolingoStatCard(
                    icon = Icons.Default.Star,
                    iconColor = Color(0xFF58CC02),
                    value = "3",
                    label = "Top finishes",
                    modifier = Modifier.weight(1f).padding(start = 16.dp)
                )
            }
        }

        // Friends Suggestions Card
        Text(
            text = "Friends",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4B4B4B),
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
        )
        
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(2.dp, Color(0xFFE5E5E5))
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Add friends to compete and stay motivated!",
                    textAlign = TextAlign.Center,
                    color = Color(0xFF777777),
                    modifier = Modifier.padding(bottom = 16.dp),
                    fontSize = 16.sp
                )
                Button(
                    onClick = { /* TODO: Add Friends */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1CB0F6)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "FIND FRIENDS", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        
        // Logout Button - Custom Red style
        Button(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF4B4B)),
            shape = RoundedCornerShape(12.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
        ) {
            Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "LOG OUT", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun DuolingoStatCard(
    icon: ImageVector,
    iconColor: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(2.dp, Color(0xFFE5E5E5))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = value,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4B4B4B)
                )
                Text(
                    text = label,
                    fontSize = 14.sp,
                    color = Color(0xFFAFAFAF)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    MyProjectTheme {
        ProfileScreen()
    }
}
