package id.ac.polbeng.srinabiha.githubprofile.services

import id.ac.polbeng.srinabiha.githubprofile.models.GithubUser
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface GithubUserService {      // ✔ class → interface (WAJIB untuk Retrofit)

    @GET("users/{login}")
    fun loginUser(
        @Path("login") userLogin: String
    ): Call<GithubUser>
}
