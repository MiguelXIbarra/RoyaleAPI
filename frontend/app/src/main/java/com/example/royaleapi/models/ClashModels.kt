package com.example.royaleapi.models

import com.google.gson.annotations.SerializedName

data class ClanResponse(
    val tag: String,
    val name: String,
    val memberList: List<ClanMember>
)

data class ClanMember(
    val tag: String,
    val name: String,
    val role: String,
    val trophies: Int,
    val donations: Int
)

data class PlayerResponse(
    val tag: String,
    val name: String,
    val trophies: Int,
    val wins: Int,
    val losses: Int,
    val battleCount: Int,
    @SerializedName("currentPathOfLegendsSeasonStatistics") val currentPoL: PathOfLegendsStats?,
    @SerializedName("previousPathOfLegendsSeasonStatistics") val prevPoL: PathOfLegendsStats?
)

data class PathOfLegendsStats(
    @SerializedName("leagueNumber") val leagueNumber: Int?, 
    @SerializedName("rating") val rating: Int?,
    @SerializedName("trophies") val trophies: Int?
)

data class LeagueStatistics(
    val currentSeason: SeasonStats?
)

data class SeasonStats(
    val trophies: Int?
)
