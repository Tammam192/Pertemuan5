package com.tammam.pertemuan5

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.tammam.pertemuan5.adapter.PostAdapter
import com.tammam.pertemuan5.adapter.StoryAdapter
import com.tammam.pertemuan5.databinding.ActivityMainBinding
import com.tammam.pertemuan5.databinding.DialogAddPostBinding
import com.tammam.pertemuan5.model.Post
import com.tammam.pertemuan5.model.Story

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val posts = mutableListOf<Post>()

    private var selectedImageUri: Uri? = null
    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        selectedImageUri = uri
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStoryRecycler()
        setupPostRecycler()

        binding.addPostButton.setOnClickListener {
            showAddPostDialog()
        }
    }

    private fun showAddPostDialog() {
        val dialogBinding = DialogAddPostBinding.inflate(layoutInflater)
        val dialog = AlertDialog.Builder(this)
            .setView(dialogBinding.root)
            .create()

        dialogBinding.buttonAddImage.setOnClickListener {
            pickImage.launch("image/*")
        }

        dialogBinding.buttonSavePost.setOnClickListener {
            val username = dialogBinding.inputUsername.text.toString()
            val caption = dialogBinding.inputCaption.text.toString()

            if (username.isEmpty() || caption.isEmpty()) {
                Toast.makeText(this, "Isi semua data terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🔹 Gunakan gambar galeri jika dipilih, atau default drawable
            val imageUri = selectedImageUri?.toString()
                ?: "android.resource://${packageName}/${R.drawable.sample1}"

            val newPost = Post(
                username = username,
                profileImage = R.drawable.ic_person,
                postImage = imageUri,
                caption = caption
            )

            postAdapter.addPost(newPost)
            Toast.makeText(this, "Postingan berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun setupStoryRecycler() {
        val stories = listOf(
            Story("intan_dwi", R.drawable.ic_person),
            Story("minda_04", R.drawable.ic_person),
            Story("rubi_community", R.drawable.ic_person),
            Story("rizka", R.drawable.ic_person),
            Story("amelia_", R.drawable.ic_person),
            Story("budi_art", R.drawable.ic_person),
            Story("chandra_dev", R.drawable.ic_person),
            Story("dina_07", R.drawable.ic_person),
            Story("eko_droid", R.drawable.ic_person),
            Story("farah_foodies", R.drawable.ic_person),
            Story("galih_h", R.drawable.ic_person),
            Story("hana_music", R.drawable.ic_person)
        )

        storyAdapter = StoryAdapter(stories)
        binding.storyRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = storyAdapter
        }
    }

    private fun setupPostRecycler() {
        posts.addAll(
            listOf(
                Post("intan_dwi", R.drawable.ic_person, "android.resource://${packageName}/${R.drawable.sample1}", "Pemandangan Sejuk 🏖️"),
                Post("minda_04", R.drawable.ic_person, "android.resource://${packageName}/${R.drawable.sample2}", "Hari yang menyenangkan ☀️")
            )
        )

        postAdapter = PostAdapter(posts)
        binding.postRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = postAdapter
        }
    }
}
