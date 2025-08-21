package com.example.recyclerview.api

import com.example.recyclerview.model.Comment
import com.example.recyclerview.model.Post
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterface {
    @GET("/posts")
    suspend fun getPosts(): Response<List<Post>>

    @GET("/posts/{postId}")
    suspend fun getPostById(@Path("postId") postId: Int): Response<Post>

    @GET("posts/{postId}/comments")
    fun getCommentsForPost(@Path("postId") postId: Int): Call<List<Comment>>


}