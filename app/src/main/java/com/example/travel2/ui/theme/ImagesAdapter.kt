package com.example.travel2.ui.theme

import android.R
import android.media.Image
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import android.renderscript.ScriptGroup.Binding
import android.view.LayoutInflater
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.travel2.databinding.ViewItemBinding

class ImagesAdapter(val items: List<Image>) : RecyclerView.Adapter<ImagesAdapter.ViewHolder>() {
    class ViewHolder(val binding: ViewItemBinding): RecyclerView.ViewHolder(binding.root){
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ImagesAdapter.ViewHolder {
        LayoutInflater.from(R.layout.view_item.xml,parent,false)


    }

    override fun onBindViewHolder(holder: ImagesAdapter.ViewHolder, position: Int) {

    }

    override fun getItemCount(): Int {

    }


}