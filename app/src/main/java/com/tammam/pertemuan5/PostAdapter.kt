package com.tammam.pertemuan5.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.tammam.pertemuan5.databinding.ItemPostBinding
import com.tammam.pertemuan5.model.Post

class PostAdapter(private val posts: MutableList<Post>) :
    RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(val binding: ItemPostBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.binding.apply {
            usernameText.text = post.username
            captionText.text = post.caption
            profileImage.setImageResource(post.profileImage)

            // 🔹 Cek apakah gambar dari galeri (Uri) atau drawable bawaan
            if (post.postImage.startsWith("content") || post.postImage.startsWith("android.resource")) {
                postImage.setImageURI(Uri.parse(post.postImage))
            } else {
                // fallback kalau tersimpan angka R.drawable.toString()
                try {
                    postImage.setImageResource(post.postImage.toInt())
                } catch (e: Exception) {
                    postImage.setImageURI(Uri.parse(post.postImage))
                }
            }
        }
    }

    override fun getItemCount(): Int = posts.size

    // 🔹 Fungsi menambah postingan baru
    fun addPost(post: Post) {
        posts.add(0, post)
        notifyItemInserted(0)
    }
}
