package com.example.dotaheroes.data

data class Hero(
    val id: Int,
    val name: String,
    val localizedName: String,
    val primaryAttr: String,
    val attackType: String,
    val roles: List<String>,
    val description: String,
    val lore: String,
    val baseHealth: Int,
    val baseMana: Int,
    val baseArmor: Double,
    val baseDamageMin: Int,
    val baseDamageMax: Int,
    val moveSpeed: Int,
    val complexity: Int,
    val imageResId: Int = 0
)