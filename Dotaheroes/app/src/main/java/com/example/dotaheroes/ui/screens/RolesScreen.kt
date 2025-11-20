package com.example.dotaheroes.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dotaheroes.data.HeroRepository
import com.example.dotaheroes.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RolesScreen(navController: NavController) {
    val roles = HeroRepository.getRoles()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "ПОЗИЦИИ ГЕРОЕВ",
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
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(roles) { role ->
                    RoleCard(
                        role = role,
                        heroCount = HeroRepository.getHeroesByRole(role).size,
                        onClick = { navController.navigate("hero_list/role/$role") }
                    )
                }
            }
        }
    }
}

@Composable
fun RoleCard(
    role: String,
    heroCount: Int,
    onClick: () -> Unit
) {
    val (icon, gradient, description) = getRoleInfo(role)

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(16.dp),
                spotColor = gradient.first()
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
                        colors = gradient
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(SoftDark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = role,
                        modifier = Modifier.size(28.dp),
                        tint = gradient.first()
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = role.uppercase(),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SoftDark,
                        letterSpacing = 0.5.sp
                    )

                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        color = SoftDark.copy(alpha = 0.8f),
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Text(
                        text = "$heroCount героев",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = SoftDark.copy(alpha = 0.9f),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(SoftDark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "Перейти",
                        modifier = Modifier.size(18.dp),
                        tint = gradient.first()
                    )
                }
            }
        }
    }
}

@Composable
fun getRoleInfo(role: String): Triple<ImageVector, List<androidx.compose.ui.graphics.Color>, String> {
    return when (role) {
        "Hard Support" -> Triple(
            Icons.Default.FavoriteBorder,
            listOf(SoftBlueAccent, BlueGradient2),
            "Полная поддержка, покупает предметы команде"
        )
        "Support" -> Triple(
            Icons.Default.Favorite,
            listOf(SoftBlueLight, SoftBluePrimary),
            "Поддержка, помогает керри и контролирует карту"
        )
        "Midder" -> Triple(
            Icons.Default.Star,
            listOf(BlueGradient3, BlueGradient4),
            "Мидлейнер, получает опыт и создает пространство"
        )
        "Hard Lane" -> Triple(
            Icons.Default.Home,
            listOf(StrengthColor, BlueGradient1),
            "Оффлейнер, танк и инициатор командных драк"
        )
        "Easy Lane" -> Triple(
            Icons.Default.Close,
            listOf(AgilityColor, BlueGradient2),
            "Керри, основной урон команды в поздней стадии"
        )
        else -> Triple(
            Icons.Default.Person,
            listOf(SoftGray, SoftLightGray),
            "Неизвестная роль"
        )
    }
}