package com.nbs.composemigration.model

data class TopScorer(
    val name: String,
    val imageUrl: String,
    val club: Club,
    val goal: Int,
)

data class Club(
    val name: String,
    val logoUrl: String,
)

val dummyClubs = listOf(
    Club(
        name = "Manchester City",
        logoUrl = "https://resources.premierleague.com/premierleague25/badges-alt/43.svg",
    ),
    Club(
        name = "Brentford",
        logoUrl = "https://resources.premierleague.com/premierleague25/badges-alt/94.svg",
    ),
    Club(
        name = "Brighton & Hove Albion",
        logoUrl = "https://resources.premierleague.com/premierleague25/badges-alt/36.svg",
    ),
    Club(
        name = "Bournemouth",
        logoUrl = "https://resources.premierleague.com/premierleague25/badges-alt/91.svg",
    ),
    Club(
        name = "Crystal Palace",
        logoUrl = "https://resources.premierleague.com/premierleague25/badges-alt/31.svg",
    ),
    Club(
        name = "Manchester United",
        logoUrl = "https://resources.premierleague.com/premierleague25/badges-alt/1.svg",
    ),
    Club(
        name = "Chelsea",
        logoUrl = "https://resources.premierleague.com/premierleague25/badges-alt/8.svg",
    ),
    Club(
        name = "Newcastle United",
        logoUrl = "https://resources.premierleague.com/premierleague25/badges-alt/4.svg",
    ),
    Club(
        name = "Burnley",
        logoUrl = "https://resources.premierleague.com/premierleague25/badges-alt/90.svg",
    ),
)

val topScorers = listOf(
    TopScorer(
        name = "Erling Haaland",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/223094.png",
        club = dummyClubs.first(),
        goal = 14,
    ),
    TopScorer(
        name = "Igor Thiago",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/502500.png",
        club = dummyClubs.first { it.name.contains("Brentford") },
        goal = 8,
    ),
    TopScorer(
        name = "Danny Welbeck",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/50175.png",
        club = dummyClubs.first { it.name.contains("Brighton") },
        goal = 6,
    ),
    TopScorer(
        name = "Antoine Semenyo",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/437730.png",
        club = dummyClubs.first { it.name.contains("Bournemouth") },
        goal = 6,
    ),
    TopScorer(
        name = "Jean-Philippe Mateta",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/231747.png",
        club = dummyClubs.first { it.name.contains("Crystal") },
        goal = 6,
    ),
    TopScorer(
        name = "Bryan Mbeumo",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/446008.png",
        club = dummyClubs.first { it.name.contains("Manchester United") },
        goal = 5,
    ),
    TopScorer(
        name = "Junior Kroupi",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/560262.png",
        club = dummyClubs.first { it.name.contains("Bournemouth") },
        goal = 4,
    ),
    TopScorer(
        name = "João Pedro",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/475168.png",
        club = dummyClubs.first { it.name.contains("Chelsea") },
        goal = 4,
    ),
    TopScorer(
        name = "Nick Woltemade",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/470313.png",
        club = dummyClubs.first { it.name.contains("Newcastle") },
        goal = 4,
    ),
    TopScorer(
        name = "Jaidon Anthony",
        imageUrl = "https://resources.premierleague.com/premierleague25/photos/players/110x140/444180.png",
        club = dummyClubs.first { it.name.contains("Burnley") },
        goal = 4,
    ),
)