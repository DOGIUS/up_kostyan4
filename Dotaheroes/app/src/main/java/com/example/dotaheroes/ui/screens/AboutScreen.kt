package com.example.dotaheroes.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "О РАЗРАБОТЧИКЕ",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = SoftDarker,
                    titleContentColor = SoftBluePrimary
                ),
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(SoftBluePrimary)
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Назад",
                            tint = SoftDark,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SoftDark)
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(top = 20.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(140.dp)
                            .shadow(
                                elevation = 25.dp,
                                shape = CircleShape,
                                spotColor = SoftBluePrimary
                            )
                            .background(
                                brush = Brush.radialGradient(
                                    colors = listOf(SoftBluePrimary, SoftBlueLight, SoftBlueLighter),
                                    radius = 300f
                                ),
                                shape = CircleShape
                            )
                            .clip(CircleShape)
                            .padding(6.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.myphoto),
                            contentDescription = "Фото разработчика",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Константин",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SoftBluePrimary,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Android Developer & Dota 2 Fan",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        color = SoftText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                AboutCard(
                    title = "О СЕБЕ",
                    subtitle = "Немного о разработчике",
                    icon = Icons.Default.Person,
                    gradientColors = listOf(BlueGradient1, BlueGradient2)
                ) {
                    Text(
                        text = "Я Android-разработчик с более чем 3-летним опытом создания мобильных приложений. Обожаю Dota 2 и играю с 2015 года. Люблю создавать приложения, которые объединяют мои профессиональные навыки и хобби.",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Normal,
                            lineHeight = 24.sp
                        ),
                        color = SoftDark.copy(alpha = 0.9f),
                        textAlign = TextAlign.Justify
                    )
                }

                AboutCard(
                    title = "КОНТАКТЫ",
                    subtitle = "Свяжитесь со мной",
                    icon = Icons.Default.Email,
                    gradientColors = listOf(BlueGradient2, BlueGradient3)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        ContactItem(
                            icon = Icons.Default.Email,
                            text = "chronosphere@gmail.com",
                            description = "Email"
                        )
                        ContactItem(
                            icon = Icons.Default.Settings,
                            text = "github.com/chrono",
                            description = "GitHub"
                        )
                        ContactItem(
                            icon = Icons.Default.Share,
                            text = "t.me/chrono",
                            description = "Telegram"
                        )
                    }
                }

                AboutCard(
                    title = "ЛЮБИМЫЕ ГЕРОИ",
                    subtitle = "Мой топ в Dota 2",
                    icon = Icons.Default.Star,
                    gradientColors = listOf(BlueGradient3, BlueGradient4)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        FavoriteHeroItem("Invoker", "Интеллект", IntelligenceColor)
                        FavoriteHeroItem("Juggernaut", "Ловкость", AgilityColor)
                        FavoriteHeroItem("Axe", "Сила", StrengthColor)
                        FavoriteHeroItem("Crystal Maiden", "Интеллект", IntelligenceColor)
                        FavoriteHeroItem("Pudge", "Сила", StrengthColor)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Создано с ❤️ для сообщества Dota 2",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    color = SoftText.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun AboutCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    gradientColors: List<androidx.compose.ui.graphics.Color>,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(20.dp),
                spotColor = gradientColors.first()
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = SoftDarker
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = gradientColors
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        modifier = Modifier.size(28.dp),
                        tint = SoftDark
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = SoftDark,
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Medium
                            ),
                            color = SoftDark.copy(alpha = 0.8f),
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }
                content()
            }
        }
    }
}

@Composable
fun ContactItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    description: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(SoftBluePrimary),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = description,
                modifier = Modifier.size(18.dp),
                tint = SoftDark
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Medium
            ),
            color = SoftDark.copy(alpha = 0.9f)
        )
    }
}

@Composable
fun FavoriteHeroItem(heroName: String, attribute: String, color: androidx.compose.ui.graphics.Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = heroName,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Medium
            ),
            color = SoftDark
        )
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(color)
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = attribute,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = SoftDark
            )
        }
    }
}