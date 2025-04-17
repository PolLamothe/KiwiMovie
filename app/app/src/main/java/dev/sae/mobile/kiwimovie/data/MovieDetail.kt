package dev.sae.mobile.kiwimovie.data

import kotlinx.serialization.Serializable

@Serializable
data class MovieDetail(
    val adult: Boolean,
    val backdrop_path: String?,
    val belongs_to_collection: BelongsToCollection? = null,
    val budget: Int,
    val genres: List<GenreX>,
    val homepage: String,
    val id: Int,
    val imdb_id: String? = null,
    val origin_country: List<String>,
    val original_language: String,
    val original_title: String,
    val overview: String,
    val popularity: Double,
    val poster_path: String?,
    val production_companies: List<ProductionCompany>,
    val production_countries: List<ProductionCountry>,
    val release_date: String,
    val revenue: Int,
    val runtime: Int,
    val spoken_languages: List<SpokenLanguage>,
    val status: String,
    val tagline: String,
    val title: String,
    val video: Boolean,
    val vote_average: Float,
    val vote_count: Int
){
    fun toMovie() : Movie{
        return Movie(adult,backdrop_path, genres.map{it.id},id,original_language,original_title,overview,popularity,poster_path,release_date,title,video,vote_average.toDouble(),vote_count)
    }
}

@Serializable
data class BelongsToCollection(
    val backdrop_path: String? = null,
    val id: Int,
    val name: String,
    val poster_path: String? = null
)

@Serializable
data class ProductionCompany(
    val id: Int,
    val logo_path: String? = null,
    val name: String,
    val origin_country: String
)

@Serializable
data class ProductionCountry(
    val iso_3166_1: String,
    val name: String
){
    override fun toString(): String {
        return name
    }
}

@Serializable
data class SpokenLanguage(
    val english_name: String,
    val iso_639_1: String,
    val name: String
)