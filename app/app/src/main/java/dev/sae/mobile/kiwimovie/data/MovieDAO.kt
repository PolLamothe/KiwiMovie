package dev.sae.mobile.kiwimovie.data

import android.util.Log
import dev.sae.mobile.kiwimovie.BuildConfig
import io.ktor.client.*
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.*
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.observer.ResponseObserver
import io.ktor.client.request.get
import io.ktor.http.HttpHeaders
import io.ktor.http.headers
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.*
import kotlinx.serialization.json.Json
import java.util.Locale

class MovieDAO private constructor() {

    private val apiHeaders = headers {
        append(HttpHeaders.Accept, "application/json")
    }

    val locale = Locale.getDefault()

    private val commonParameters = if (locale.language == "en") {
        "api_key=${BuildConfig.API_KEY}&language=en-US&adult=false"
    } else {
        "api_key=${BuildConfig.API_KEY}&language=fr-FR&adult=false"
    }


    fun findNowPlaying(): Deferred<ApiResponse> {
        return CoroutineScope(Dispatchers.IO).async {
            client.get("https://api.themoviedb.org/3/movie/now_playing?${commonParameters}&page=1") {
                apiHeaders
            }.body<ApiResponse>()
        }
    }

    fun findUpcoming(): Deferred<ApiResponse> {
        return CoroutineScope(Dispatchers.IO).async {
            client.get("https://api.themoviedb.org/3/movie/upcoming?${commonParameters}&page=1") {
                apiHeaders
            }.body()
        }
    }

    fun findPopular(): Deferred<ApiResponse> {
        return CoroutineScope(Dispatchers.IO).async {
            client.get("https://api.themoviedb.org/3/movie/popular?${commonParameters}&page=1") {
                apiHeaders
            }.body()
        }
    }

    fun findAllGenre() : Deferred<Genre> {
        return CoroutineScope(Dispatchers.IO).async {
            client.get("https://api.themoviedb.org/3/genre/movie/list?${commonParameters}") {
                apiHeaders
            }.body()
        }
    }

    fun findMovie(id: Int) : Deferred<MovieDetail> {
        return CoroutineScope(Dispatchers.IO).async {
            client.get("https://api.themoviedb.org/3/movie/${id}?${commonParameters}") {
                apiHeaders
            }.body()
        }
    }

    fun searchMovie(titre : String, annee : Int?,genres : Int?,crew : Int?) : Deferred<Movies> {
        if( genres == null && crew == null){
            return CoroutineScope(Dispatchers.IO).async {
                var params = "query=${titre}"
                if(annee != null){
                    params += "&year=${annee}"
                }
                client.get("https://api.themoviedb.org/3/search/movie?${commonParameters}&page=1&${params}") {
                    apiHeaders
                }.body()
            }
        }else{
            return CoroutineScope(Dispatchers.IO).async {
                var params = "query=${titre}"
                if(annee != null){
                    params += "&primary_release_year=${annee}"
                }
                if(genres != null){
                    params += "&with_genres=${genres}"
                }
                if(crew != null){
                    params += "&with_crew=${crew}"
                }
                client.get("https://api.themoviedb.org/3/discover/movie?${commonParameters}&page=1&sort_by=popularity.desc&${params}") {
                    apiHeaders
                }.body()
            }
        }
    }

    fun searchPerson(nom : String) : Deferred<Persons> {
        return CoroutineScope(Dispatchers.IO).async {
            client.get("https://api.themoviedb.org/3/search/person?${commonParameters}&query=${nom}") {
                apiHeaders
            }.body()
        }
    }

    companion object {
        // Singleton
        val instance by lazy { MovieDAO() }

        const val IMAGE_PATH = "https://image.tmdb.org/t/p/w1280"
        val client = HttpClient(OkHttp) {
            engine {
                config {
                    followRedirects(true)
                    retryOnConnectionFailure(true)
                }
            }
            install(HttpTimeout) {
                requestTimeoutMillis = 15000L
                connectTimeoutMillis = 15000L
                socketTimeoutMillis = 15000L
            }
            install(ContentNegotiation) {
                json( Json {
                    prettyPrint = true
                })
            }
            install(Logging) { /* debug mode */
                logger = object : Logger {
                    override fun log(message: String) {
                        Log.v("Logger Ktor =>", message)
                    }
                }
                level = LogLevel.ALL
            }
            install(ResponseObserver) { /* debug mode */
                onResponse { response ->
                    Log.d("HTTP status:", "${response.status.value}")
                }
            }
        }
    }
}