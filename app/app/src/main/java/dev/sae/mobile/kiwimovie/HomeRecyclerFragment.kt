package dev.sae.mobile.kiwimovie

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers

class HomeRecyclerFragment(private val cat: String) : Fragment() {

    private val dao = MovieDAO()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_home_carousel, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.hc_rv)

        recyclerView.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        lifecycleScope.launch {
            try {
                val res = if (cat == "now_playing") {
                    withContext(Dispatchers.IO) { dao.findNowPlaying().await() }
                } else if (cat == "upcoming") {
                    withContext(Dispatchers.IO) { dao.findUpcoming().await() }
                } else {
                    withContext(Dispatchers.IO) { dao.findPopular().await() }
                }
                recyclerView.adapter = HomeRecyclerAdapter(res.results)
            } catch (e: Exception) {
                println(e)
            }
        }

        return view
    }
}
