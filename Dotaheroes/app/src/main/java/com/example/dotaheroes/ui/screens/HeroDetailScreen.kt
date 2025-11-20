package com.example.dotaheroes.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import com.example.dotaheroes.data.HeroRepository
import com.example.dotaheroes.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeroDetailScreen(navController: NavController, heroId: Int) {
    val hero = HeroRepository.getAllHeroes().find { it.id == heroId }

    if (hero == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SoftDark),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Герой не найден",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = SoftText
            )
        }
        return
    }

    val attributeColor = when (hero.primaryAttr) {
        "str" -> StrengthColor
        "agi" -> AgilityColor
        "int" -> IntelligenceColor
        else -> SoftGray
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        hero.localizedName,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold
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
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                HeroHeaderCard(hero, attributeColor)

                // Компактные карточки в строку
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HeroInfoCard(hero, attributeColor, Modifier.weight(1f))
                    HeroStatsCard(hero, attributeColor, Modifier.weight(1f))
                }

                HeroDescriptionCard(hero, attributeColor)
                HeroRolesCard(hero, attributeColor)
            }
        }
    }
}

@Composable
fun HeroHeaderCard(hero: com.example.dotaheroes.data.Hero, attributeColor: androidx.compose.ui.graphics.Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 15.dp,
                shape = RoundedCornerShape(20.dp),
                spotColor = attributeColor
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
                        colors = listOf(attributeColor, BlueGradient2)
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(SoftDark),
                    contentAlignment = Alignment.Center
                ) {
                    if (hero.imageResId != 0) {
                        Image(
                            painter = painterResource(id = hero.imageResId),
                            contentDescription = hero.localizedName,
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Text(
                            text = hero.localizedName.take(2),
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontWeight = FontWeight.Black
                            ),
                            color = attributeColor
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = hero.localizedName,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SoftDark,
                        letterSpacing = 0.8.sp
                    )

                    Text(
                        text = hero.roles.joinToString(" • "),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        color = SoftDark.copy(alpha = 0.9f),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

// Остальные функции остаются без изменений...
@Composable
fun HeroInfoCard(hero: com.example.dotaheroes.data.Hero, attributeColor: androidx.compose.ui.graphics.Color, modifier: Modifier = Modifier) {
    DetailCard(
        title = "ОСНОВНАЯ ИНФОРМАЦИЯ",
        icon = Icons.Default.Info,
        gradientColors = listOf(BlueGradient1, BlueGradient2),
        modifier = modifier
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            InfoRow("Атрибут", hero.primaryAttr.uppercase(), attributeColor)
            InfoRow("Тип атаки", hero.attackType, SoftBluePrimary)
            InfoRow("Сложность", "★".repeat(hero.complexity), SoftBlueLighter)
        }
    }
}

@Composable
fun HeroStatsCard(hero: com.example.dotaheroes.data.Hero, attributeColor: androidx.compose.ui.graphics.Color, modifier: Modifier = Modifier) {
    DetailCard(
        title = "СТАТИСТИКА",
        icon = Icons.Default.Settings,
        gradientColors = listOf(BlueGradient2, BlueGradient3),
        modifier = modifier
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            StatRow("Здоровье", hero.baseHealth.toString(), StrengthColor)
            StatRow("Мана", hero.baseMana.toString(), IntelligenceColor)
            StatRow("Броня", hero.baseArmor.toString(), AgilityColor)
            StatRow("Урон", "${hero.baseDamageMin}-${hero.baseDamageMax}", SoftBluePrimary)
            StatRow("Скорость", "${hero.moveSpeed}", SoftBlueAccent)
        }
    }
}

@Composable
fun HeroDescriptionCard(hero: com.example.dotaheroes.data.Hero, attributeColor: androidx.compose.ui.graphics.Color) {
    DetailCard(
        title = "ОПИСАНИЕ",
        icon = Icons.Default.Info,
        gradientColors = listOf(BlueGradient3, BlueGradient4)
    ) {
        Text(
            text = hero.description,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Normal,
                lineHeight = 22.sp
            ),
            color = SoftDark.copy(alpha = 0.9f),
            textAlign = TextAlign.Justify
        )
    }
}

@Composable
fun HeroRolesCard(hero: com.example.dotaheroes.data.Hero, attributeColor: androidx.compose.ui.graphics.Color) {
    DetailCard(
        title = "РОЛИ",
        icon = Icons.Default.Person,
        gradientColors = listOf(BlueGradient4, BlueGradient1)
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            hero.roles.forEach { role ->
                RoleBadge(role)
            }
        }
    }
}

@Composable
fun DetailCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    gradientColors: List<androidx.compose.ui.graphics.Color>,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(16.dp),
                spotColor = gradientColors.first()
            ),
        shape = RoundedCornerShape(16.dp),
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
                    .padding(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        modifier = Modifier.size(20.dp),
                        tint = SoftDark
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SoftDark,
                        letterSpacing = 0.5.sp
                    )
                }
                content()
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Medium
            ),
            color = SoftDark.copy(alpha = 0.9f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            color = color
        )
    }
}

@Composable
fun StatRow(stat: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stat,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Medium
            ),
            color = SoftDark.copy(alpha = 0.9f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            color = SoftDark
        )
    }
}

@Composable
fun RoleBadge(role: String) {
    val roleColor = when (role) {
        "Hard Support" -> BlueGradient1
        "Support" -> BlueGradient2
        "Midder" -> BlueGradient3
        "Hard Lane" -> BlueGradient4
        "Easy Lane" -> SoftBluePrimary
        else -> SoftLightGray
    }

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(roleColor)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = role,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Bold
            ),
            color = SoftDark
        )
    }
}