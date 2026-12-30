package com.example.royaleapi

import com.example.royaleapi.models.PlayerResponse

sealed class DashboardItem {
    data class ClanHeader(val clanName: String) : DashboardItem()
    data class PlayerMember(
        val player: PlayerResponse,
        val currentWarWins: Int = 0,
        val leagueNameOverride: String? = null,
        val role: String = "Miembro",
        val rank: Int = 0
    ) : DashboardItem()
}
