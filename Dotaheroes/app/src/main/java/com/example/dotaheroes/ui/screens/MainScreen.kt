package com.example.dotaheroes.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dotaheroes.R
import com.example.dotaheroes.ui.theme.*

@Composable
fun MainScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftDark)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(40.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 40.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .shadow(30.dp, CircleShape, spotColor = SoftBluePrimary)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(SoftBluePrimary, SoftBlueLight, SoftBlueLighter),
                                radius = 250f
                            ),
                            shape = CircleShape
                        )
                        .clip(CircleShape)
                        .padding(8.dp)
                        .background(SoftDark, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.dota_logo),
                        contentDescription = "Dota 2 Logo",
                        modifier = Modifier.size(65.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "DOTA 2",
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontWeight = FontWeight.Black,
                        fontSize = 36.sp
                    ),
                    color = SoftBluePrimary,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "ЭНЦИКЛОПЕДИЯ ГЕРОЕВ",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp,
                        fontSize = 12.sp
                    ),
                    color = SoftText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RoundNavigationButton(
                        icon = Icons.Default.Menu,
                        text = "Атрибуты",
                        onClick = { navController.navigate("attributes_screen") },
                        gradientColors = listOf(BlueGradient1, BlueGradient2),
                        modifier = Modifier.size(100.dp)
                    )

                    RoundNavigationButton(
                        icon = Icons.Default.Person,
                        text = "Роли",
                        onClick = { navController.navigate("roles_screen") },
                        gradientColors = listOf(BlueGradient2, BlueGradient3),
                        modifier = Modifier.size(100.dp)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RoundNavigationButton(
                        icon = Icons.Default.List,
                        text = "Все герои",
                        onClick = { navController.navigate("all_heroes_screen") },
                        gradientColors = listOf(BlueGradient3, BlueGradient4),
                        modifier = Modifier.size(100.dp)
                    )

                    RoundNavigationButton(
                        icon = Icons.Default.Info,
                        text = "О приложении",
                        onClick = { navController.navigate("about_screen") },
                        gradientColors = listOf(BlueGradient4, BlueGradient1),
                        modifier = Modifier.size(100.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun RoundNavigationButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    onClick: () -> Unit,
    gradientColors: List<androidx.compose.ui.graphics.Color>,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Card(
            onClick = onClick,
            modifier = modifier
                .shadow(
                    elevation = 15.dp,
                    shape = CircleShape,
                    spotColor = gradientColors.first()
                ),
            shape = CircleShape,
            colors = CardDefaults.cardColors(
                containerColor = SoftDarker
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.radialGradient(
                            colors = gradientColors
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = text,
                    modifier = Modifier.size(32.dp),
                    tint = SoftDark
                )
            }
        }

        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp
            ),
            color = SoftText,
            textAlign = TextAlign.Center
        )
    }
}