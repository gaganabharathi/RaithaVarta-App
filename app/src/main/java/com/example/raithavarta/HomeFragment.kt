package com.example.raithavarta

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.raithavarta.databinding.FragmentHomeBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private lateinit var db: AppDatabase
    private lateinit var adapter: TipAdapter

    // Correctly placed variable for the Image Picker
    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            Toast.makeText(requireContext(), "Image sent to Expert! ತಜ್ಞರಿಗೆ ಕಳುಹಿಸಲಾಗಿದೆ.", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getDatabase(requireContext())

        setupRecyclerView()
        loadData()

        // Category Listeners
        binding.btnPaddy.setOnClickListener { filterData("Paddy") }
        binding.btnTomato.setOnClickListener { filterData("Tomato") }
        binding.btnAreca.setOnClickListener { filterData("Areca nut") }
        binding.btnCoconut.setOnClickListener { filterData("Coconut") }

        binding.btnSuccessStories.setOnClickListener {
            // This searches for the text "Success Story" in your Database
            db.tipDao().searchTips("Success Story").observe(viewLifecycleOwner) { stories ->
                adapter.updateData(stories ?: emptyList())
                Toast.makeText(requireContext(), "Inspirational Stories / ಸ್ಫೂರ್ತಿದಾಯಕ ಕಥೆಗಳು", Toast.LENGTH_SHORT).show()
            }
        }
        // Expert Ask Button (Moved OUTSIDE of the search listener so it works immediately)
        // ✅ THE CORRECT WAY
// 1. Set the button listener once here (Outside)
        binding.btnExpertAsk.setOnClickListener {
            pickImage.launch("image/*")
        }

// 2. Then start the search listener separately
        binding.searchBar.addTextChangedListener { text ->
            val query = text.toString()
            if (query.isNotEmpty()) {
                db.tipDao().searchTips(query).observe(viewLifecycleOwner) { filteredList ->
                    adapter.updateData(filteredList)
                }
            } else {
                loadData()
            }
        }
    }

    private fun setupRecyclerView() {
        adapter = TipAdapter(mutableListOf()) { tip ->
            lifecycleScope.launch(Dispatchers.IO) {
                db.tipDao().updateTip(tip)
            }
        }
        // Perfect! ViewPager2 assignment
        binding.viewPagerTips.adapter = adapter
    }

    private fun loadData() {
        db.tipDao().getAllTips().observe(viewLifecycleOwner) { tips ->
            adapter.updateData(tips ?: emptyList())
        }
    }

    private fun filterData(categoryName: String) {
        db.tipDao().getTipsByCategory(categoryName).observe(viewLifecycleOwner) { filteredList ->
            adapter.updateData(filteredList ?: emptyList())
        }
    }
}