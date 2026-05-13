package com.example.raithavarta

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.widget.ViewPager2
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FavoritesFragment : Fragment() {
    private lateinit var db: AppDatabase
    private lateinit var adapter: TipAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // You are using fragment_home as the layout, so ensure it contains viewPagerTips
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getDatabase(requireContext())

        // 1. Find the ViewPager2
        val viewPager = view.findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.viewPagerTips)

        adapter = TipAdapter(mutableListOf()) { tip ->
            lifecycleScope.launch(Dispatchers.IO) {
                db.tipDao().updateTip(tip)
            }
        }

        // 2. FIXED: Assign the adapter to viewPager, NOT recyclerView
        viewPager.adapter = adapter

        loadData()

        // Hide UI elements not needed for Favorites
        view.findViewById<View>(R.id.searchBar)?.visibility = View.GONE
        view.findViewById<View>(R.id.categoryScroll)?.visibility = View.GONE
    }

    private fun loadData() {
        db.tipDao().getFavoriteTips().observe(viewLifecycleOwner) { favoriteTips ->
            adapter.updateData(favoriteTips)
        }
    }
}