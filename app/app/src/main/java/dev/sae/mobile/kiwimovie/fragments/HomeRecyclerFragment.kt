package dev.sae.mobile.kiwimovie.fragments

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import dev.sae.mobile.kiwimovie.MovieActivity
import dev.sae.mobile.kiwimovie.data.MovieDAO
import dev.sae.mobile.kiwimovie.R
import dev.sae.mobile.kiwimovie.adapters.HomeRecyclerAdapter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeRecyclerFragment(private val cat: String, private val dao: MovieDAO) : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_home_carousel, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.hc_rv)

        recyclerView.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val res = if (cat == "now_playing") {
                    withContext(Dispatchers.IO) { dao.findNowPlaying().await() }
                } else if (cat == "upcoming") {
                    withContext(Dispatchers.IO) { dao.findUpcoming().await() }
                } else {
                    withContext(Dispatchers.IO) { dao.findPopular().await() }
                }

                if (isAdded) {
                    recyclerView.adapter = HomeRecyclerAdapter(res.results) { movie ->
                        val intent = Intent(context, MovieActivity::class.java).apply {
                            putExtra(MovieActivity.MOVIE_ID, movie.id)
                        }
                        startActivity(intent)
                    }
                }
            } catch (e: Exception) {
                Log.e("HomeRecyclerFragment", "Error loading data", e)
            }
        }

        return view
    }
}