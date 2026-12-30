package com.example.royaleapi.network

import com.example.royaleapi.models.ClanResponse
import com.example.royaleapi.models.PlayerResponse
import com.google.gson.annotations.SerializedName
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Path

interface ClashRoyaleApi {
    @Headers("Accept: application/json", "Cache-Control: no-cache")
    @GET("clans/%23{clanTag}")
    suspend fun getClanDetails(
        @Header("Authorization") token: String,
        @Path("clanTag") clanTag: String
    ): ClanResponse

    @Headers("Accept: application/json", "Cache-Control: no-cache")
    @GET("players/%23{playerTag}")
    suspend fun getPlayerDetails(
        @Header("Authorization") token: String,
        @Path("playerTag") playerTag: String
    ): PlayerResponse

    @Headers("Accept: application/json", "Cache-Control: no-cache")
    @GET("clans/%23{clanTag}/riverracelog")
    suspend fun getClanWarLog(
        @Header("Authorization") token: String,
        @Path("clanTag") clanTag: String
    ): WarLogResponse

    @Headers("Accept: application/json", "Cache-Control: no-cache")
    @GET("clans/%23{clanTag}/currentriverrace")
    suspend fun getCurrentRiverRace(
        @Header("Authorization") token: String,
        @Path("clanTag") clanTag: String
    ): CurrentRiverRaceResponse

    @Headers("Accept: application/json", "Cache-Control: no-cache")
    @GET("players/%23{playerTag}/battlelog")
    suspend fun getPlayerBattleLog(
        @Header("Authorization") token: String,
        @Path("playerTag") playerTag: String
    ): List<BattleLogEntry>
}

data class BattleLogEntry(
    val type: String,
    @SerializedName("leagueNumber") val leagueNumber: Int?,
    val team: List<BattleParticipant>?,
    @SerializedName("pathOfLegendsLeagueNumber") val polLeagueNumber: Int?
)

data class BattleParticipant(
    val tag: String,
    @SerializedName("leagueNumber") val leagueNumber: Int?,
    @SerializedName("pathOfLegendsLeagueNumber") val polLeagueNumber: Int?,
    @SerializedName("challengePolLeagueNumber") val chalLeagueNumber: Int?
)

data class WarLogResponse(val items: List<WarLogItem>)
data class WarLogItem(
    @SerializedName("seasonId") val seasonId: Int? = null,
    @SerializedName("sectionIndex") val sectionIndex: Int = 0,
    val standings: List<ClanStanding>
)
data class ClanStanding(val clan: WarClan)
data class WarClan(val tag: String, val name: String, val participants: List<WarParticipant>)
data class WarParticipant(val tag: String, val name: String, val fame: Int)
data class CurrentRiverRaceResponse(
    val state: String? = null,
    val clan: WarClan? = null,
    @SerializedName("sectionIndex") val sectionIndex: Int? = null,
    @SerializedName("seasonId") val seasonId: Int? = null
)
