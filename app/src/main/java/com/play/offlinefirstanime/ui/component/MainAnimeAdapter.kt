package com.play.offlinefirstanime.ui.component

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageButton
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.play.offlinefirstanime.R
import com.play.offlinefirstanime.model.AnimeContents

class MainAnimeAdapter(
    var mainAnimes: List<AnimeContents>,
    val onItemClick: (AnimeContents) -> Unit,
    val onBookmarkClick: (AnimeContents) -> Unit,
): RecyclerView.Adapter<MainAnimeAdapter.MainAnimeViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MainAnimeViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_main_anime, parent, false)
        return MainAnimeViewHolder(view, onItemClick, onBookmarkClick)
    }

    override fun onBindViewHolder(
        holder: MainAnimeViewHolder,
        position: Int
    ) {
        val eachAnime = mainAnimes[position]
        holder.bind(eachAnime)
    }

    override fun getItemCount(): Int {
        return mainAnimes.size
    }

    override fun getItemId(position: Int): Long {
        return mainAnimes[position].animeId.hashCode().toLong()
    }

    class MainAnimeViewHolder(
        itemView: View,
        private val onItemClick: (AnimeContents) -> Unit,
        private val onBookmarkClick: (AnimeContents) -> Unit
        ): RecyclerView.ViewHolder(itemView) {

        val animeTitle: TextView = itemView.findViewById(R.id.tv_main_anime_name)
        val animeBookmarkStatus: AppCompatImageButton = itemView.findViewById(R.id.ib_bookmark)

        private var currentItem: AnimeContents? = null

        init {
            itemView.setOnClickListener {
                currentItem?.let { onItemClick(it) }
            }
            animeBookmarkStatus.setOnClickListener {
                currentItem?.let { onBookmarkClick(it) }
            }
        }

        fun bind(item: AnimeContents) {
            currentItem = item
            animeTitle.text = item.englishTitle.takeIf { !it.isNullOrBlank() } ?: item.oriTitle
            //update bookmark image here

            val bookmarkIcon = if (item.isBookmarked) {
                R.drawable.ic_bookmarked
            } else {
                R.drawable.ic_unbookmarked
            }
            animeBookmarkStatus.setImageResource(bookmarkIcon)
        }

    }

    fun updateData(newList: List<AnimeContents>) {
        val diffResult = DiffUtil.calculateDiff(AnimeDiffCallback(mainAnimes, newList))
        mainAnimes = newList
        diffResult.dispatchUpdatesTo(this)
    }

    private inner class AnimeDiffCallback(
        private val oldList: List<AnimeContents>,
        private val newList: List<AnimeContents>
    ): DiffUtil.Callback() {
        override fun getOldListSize(): Int = oldList.size

        override fun getNewListSize(): Int = newList.size

        override fun areItemsTheSame(
            oldItemPosition: Int,
            newItemPosition: Int
        ): Boolean {
            return oldList[oldItemPosition].animeId == newList[newItemPosition].animeId
        }

        override fun areContentsTheSame(
            oldItemPosition: Int,
            newItemPosition: Int
        ): Boolean {
            return oldList[oldItemPosition] == newList[newItemPosition]
        }
    }

}