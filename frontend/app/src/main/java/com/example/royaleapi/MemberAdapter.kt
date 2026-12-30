package com.example.royaleapi

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MemberAdapter(private var items: List<DashboardItem>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_PLAYER = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is DashboardItem.ClanHeader -> TYPE_HEADER
            is DashboardItem.PlayerMember -> TYPE_PLAYER
        }
    }

    class HeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val clanName: TextView = view.findViewById(R.id.textViewClanName)
    }

    class PlayerViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val rank: TextView = view.findViewById(R.id.textViewRank)
        val name: TextView = view.findViewById(R.id.textViewName)
        val role: TextView = view.findViewById(R.id.textViewRole)
        val trophies: TextView = view.findViewById(R.id.textViewTrophies)
        val winrate: TextView = view.findViewById(R.id.textViewWinrate)
        val warPoints: TextView = view.findViewById(R.id.textViewWar)
        val league: TextView = view.findViewById(R.id.textViewLeague)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_HEADER) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_clan_header, parent, false)
            HeaderViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_member, parent, false)
            PlayerViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = items[position]
        if (holder is HeaderViewHolder && item is DashboardItem.ClanHeader) {
            holder.clanName.text = item.clanName
        } else if (holder is PlayerViewHolder && item is DashboardItem.PlayerMember) {
            val player = item.player
            
            // # Rango en el clan
            holder.rank.text = "${item.rank}"
            
            // Nombre y Rol
            holder.name.text = player.name
            holder.role.text = when(item.role) {
                "leader" -> "Líder"
                "coLeader" -> "Colíder"
                "elder" -> "Veterano"
                else -> "Miembro"
            }
            
            // Copas
            holder.trophies.text = "${player.trophies}"
            
            // Winrate porcentual
            val total = player.battleCount
            val wr = if (total > 0) (player.wins.toDouble() / total * 100).toInt() else 0
            holder.winrate.text = "$wr%"
            holder.winrate.setTextColor(if (wr >= 50) Color.parseColor("#81C784") else Color.parseColor("#E57373"))
            
            // Puntos de Guerra
            holder.warPoints.text = "${item.currentWarWins}"
            
            // Liga Calculada (Multidireccional con Respaldo de Registro)
            holder.league.text = item.leagueNameOverride ?: "Maestros I"
        }
    }

    override fun getItemCount() = items.size
}
