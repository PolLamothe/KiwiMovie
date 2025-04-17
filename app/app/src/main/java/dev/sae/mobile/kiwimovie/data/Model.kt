package dev.sae.mobile.kiwimovie.data

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
data class Movie(
    val adult: Boolean,
    val backdrop_path: String?,
    val genre_ids: List<Int>,
    val id: Int,
    val original_language: String,
    val original_title: String,
    val overview: String,
    val popularity: Double,
    val poster_path: String?,
    val release_date: String,
    val title: String,
    val video: Boolean,
    val vote_average: Double,
    val vote_count: Int
) : Parcelable{
    fun getYear() : Int{
        if (release_date.isNotBlank()) {
            return release_date.split("-")[0].toInt()
        } else {
            return 0
        }
    }

    override fun toString(): String {
        return "${title} (${getYear()})"
    }
}

@Serializable
data class Dates(
    val maximum: String,
    val minimum: String
)

@Serializable
data class ApiResponse(
    val dates: Dates? = null,
    val page: Int,
    val results: List<Movie>,
    val total_pages: Int,
    val total_results: Int
)

@Serializable
data class Genre(
    val genres: List<GenreX>
)

@Serializable
data class GenreX(
    val id: Int,
    val name: String
){
    override fun toString(): String {
        return name
    }
}

@Serializable
@Parcelize
data class Movies(
    val page: Int,
    val results: List<Movie>,
    val total_pages: Int,
    val total_results: Int
) : Parcelable

@Serializable
data class Persons(
    val page: Int,
    val results: List<Person>,
    val total_pages: Int,
    val total_results: Int
)

@Serializable
data class Person(
    val adult: Boolean,
    val gender: Int,
    val id: Int,
    val known_for: List<KnownFor>?,
    val known_for_department: String?,
    val name: String,
    val original_name: String,
    val popularity: Double,
    val profile_path: String?,
)

@Serializable
data class KnownFor(
    val adult: Boolean,
    val backdrop_path: String? = null,
    val genre_ids: List<Int>,
    val id: Int,
    val name : String? = null,
    val media_type: String? = null,
    val original_name : String? = null,
    val original_language: String? = null,
    val original_title: String? = null,
    val overview: String,
    val first_air_date : String? = null,
    val popularity: Double? = null,
    val poster_path: String? = null,
    val release_date: String? = null,
    val title: String? = null,
    val video: Boolean? = null,
    val vote_average: Double? = null,
    val vote_count: Int? = null,
    val origin_country : Array<String>? = null,
)