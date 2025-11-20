// data/HeroRepository.kt
package com.example.dotaheroes.data

import com.example.dotaheroes.R

object HeroRepository {
    fun getAllHeroes(): List<Hero> {
        return listOf(
            Hero(
                id = 1,
                name = "npc_dota_hero_antimage",
                localizedName = "Anti-Mage",
                primaryAttr = "agi",
                attackType = "Melee",
                roles = listOf("Easy Lane"),
                description = "Могущий охотник на магов, способный отражать заклинания и истощать ману врагов.",
                lore = "Монах, посвятивший свою жизнь искоренению магии после того, как магическое наводнение уничтожило его деревню.",
                baseHealth = 530,
                baseMana = 291,
                baseArmor = 2.0,
                baseDamageMin = 29,
                baseDamageMax = 33,
                moveSpeed = 310,
                complexity = 2,
                imageResId = R.drawable.antimage
            ),
            Hero(
                id = 2,
                name = "npc_dota_hero_axe",
                localizedName = "Axe",
                primaryAttr = "str",
                attackType = "Melee",
                roles = listOf("Hard Lane"),
                description = "Жестокий воин, провоцирующий врагов на атаку и наносящий урон вокруг себя.",
                lore = "Бывший гладиатор, ставший командиром Красной Орды после того, как победил всех своих соперников.",
                baseHealth = 625,
                baseMana = 234,
                baseArmor = 2.0,
                baseDamageMin = 30,
                baseDamageMax = 34,
                moveSpeed = 310,
                complexity = 1,
                imageResId = R.drawable.axe
            ),
            Hero(
                id = 3,
                name = "npc_dota_hero_invoker",
                localizedName = "Invoker",
                primaryAttr = "int",
                attackType = "Ranged",
                roles = listOf("Midder"),
                description = "Маг, владеющий множеством заклинаний, комбинируя элементы в различных сочетаниях.",
                lore = "Древний маг, помнящий времена до падения Закарума, обладающий знанием бесчисленных заклинаний.",
                baseHealth = 530,
                baseMana = 351,
                baseArmor = 1.0,
                baseDamageMin = 29,
                baseDamageMax = 35,
                moveSpeed = 285,
                complexity = 3,
                imageResId = R.drawable.invoker
            ),
            Hero(
                id = 4,
                name = "npc_dota_hero_juggernaut",
                localizedName = "Juggernaut",
                primaryAttr = "agi",
                attackType = "Melee",
                roles = listOf("Easy Lane"),
                description = "Ловкий воин, способный уклоняться от атак и наносить смертоносные удары своим клинком.",
                lore = "Последний выживший из расы мечемастеров, ищущий достойных противников для совершенствования своего искусства.",
                baseHealth = 540,
                baseMana = 243,
                baseArmor = 2.0,
                baseDamageMin = 32,
                baseDamageMax = 36,
                moveSpeed = 305,
                complexity = 1,
                imageResId = R.drawable.juggernaut
            ),
            Hero(
                id = 5,
                name = "npc_dota_hero_crystal_maiden",
                localizedName = "Crystal Maiden",
                primaryAttr = "int",
                attackType = "Ranged",
                roles = listOf("Hard Support"),
                description = "Маг ледяной стихии, замораживающий врагов и усиливающий ману союзников.",
                lore = "Принцесса ледяной пустоши, обучавшаяся магии у самого древнего дракона.",
                baseHealth = 480,
                baseMana = 291,
                baseArmor = 0.0,
                baseDamageMin = 32,
                baseDamageMax = 38,
                moveSpeed = 280,
                complexity = 1,
                imageResId = R.drawable.crystal_maiden
            ),
            Hero(
                id = 6,
                name = "npc_dota_hero_pudge",
                localizedName = "Pudge",
                primaryAttr = "str",
                attackType = "Melee",
                roles = listOf("Hard Lane", "Support"),
                description = "Мясник с крюком, способный притягивать врагов и наносить урон своим гниением.",
                lore = "Бывший мясник, нашедший свое призвание в сборе трупов на полях сражений.",
                baseHealth = 650,
                baseMana = 208,
                baseArmor = 1.0,
                baseDamageMin = 35,
                baseDamageMax = 41,
                moveSpeed = 280,
                complexity = 2,
                imageResId = R.drawable.pudge
            ),
            Hero(
                id = 7,
                name = "npc_dota_hero_earthshaker",
                localizedName = "Earthshaker",
                primaryAttr = "str",
                attackType = "Melee",
                roles = listOf("Hard Support", "Support"),
                description = "Повелитель земли, способный сотрясать землю и создавать каменные преграды.",
                lore = "Древний элементаль, пробужденный от тысячелетнего сна землетрясением.",
                baseHealth = 640,
                baseMana = 291,
                baseArmor = 2.0,
                baseDamageMin = 27,
                baseDamageMax = 37,
                moveSpeed = 310,
                complexity = 2,
                imageResId = R.drawable.earthshaker
            ),
            Hero(
                id = 8,
                name = "npc_dota_hero_lina",
                localizedName = "Lina",
                primaryAttr = "int",
                attackType = "Ranged",
                roles = listOf("Midder", "Support"),
                description = "Повелительница огня, сжигающая врагов своими пиромантическими способностями.",
                lore = "Сестра Crystal Maiden, выбравшая путь огненной магии вместо ледяной.",
                baseHealth = 510,
                baseMana = 351,
                baseArmor = 1.0,
                baseDamageMin = 35,
                baseDamageMax = 41,
                moveSpeed = 290,
                complexity = 2,
                imageResId = R.drawable.lina
            ),
            Hero(
                id = 9,
                name = "npc_dota_hero_lion",
                localizedName = "Lion",
                primaryAttr = "int",
                attackType = "Ranged",
                roles = listOf("Hard Support", "Support"),
                description = "Демонический маг, способный превращать врагов в камень и поглощать их ману.",
                lore = "Бывший человек, продавший душу демонам в обмен на магическую силу.",
                baseHealth = 520,
                baseMana = 312,
                baseArmor = 2.0,
                baseDamageMin = 29,
                baseDamageMax = 35,
                moveSpeed = 290,
                complexity = 1,
                imageResId = R.drawable.lion
            ),
            Hero(
                id = 10,
                name = "npc_dota_hero_zeus",
                localizedName = "Zeus",
                primaryAttr = "int",
                attackType = "Ranged",
                roles = listOf("Midder"),
                description = "Бог грома, поражающий врагов молниями с небес.",
                lore = "Повелитель Олимпа, снизошедший на землю, чтобы доказать свое могущество.",
                baseHealth = 560,
                baseMana = 351,
                baseArmor = 2.0,
                baseDamageMin = 33,
                baseDamageMax = 41,
                moveSpeed = 295,
                complexity = 1,
                imageResId = R.drawable.zeus
            ),
            Hero(
                id = 11,
                name = "npc_dota_hero_phantom_assassin",
                localizedName = "Phantom Assassin",
                primaryAttr = "agi",
                attackType = "Melee",
                roles = listOf("Easy Lane"),
                description = "Смертоносная убийца, способная наносить критический урон и уклоняться от атак.",
                lore = "Член гильдии убийц, обученная искусству бесшумного убийства.",
                baseHealth = 550,
                baseMana = 234,
                baseArmor = 1.0,
                baseDamageMin = 33,
                baseDamageMax = 35,
                moveSpeed = 305,
                complexity = 1,
                imageResId = R.drawable.phantom_assassin
            ),
            Hero(
                id = 12,
                name = "npc_dota_hero_sniper",
                localizedName = "Sniper",
                primaryAttr = "agi",
                attackType = "Ranged",
                roles = listOf("Easy Lane"),
                description = "Дальнобойный стрелок, атакующий с огромной дистанции.",
                lore = "Гном-изобретатель, создавший уникальную снайперскую винтовку.",
                baseHealth = 500,
                baseMana = 234,
                baseArmor = 2.0,
                baseDamageMin = 21,
                baseDamageMax = 27,
                moveSpeed = 285,
                complexity = 1,
                imageResId = R.drawable.sniper
            ),
            Hero(
                id = 13,
                name = "npc_dota_hero_tidehunter",
                localizedName = "Tidehunter",
                primaryAttr = "str",
                attackType = "Melee",
                roles = listOf("Hard Lane"),
                description = "Могучий морской охотник, способный оглушать врагов своим мощным ультом.",
                lore = "Древнее морское существо, охраняющее глубины океана.",
                baseHealth = 640,
                baseMana = 260,
                baseArmor = 1.0,
                baseDamageMin = 30,
                baseDamageMax = 36,
                moveSpeed = 300,
                complexity = 1,
                imageResId = R.drawable.tidehunter
            ),
            Hero(
                id = 14,
                name = "npc_dota_hero_windrunner",
                localizedName = "Windranger",
                primaryAttr = "int",
                attackType = "Ranged",
                roles = listOf("Midder", "Support"),
                description = "Ловкая лучница, способная выпускать смертоносные стрелы и управлять ветром.",
                lore = "Хранительница леса, владеющая магией ветра и стрельбы из лука.",
                baseHealth = 520,
                baseMana = 291,
                baseArmor = 1.0,
                baseDamageMin = 26,
                baseDamageMax = 38,
                moveSpeed = 295,
                complexity = 2,
                imageResId = R.drawable.windrunner
            ),
            Hero(
                id = 15,
                name = "npc_dota_hero_omniknight",
                localizedName = "Omniknight",
                primaryAttr = "str",
                attackType = "Melee",
                roles = listOf("Hard Support"),
                description = "Святой рыцарь, исцеляющий союзников и защищающий их от урона.",
                lore = "Паладин, посвятивший себя служению свету и защите невинных.",
                baseHealth = 620,
                baseMana = 234,
                baseArmor = 3.0,
                baseDamageMin = 31,
                baseDamageMax = 41,
                moveSpeed = 315,
                complexity = 1,
                imageResId = R.drawable.omniknight
            )
        )
    }

    fun getHeroById(id: Int): Hero? {
        return getAllHeroes().find { it.id == id }
    }

    fun getHeroesByAttribute(attribute: String): List<Hero> {
        return getAllHeroes().filter { it.primaryAttr == attribute }
    }

    fun getHeroesByRole(role: String): List<Hero> {
        return getAllHeroes().filter { it.roles.contains(role) }
    }

    fun getHeroesByComplexity(complexity: Int): List<Hero> {
        return getAllHeroes().filter { it.complexity == complexity }
    }

    fun getRoles(): List<String> = listOf("Hard Support", "Support", "Midder", "Hard Lane", "Easy Lane")
}