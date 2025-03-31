package dev.sae.mobile.kiwimovie

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class HomeViewPagerAdapter(fragmentActivity: FragmentActivity): FragmentStateAdapter(fragmentActivity) {

    private val fragments = listOf(
        LightMovieFragment("1 : En ce moment"),
        LightMovieFragment("2 : À venir"),
        LightMovieFragment("3 : Populaire")
    )

    val titres = listOf("En ce moment", "À venir", "Populaire")

    override fun getItemCount(): Int = fragments.size

    override fun createFragment(position: Int): Fragment {
        return fragments[position]
    }
}