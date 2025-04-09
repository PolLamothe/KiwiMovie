package dev.sae.mobile.kiwimovie.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.RoundedCornersTransformation
import dev.sae.mobile.kiwimovie.data.Movie
import dev.sae.mobile.kiwimovie.data.MovieDAO
import dev.sae.mobile.kiwimovie.R

class HomeRecyclerAdapter(private val movies: List<Movie>) : RecyclerView.Adapter<HomeRecyclerAdapter.HomeRecyclerViewHolder>() {

    class HomeRecyclerViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.lm_iv)
        val textView: TextView = view.findViewById(R.id.lm_tv)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HomeRecyclerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.fragment_light_movie, parent, false)
        return HomeRecyclerViewHolder(view)
    }

    override fun onBindViewHolder(holder: HomeRecyclerViewHolder, position: Int) {
        holder.imageView.load(MovieDAO.Companion.IMAGE_PATH+movies[position].poster_path) {
            crossfade(true)
            transformations(RoundedCornersTransformation(15f))
        }
        holder.textView.text = movies[position].title
    }

    override fun getItemCount() = movies.size
}