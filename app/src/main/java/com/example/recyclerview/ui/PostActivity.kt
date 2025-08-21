package com.example.recyclerview.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview.R
import com.example.recyclerview.viewmodel.PostsViewModel

class PostActivity : AppCompatActivity() {
    lateinit var rvPosts: RecyclerView
    val postsViewModel: PostsViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_post)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onResume() {
        super.onResume()
        rvPosts = findViewById(R.id.rvPosts)
        rvPosts.layoutManager = LinearLayoutManager(this)
        postsViewModel.fetchPosts()
        postsViewModel.postsLiveData.observe(this, Observer{posts ->
            displayPosts(posts)
        })
        postsViewModel.errorLiveData.observe(this, Observer { err ->
            Toast.makeText(this, err, Toast.LENGTH_SHORT).show()
        })
//        fetchPosts()
//        val posts = listOf(
//            Post(
//                userid = 1,
//                id = 2,
//                title = "qui est esse",
//                body = "est rerum tempore vitae nsequi sint nihil reprehenderit dolor beatae ea dolores neque nfugiat blanditiis voluptate porro vel nihil molestiae ut reiciendis nqui aperiam non debitis possimus qui neque nisi nulla"
//            ),
//            Post(
//                userid = 1,
//                id = 3,
//                title = "ea molestias quasi exercitationem repellat qui ipsa sit aut",
//                body = "et iusto sed quo iure nvoluptatem occaecati omnis eligendi aut ad nvoluptatem doloribus vel accusantium quis pariatur nmolestiae porro eius odio et labore et velit aut"
//            ),
//            Post(
//                userid = 1,
//                id = 4,
//                title = "eum et est occaecati",
//                body = "ullam et saepe reiciendis voluptatem adipisci nsit amet autem assumenda provident rerum culpa nquis hic commodi nesciunt rem tenetur doloremque ipsam iure nquis sunt voluptatem rerum illo velit"
//            ),
//            Post(
//                userid = 1,
//                id = 5,
//                title = "nesciunt quas odio",
//                body = "repudiandae veniam quaerat sunt sed nalias aut fugiat sit autem sed est nvoluptatem omnis possimus esse voluptatibus quis nest aut tenetur dolor neque"
//            ),
//            Post(
//                userid = 1,
//                id = 6,
//                title = "dolorem eum magni eos aperiam quia",
//                body = "ut aspernatur corporis harum nihil quis provident sequi nmollitia nobis aliquid molestiae nperspiciatis et ea nemo ab reprehenderit accusantium quas nvoluptate dolores velit et doloremque molestiae"
//            ),
//            Post(
//                userid = 1,
//                id = 7,
//                title = "magnam facilis autem",
//                body = "dolore placeat quibusdam ea quo vitae nmagni quis enim qui quis quo nemo aut saepe nquidem repellat excepturi ut quia nsunt ut sequi eos ea sed quas"
//            ),
//            Post(
//                userid = 1,
//                id = 8,
//                title = "dolorem dolore est ipsam",
//                body = "dignissimos aperiam dolorem qui eum nfacilis quibusdam animi sint suscipit qui sint possimus cum nquaerat magni maiores excepturi nipsam ut commodi dolor voluptatum modi aut vitae"
//            )
//
//            )
        // val postsAdapter = PostRvAdapter(posts)
        // rvPosts.adapter = postsAdapter
    }

//    fun fetchPosts(){
//        val retrofit = ApiClient.buildApiClient(ApiInterface::class.java)
//        val request = retrofit.getPosts()
//        request.enqueue(object : Callback<List<Post>> {
//            override fun onResponse(call: Call<List<Post>>, response: Response<List<Post>>) {
//                if (response.isSuccessful){
//                    val posts = response.body()
//                    val postsAdapter = PostRvAdapter(baseContext, posts!!)
//                    rvPosts.adapter = postsAdapter
//                }else{
//                    Toast.makeText(baseContext, response.errorBody()?.string(), Toast.LENGTH_SHORT).show()
//                }
//            }
//
//            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
//                Toast.makeText(baseContext, t.message, Toast.LENGTH_SHORT).show()
//
//            }
//
//        })
//    }

    fun displayPosts (posts: List<Post>){
        val postsAdapter = PostRvAdapter(this, posts)  //converts from thread to IO thread
        rvPosts.adapter = postsAdapter
    }
}

//Ui called fetchpost -> fetchpost in the repository ->