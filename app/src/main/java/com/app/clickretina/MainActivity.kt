package com.app.clickretina

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var contentLayout: ScrollView
    private lateinit var errorLayout: LinearLayout
    private lateinit var btnRetry: Button

    private lateinit var imgAvatar: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvUsername: TextView
    private lateinit var tvLocation: TextView
    private lateinit var tvFollowers: TextView
    private lateinit var tvFollowing: TextView

    // 🔥 ICONS (ImageView, NOT TextView)
    private lateinit var imgWebsite: ImageView
    private lateinit var imgInstagram: ImageView
    private lateinit var imgFacebook: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setListeners()
        loadProfile()
    }

    private fun initViews() {
        progressBar = findViewById(R.id.progressBar)
        contentLayout = findViewById(R.id.contentLayout)
        errorLayout = findViewById(R.id.errorLayout)
        btnRetry = findViewById(R.id.btnRetry)

        imgAvatar = findViewById(R.id.imgAvatar)
        tvName = findViewById(R.id.tvName)
        tvUsername = findViewById(R.id.tvUsername)
        tvLocation = findViewById(R.id.tvLocation)
        tvFollowers = findViewById(R.id.tvFollowers)
        tvFollowing = findViewById(R.id.tvFollowing)


        imgWebsite = findViewById(R.id.tvweb)
        imgInstagram = findViewById(R.id.tvinstagram)
        imgFacebook = findViewById(R.id.tvtwitter)
    }

    private fun setListeners() {
        btnRetry.setOnClickListener { loadProfile() }
    }

    private fun loadProfile() {
        showLoading()

        ApiClient.api.getProfile().enqueue(object : Callback<UserResponse> {

            override fun onResponse(
                call: Call<UserResponse>,
                response: Response<UserResponse>
            ) {
                val user = response.body()?.user

                if (!response.isSuccessful || user == null) {
                    showError()
                    return
                }

                bindData(user)
                showContent()
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                showError()
            }
        })
    }

    private fun bindData(user: com.app.clickretina.User) {

        tvName.text = user.name ?: ""
        tvUsername.text = user.username ?: ""
        tvLocation.text =
            "${user.location?.city ?: ""}, ${user.location?.country ?: ""}"

        tvFollowers.text = "Followers: ${user.statistics?.followers ?: 0}"
        tvFollowing.text = "Following: ${user.statistics?.following ?: 0}"

        Glide.with(this)
            .load(user.avatar)
            .into(imgAvatar)

        // 🔗 Click actions for icons
        imgWebsite.setOnClickListener {
            startLink(user.social?.website)
        }

        imgInstagram.setOnClickListener {
            val url = user.social?.profiles
                ?.find { it.platform == "Instagram" }
                ?.url
            startLink(url)
        }

        imgFacebook.setOnClickListener {
            val url = user.social?.profiles
                ?.find { it.platform == "Facebook" }
                ?.url
            startLink(url)
        }
    }

    private fun showLoading() {
        progressBar.visibility = View.VISIBLE
        contentLayout.visibility = View.GONE
        errorLayout.visibility = View.GONE
    }

    private fun showContent() {
        progressBar.visibility = View.GONE
        contentLayout.visibility = View.VISIBLE
        errorLayout.visibility = View.GONE
    }

    private fun showError() {
        progressBar.visibility = View.GONE
        contentLayout.visibility = View.GONE
        errorLayout.visibility = View.VISIBLE
    }

    private fun startLink(url: String?) {
        if (!url.isNullOrEmpty() && url.startsWith("http")) {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }
}