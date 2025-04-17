package dev.sae.mobile.kiwimovie.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import dev.sae.mobile.kiwimovie.data.MovieDAO
import dev.sae.mobile.kiwimovie.fragments.HomeRecyclerFragment

class HomeViewPagerAdapter(fragmentActivity: FragmentActivity): FragmentStateAdapter(fragmentActivity) {

    private val categories = listOf("now_playing", "upcoming", "popular","favorite")  // Catégories API

    val titres = listOf("En ce moment", "À venir", "Populaire","Favoris")

    override fun getItemCount(): Int = categories.size

    override fun createFragment(position: Int): Fragment {
        return HomeRecyclerFragment(categories[position], MovieDAO.instance)
    }
}