package com.example.royaleapi

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.royaleapi.network.RetrofitInstance
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val apiTokens = listOf(
        "Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzUxMiIsImtpZCI6IjI4YTMxOGY3LTAwMDAtYTFlYi03ZmExLTJjNzQzM2M2Y2NhNSJ9.eyJpc3MiOiJzdXBlcmNlbGwiLCJhdWQiOiJzdXBlcmNlbGw6Z2FtZWFwaSIsImp0aSI6IjA4ZjM5MDhiLWY1N2MtNGM5ZS04YjE4LWYxZGVkYzdlMmEzNiIsImlhdCI6MTc5NTQxMTY4MCwic3ViIjoiZGV2ZWxvcGVyL2E2OWJiMmNjLTlmZTEtNGI4Yy05ZDI3LTIxOGE4MTVlYWJhMyIsInNjb3BlcyI6WyJyb3lhbGUiXSwibGltaXRzIjpbeyJ0aWVyIjoiZGV2ZWxvcGVyL3NpbHZlciIsInR5cGUiOiJ0aHJvdHRsaW5nIn0seyJjaWRycyI6WyIxNzcuMjQxLjUyLjIwIl0sInR5cGUiOiJjbGllbnQifV19.P91yKsuXcMBw8DJ-TM8SfBb0QZf4rbAVu90igof1Jbv6XViYuGYWDhwTTgnnW-ZZUM8XcdN7SczZgq1xP_BgHQ",
        "Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzUxMiIsImtpZCI6IjI4YTMxOGY3LTAwMDAtYTFlYi03ZmExLTJjNzQzM2M2Y2NhNSJ9.eyJpc3MiOiJzdXBlcmNlbGwiLCJhdWQiOiJzdXBlcmNlbGw6Z2FtZWFwaSIsImp0aSI6ImNiYmMzNWY3LTM4NjgtNDBlNC1iODdiLTgzOTU2NzI4ODc5OSIsImlhdCI6MTc5MzA0NDQ4NSwic3ViIjoiZGV2ZWxvcGVyL2E2OWJiMmNjLTlmZTEtNGI4Yy05ZDI3LTIxOGE4MTVlYWJhMyIsInNjb3BlcyI6WyJyb3lhbGUiXSwibGltaXRzIjpbeyJ0aWVyIjoiZGV2ZWxvcGVyL3NpbHZlciIsInR5cGUiOiJ0aHJvdHRsaW5nIn0seyJjaWRycyI6WyIxODkuMTc4LjY3Ljc1Il0sInR5cGUiOiJjbGllbnQifV19.fInxvtPGPUJK0mqwohcilG_jXKqsMswNbLg0KYhIiMrdb2VSWaZix2BO27S6TDwsfSd2QYCN6na0iX2oeLu19w",
        "Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzUxMiIsImtpZCI6IjI4YTMxOGY3LTAwMDAtYTFlYi03ZmExLTJjNzQzM2M2Y2NhNSJ9.eyJpc3MiOiJzdXBlcmNlbGwiLCJhdWQiOiJzdXBlcmNlbGw6Z2FtZWFwaSIsImp0aSI6IjkyMzE2ZTEzLTdmYjYtNDM1Ny05MmIxLTFkNzU5M2Q3M2YxOCIsImlhdCI6MTc4OTY5NDc3Miwic3ViIjoiZGV2ZWxvcGVyL2E2OWJiMmNjLTlmZTEtNGI4Yy05ZDI3LTIxOGE4MTVlYWJhMyIsInNjb3BlcyI6WyJyb3lhbGUiXSwibGltaXRzIjpbeyJ0aWVyIjoiZGV2ZWxvcGVyL3NpbHZlciIsInR5cGUiOiJ0aHJvdHRsaW5nIn0seyJjaWRycyI6WyIyMDEuMTMxLjcuMjEwIl0sInR5cGUiOiJjbGllbnQifV19.Qv4NxJNiazxeGvnYdgi7L-ltP5LF_Yfzj_v--bOkErSrMSWyrY5djiVoVZaJ2lAXR-6N4EsgLB_MLC_BEX4i8A",
        "Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzUxMiIsImtpZCI6IjI4YTMxOGY3LTAwMDAtYTFlYi03ZmExLTJjNzQzM2M2Y2NhNSJ9.eyJpc3MiOiJzdXBlcmNlbGwiLCJhdWQiOiJzdXBlcmNlbGw6Z2FtZWFwaSIsImp0aSI6ImYzMWUyYzk1LTlkZDMtNDRiYS1hOGRiLWY5YTkxNGY1ZDc3YyIsImlhdCI6MTc5MzQ3ODI4OCwic3ViIjoiZGV2ZWxvcGVyL2E2OWJiMmNjLTlmZTEtNGI4Yy05ZDI3LTIxOGE4MTVlYWJhMyIsInNjb3BlcyI6WyJyb3lhbGUiXSwibGltaXRzIjpbeyJ0aWVyIjoiZGV2ZWxvcGVyL3NpbHZlciIsInR5cGUiOiJ0aHJvdHRsaW5nIn0seyJjaWRycyI6WyIxODkuMTc4LjgxLjI1MSJdLCJ0eXBlIjoiY2xpZW50In1dfQ.qBAafVzE68bZ48zoynnO9Zou34_cAVc5r-gmDbZuMnxvSqGa23D4AurcHe5yAirDfWSpWyTRb3-EYtmKoDLc7A"
    )
    private var activeToken = apiTokens[0]
    private val clanTags = listOf("GPVVUYR0", "GLPQR0P0", "QU2Q2RCJ")

    private lateinit var adapter: MemberAdapter
    private val dashboardItems = mutableListOf<DashboardItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.recyclerViewMembers)
        val btnFetch = findViewById<Button>(R.id.buttonFetch)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val tvStatus = findViewById<TextView>(R.id.textViewStatus)

        adapter = MemberAdapter(dashboardItems)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        btnFetch.setOnClickListener {
            fetchDashboardData(progressBar, tvStatus)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun fetchDashboardData(progressBar: ProgressBar, tvStatus: TextView) {
        lifecycleScope.launch {
            try {
                progressBar.visibility = View.VISIBLE
                tvStatus.visibility = View.GONE
                dashboardItems.clear()
                adapter.notifyDataSetChanged()

                suspend fun <T> withRetry(call: suspend (String) -> T): T {
                    var lastException: Exception? = null
                    val startIndex = apiTokens.indexOf(activeToken).takeIf { it >= 0 } ?: 0
                    val orderedTokens = apiTokens.subList(startIndex, apiTokens.size) + apiTokens.subList(0, startIndex)

                    for (token in orderedTokens) {
                        try {
                            val result = call(token)
                            activeToken = token
                            return result
                        } catch (e: Exception) {
                            lastException = e
                            if (e.message?.contains("403") != true) {
                                throw e
                            }
                        }
                    }
                    throw lastException ?: Exception("403 Forbidden")
                }

                for (cleanTag in clanTags) {
                    val clan = withRetry { RetrofitInstance.api.getClanDetails(it, cleanTag) }
                    val warLog = withRetry { RetrofitInstance.api.getClanWarLog(it, cleanTag) }
                    val currentWar = try { withRetry { RetrofitInstance.api.getCurrentRiverRace(it, cleanTag) } } catch(e:Exception) { null }
                    
                    val playerSeasonFame = mutableMapOf<String, Int>()
                    val latestWar = warLog.items.firstOrNull()
                    val targetSeasonId = currentWar?.seasonId ?: latestWar?.seasonId

                    var maxAllowedSectionIndex = currentWar?.sectionIndex ?: ((latestWar?.sectionIndex ?: 0) + 1)

                    for (item in warLog.items) {
                        if (targetSeasonId != null && item.seasonId != null && item.seasonId != targetSeasonId) {
                            break
                        }

                        if (item.sectionIndex >= maxAllowedSectionIndex) {
                            break
                        }

                        item.standings.find { it.clan.tag.contains(cleanTag, ignoreCase = true) }?.clan?.participants?.forEach { p ->
                            val pTag = p.tag.replace("#", "").uppercase()
                            playerSeasonFame[pTag] = (playerSeasonFame[pTag] ?: 0) + p.fame
                        }

                        maxAllowedSectionIndex = item.sectionIndex

                        if (item.sectionIndex == 0) {
                            break
                        }
                    }

                    if (currentWar?.state != "training" && currentWar?.state != "collectionDay") {
                        val isSameSeason = targetSeasonId == null || currentWar?.seasonId == null || currentWar.seasonId == targetSeasonId
                        if (isSameSeason) {
                            currentWar?.clan?.participants?.forEach { p ->
                                val pTag = p.tag.replace("#", "").uppercase()
                                playerSeasonFame[pTag] = (playerSeasonFame[pTag] ?: 0) + p.fame
                            }
                        }
                    }

                    val playerDetailsList = mutableListOf<DashboardItem.PlayerMember>()
                    for (member in clan.memberList) {
                        try {
                            val pTag = member.tag.replace("#", "").uppercase()
                            tvStatus.visibility = View.VISIBLE
                            tvStatus.text = "Actualizando: ${member.name}"

                            val player = withRetry { RetrofitInstance.api.getPlayerDetails(it, pTag) }
                            
                            var n = player.currentPoL?.leagueNumber ?: 0
                            val r = player.currentPoL?.rating ?: 0
                            
                            if (n == 0 && r == 0) {
                                try {
                                    val log = withRetry { RetrofitInstance.api.getPlayerBattleLog(it, pTag) }
                                    for (battle in log) {
                                        if (battle.type.contains("pathOfLegend", ignoreCase = true)) {
                                            val me = battle.team?.find { it.tag.replace("#", "").equals(pTag, ignoreCase = true) }
                                            val battleLeague = me?.leagueNumber 
                                                ?: me?.polLeagueNumber 
                                                ?: me?.chalLeagueNumber 
                                                ?: battle.leagueNumber 
                                                ?: battle.polLeagueNumber

                                            if (battleLeague != null && battleLeague > 0) {
                                                n = battleLeague
                                                break
                                            }
                                        }
                                    }
                                } catch (e: Exception) { }
                            }

                            val resolvedLeagueName = when {
                                r > 0 || n == 7 || n == 10 -> "Definitivos"
                                n == 6 || n == 9 -> "Nobles"
                                n == 5 || n == 8 -> "G. Campeones"
                                n == 4 -> "Campeones"
                                n == 3 -> "Maestros III"
                                n == 2 -> "Maestros II"
                                n == 1 -> "Maestros I"
                                else -> "Aspirante"
                            }
                            
                            val seasonFame = playerSeasonFame[pTag] ?: 0
                            playerDetailsList.add(DashboardItem.PlayerMember(
                                player = player,
                                currentWarWins = seasonFame,
                                leagueNameOverride = resolvedLeagueName,
                                role = member.role
                            ))
                        } catch (e: Exception) { }
                    }

                    val sorted = playerDetailsList.sortedWith(
                        compareByDescending<DashboardItem.PlayerMember> { it.currentWarWins }
                        .thenByDescending { it.player.trophies }
                    )

                    dashboardItems.add(DashboardItem.ClanHeader(clan.name))
                    sorted.forEachIndexed { index, playerItem ->
                        dashboardItems.add(playerItem.copy(rank = index + 1))
                    }
                    
                    adapter.notifyDataSetChanged()
                    tvStatus.visibility = View.GONE
                }
            } catch (e: Exception) {
                if (e.message?.contains("403") == true) {
                    val publicIp = try { RetrofitInstance.ipDetector.getPublicIp() } catch (_: Exception) { "No detectada" }
                    tvStatus.text = "Error 403: Tu IP pública es $publicIp. Debes registrar esta IP en https://developer.clashroyale.com"
                } else {
                    tvStatus.text = "Error: ${e.message}"
                }
                tvStatus.visibility = View.VISIBLE
            } finally {
                progressBar.visibility = View.GONE
            }
        }
    }
}
