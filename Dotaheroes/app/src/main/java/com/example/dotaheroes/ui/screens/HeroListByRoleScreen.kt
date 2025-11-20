package com.example.dotaheroes.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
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
fun HeroListByRoleScreen(navController: NavController, role: String) {
    val heroes = HeroRepository.getHeroesByRole(role)

    val roleName = when (role) {
        "Hard Support" -> "ХАРД САППОРТ"
        "Support" -> "САППОРТ"
        "Midder" -> "МИДЛЕР"
        "Hard Lane" -> "ХАРД ЛЕЙН"
        "Easy Lane" -> "ИЗИ ЛЕЙН"
        else -> role.uppercase()
    }

    val gradientColors = when (role) {
        "Hard Support" -> listOf(BlueGradient1, BlueGradient2)
        "Support" -> listOf(BlueGradient2, BlueGradient3)
        "Midder" -> listOf(BlueGradient3, BlueGradient4)
        "Hard Lane" -> listOf(BlueGradient4, BlueGradient1)
        "Easy Lane" -> listOf(BlueGradient1, BlueGradient3)
        else -> listOf(SoftGray, SoftLightGray)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "РОЛЬ: $roleName",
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
            if (heroes.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Героев с ролью\n$roleName не найдено",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SoftText,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    // Статистика
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .shadow(
                                elevation = 8.dp,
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
                                    brush = Brush.horizontalGradient(
                                        colors = gradientColors
                                    )
                                )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "Найдено героев:",
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = FontWeight.Medium
                                        ),
                                        color = SoftDark.copy(alpha = 0.8f)
                                    )
                                    Text(
                                        text = heroes.size.toString(),
                                        style = MaterialTheme.typography.headlineMedium.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = SoftDark
                                    )
                                }

                                Text(
                                    text = roleName,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = SoftDark,
                                    letterSpacing = 1.sp
                                )
                            }
                        }
                    }

                    // Список героев
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(heroes) { hero ->
                            HeroRoleCard(
                                hero = hero,
                                onClick = { navController.navigate("hero_detail/${hero.id}") }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HeroRoleCard(
    hero: com.example.dotaheroes.data.Hero,
    onClick: () -> Unit
) {
    val attributeColor = when (hero.primaryAttr) {
        "str" -> StrengthColor
        "agi" -> AgilityColor
        "int" -> IntelligenceColor
        else -> SoftGray
    }

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(16.dp),
                spotColor = attributeColor
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SoftDarker
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(attributeColor, BlueGradient2)
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Круглый аватар героя с изображением
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(SoftDark),
                    contentAlignment = Alignment.Center
                ) {
                    if (hero.imageResId != 0) {
                        Image(
                            painter = painterResource(id = hero.imageResId),
                            contentDescription = hero.localizedName,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Text(
                            text = hero.localizedName.take(2),
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = attributeColor
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = hero.localizedName,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SoftDark,
                        letterSpacing = 0.3.sp
                    )

                    Text(
                        text = hero.roles.joinToString(" • "),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        color = SoftDark.copy(alpha = 0.8f),
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Row(
                        modifier = Modifier.padding(top = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RoleAttributeBadge(
                            text = hero.primaryAttr.uppercase(),
                            color = attributeColor
                        )
                        RoleAttributeBadge(
                            text = hero.attackType,
                            color = SoftBluePrimary
                        )
                    }
                }

                // Круглая кнопка перехода
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(SoftDark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "Подробнее",
                        modifier = Modifier.size(16.dp),
                        tint = SoftBluePrimary
                    )
                }
            }
        }
    }
}

@Composable
fun RoleAttributeBadge(text: String, color: androidx.compose.ui.graphics.Color) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(SoftDark)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold
            ),
            color = color
        )
    }
}