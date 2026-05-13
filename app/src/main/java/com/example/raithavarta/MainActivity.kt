package com.example.raithavarta

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val db = AppDatabase.getDatabase(this)

        lifecycleScope.launch(Dispatchers.IO) {
            val tipDao = db.tipDao()

            if (tipDao.getAllTipsOnce().isEmpty()) {

                val initialTips = listOf(
                    // PADDY - CARD 1
                    FarmingTip(
                        title = "Paddy: Stem Borer Control",
                        description = "Yellowing of central leaf shoot.",
                        details = "This pest causes 'dead hearts'. \n\n1. Use Pheromone traps.\n2. Apply Trichogramma cards.",
                        titleKn = "ಭತ್ತ: ಕಾಂಡ ಕೊರೆಯುವ ಹುಳು ನಿಯಂತ್ರಣ",
                        descriptionKn = "ಮದ್ಯದ ಎಲೆ ಹಳದಿ ಬಣ್ಣಕ್ಕೆ ತಿರುಗುವುದು.",
                        detailsKn = "ಈ ಕೀಟವು 'ಡೆಡ್ ಹಾರ್ಟ್ಸ್' ಗೆ ಕಾರಣವಾಗುತ್ತದೆ. \n\n1. ಫೆರೊಮೋನ್ ಬಲೆಗಳನ್ನು ಬಳಸಿ.\n2. ಪ್ರತಿ 15 ದಿನಗಳಿಗೊಮ್ಮೆ ಟ್ರೈಕೊಗ್ರಾಮಾ ಕಾರ್ಡ್‌ಗಳನ್ನು ಅನ್ವಯಿಸಿ.",
                        category = "Paddy",
                        imageRes = R.drawable.rice
                    ),
                    // PADDY - CARD 2
                    FarmingTip(
                        title = "Paddy: Nutrient Care",
                        description = "Balanced NPK application.",
                        details = "Apply urea in three split doses: at transplanting, tillering, and panicle initiation for better yield.",
                        titleKn = "ಭತ್ತ: ಪೋಷಕಾಂಶಗಳ ನಿರ್ವಹಣೆ",
                        descriptionKn = "ಸಮತೋಲಿತ NPK ಬಳಕೆ.",
                        detailsKn = "ಉತ್ತಮ ಇಳುವರಿಗಾಗಿ ಯೂರಿಯಾವನ್ನು ಮೂರು ಹಂತಗಳಲ್ಲಿ ಅನ್ವಯಿಸಿ: ನಾಟಿ ಮಾಡುವಾಗ, ಕವಲೊಡೆಯುವಾಗ ಮತ್ತು ತೆನೆ ಬರುವಾಗ.",
                        category = "Paddy",
                        imageRes = R.drawable.rice
                    ),
                    FarmingTip(
                        title = "Paddy: Blast Disease",
                        description = "Diamond shaped spots on leaves.",
                        details = "1. Avoid excess Nitrogen.\n2. Use resistant varieties.\n3. Maintain proper water depth to reduce stress.",
                        titleKn = "ಭತ್ತ: ಬೆಂಕಿ ರೋಗ",
                        descriptionKn = "ಎಲೆಗಳ ಮೇಲೆ ವಜ್ರಾಕಾರದ ಕಲೆಗಳು.",
                        detailsKn = "1. ಸಾರಜನಕದ ಅತಿಯಾದ ಬಳಕೆಯನ್ನು ತಪ್ಪಿಸಿ.\n2. ರೋಗ ನಿರೋಧಕ ತಳಿಗಳನ್ನು ಬಳಸಿ.\n3. ನೀರಿನ ಮಟ್ಟವನ್ನು ಸರಿಯಾಗಿ ನಿರ್ವಹಿಸಿ.",
                        category = "Paddy",
                        imageRes = R.drawable.rice
                    ),
                    FarmingTip(
                        title = "Paddy: Weed Management",
                        description = "Early control for higher yield.",
                        details = "Perform hand weeding at 20 and 40 days after transplanting. Keep the field clear for first 45 days.",
                        titleKn = "ಭತ್ತ: ಕಳೆ ನಿರ್ವಹಣೆ",
                        descriptionKn = "ಹೆಚ್ಚಿನ ಇಳುವರಿಗಾಗಿ ಆರಂಭಿಕ ನಿಯಂತ್ರಣ.",
                        detailsKn = "ನಾಟಿ ಮಾಡಿದ 20 ಮತ್ತು 40 ದಿನಗಳ ನಂತರ ಕೈಯಿಂದ ಕಳೆ ಕೀಳಬೇಕು. ಮೊದಲ 45 ದಿನಗಳವರೆಗೆ ಹೊಲವನ್ನು ಸ್ವಚ್ಛವಾಗಿಡಿ.",
                        category = "Paddy",
                        imageRes = R.drawable.rice
                    ),

                    // TOMATO - CARD 1
                    FarmingTip(
                        title = "Tomato: Blossom End Rot",
                        description = "Black spots on bottom of fruit.",
                        details = "Caused by calcium deficiency. \n\n1. Maintain consistent watering.\n2. Add lime or eggshell powder to soil.",
                        titleKn = "ಟೊಮೆಟೊ: ಹೂವಿನ ಕೊಳೆ ರೋಗ",
                        descriptionKn = "ಹಣ್ಣಿನ ಕೆಳಭಾಗದಲ್ಲಿ ಕಪ್ಪು ಕಲೆಗಳು.",
                        detailsKn = "ಇದು ಸಾಮಾನ್ಯವಾಗಿ ಕ್ಯಾಲ್ಸಿಯಂ ಕೊರತೆಯಿಂದ ಉಂಟಾಗುತ್ತದೆ. \n\n1. ಸ್ಥಿರವಾದ ನೀರಾವರಿಯನ್ನು ಕಾಪಾಡಿಕೊಳ್ಳಿ.\n2. ಸುಣ್ಣ ಅಥವಾ ಮೊಟ್ಟೆಯ ಚಿಪ್ಪಿನ ಪುಡಿಯನ್ನು ಮಣ್ಣಿಗೆ ಸೇರಿಸಿ.",
                        category = "Tomato",
                        imageRes = R.drawable.tomato
                    ),
                    // TOMATO - CARD 2
                    FarmingTip(
                        title = "Tomato: Staking Support",
                        description = "Keep fruits off the ground.",
                        details = "Use bamboo sticks to support plants. This prevents soil-borne diseases and improves fruit quality.",
                        titleKn = "ಟೊಮೆಟೊ: ಆಧಾರ ನೀಡುವುದು",
                        descriptionKn = "ಹಣ್ಣುಗಳು ನೆಲಕ್ಕೆ ತಾಗದಂತೆ ನೋಡಿ.",
                        detailsKn = "ಗಿಡಗಳಿಗೆ ಆಧಾರ ನೀಡಲು ಬಿದಿರಿನ ಕೋಲುಗಳನ್ನು ಬಳಸಿ. ಇದು ಮಣ್ಣಿನಿಂದ ಹರಡುವ ರೋಗಗಳನ್ನು ತಡೆಯುತ್ತದೆ ಮತ್ತು ಹಣ್ಣಿನ ಗುಣಮಟ್ಟವನ್ನು ಸುಧಾರಿಸುತ್ತದೆ.",
                        category = "Tomato",
                        imageRes = R.drawable.tomato
                    ),
                    FarmingTip(
                        title = "Tomato: Fruit Borer",
                        description = "Holes in the fruit.",
                        details = "1. Grow marigold as a trap crop.\n2. Collect and destroy bored fruits.\n3. Spray Neem seed kernel extract (5%).",
                        titleKn = "ಟೊಮೆಟೊ: ಹಣ್ಣು ಕೊರೆಯುವ ಹುಳು",
                        descriptionKn = "ಹಣ್ಣುಗಳಲ್ಲಿ ರಂಧ್ರಗಳು.",
                        detailsKn = "1. ಚೆಂಡು ಹೂವನ್ನು ಬೆಳೆಯಿರಿ.\n2. ಹಾನಿಗೊಳಗಾದ ಹಣ್ಣುಗಳನ್ನು ನಾಶಮಾಡಿ.\n3. ಶೇ 5 ರಷ್ಟು ಬೇವಿನ ಬೀಜದ ಕಷಾಯವನ್ನು ಸಿಂಪಡಿಸಿ.",
                        category = "Tomato",
                        imageRes = R.drawable.tomato
                    ),
                    FarmingTip(
                        title = "Tomato: Mulching Benefits",
                        description = "Conserve moisture and suppress weeds.",
                        details = "Use plastic or organic mulch. It maintains soil temperature and prevents fruit rot by keeping them off soil.",
                        titleKn = "ಟೊಮೆಟೊ: ಮಲ್ಚಿಂಗ್ ಪ್ರಯೋಜನಗಳು",
                        descriptionKn = "ತೇವಾಂಶ ಸಂರಕ್ಷಣೆ ಮತ್ತು ಕಳೆ ನಿಯಂತ್ರಣ.",
                        detailsKn = "ಪ್ಲಾಸ್ಟಿಕ್ ಅಥವಾ ಸಾವಯವ ಮಲ್ಚ್ ಬಳಸಿ. ಇದು ಮಣ್ಣಿನ ತಾಪಮಾನವನ್ನು ಕಾಪಾಡುತ್ತದೆ ಮತ್ತು ಹಣ್ಣು ಕೊಳೆಯುವುದನ್ನು ತಡೆಯುತ್ತದೆ.",
                        category = "Tomato",
                        imageRes = R.drawable.tomato
                    ),

                    // ARECA NUT - CARD 1
                    FarmingTip(
                        title = "Areca nut: Yellow Leaf Disease",
                        description = "Leaves turning yellow.",
                        details = "1. Apply balanced NPK fertilizers in October.\n2. Improve drainage to avoid waterlogging.",
                        titleKn = "ಅಡಿಕೆ: ಹಳದಿ ಎಲೆ ರೋಗ",
                        descriptionKn = "ಎಲೆಗಳು ಹಳದಿ ಬಣ್ಣಕ್ಕೆ ತಿರುಗುವುದು.",
                        detailsKn = "1. ಅಕ್ಟೋಬರ್‌ನಲ್ಲಿ ಸಮತೋಲಿತ NPK ಗೊಬ್ಬರಗಳನ್ನು ಹಾಕಿ.\n2. ನೀರು ನಿಲ್ಲದಂತೆ ಚರಂಡಿ ವ್ಯವಸ್ಥೆಯನ್ನು ಸುಧಾರಿಸಿ.",
                        category = "Areca nut",
                        imageRes = R.drawable.areca
                    ),
                    // ARECA NUT - CARD 2
                    FarmingTip(
                        title = "Areca nut: Root Grub Control",
                        description = "Wilting of the palm.",
                        details = "Apply Neem cake to the soil (2kg per palm) during the monsoon to control root-eating grubs.",
                        titleKn = "ಅಡಿಕೆ: ಬೇರು ಹುಳು ನಿಯಂತ್ರಣ",
                        descriptionKn = "ಮರಗಳು ಒಣಗುವುದು.",
                        detailsKn = "ಬೇರು ತಿನ್ನುವ ಹುಳುಗಳನ್ನು ನಿಯಂತ್ರಿಸಲು ಮಳೆಗಾಲದಲ್ಲಿ ಮಣ್ಣಿಗೆ ಬೇವಿನ ಹಿಂಡಿಯನ್ನು (ಪ್ರತಿ ಮರಕ್ಕೆ 2 ಕೆಜಿ) ಹಾಕಿ.",
                        category = "Areca nut",
                        imageRes = R.drawable.areca
                    ),
                    FarmingTip(
                        title = "Areca: Fruit Rot (Koleroga)",
                        description = "Rotting and shedding of nuts.",
                        details = "1. Spray 1% Bordeaux mixture before monsoon.\n2. Remove and burn infected bunches.\n3. Ensure clean cultivation.",
                        titleKn = "ಅಡಿಕೆ: ಕೊಳೆ ರೋಗ",
                        descriptionKn = "ಅಡಿಕೆ ಕೊಳೆತು ಉದುರುವುದು.",
                        detailsKn = "1. ಮುಂಗಾರು ಮೊದಲು 1% ಬೋರ್ಡೋ ಮಿಶ್ರಣ ಸಿಂಪಡಿಸಿ.\n2. ಸೋಂಕಿತ ಗೊಂಚಲುಗಳನ್ನು ತೆಗೆದು ಸುಟ್ಟುಹಾಕಿ.\n3. ತೋಟವನ್ನು ಸ್ವಚ್ಛವಾಗಿಡಿ.",
                        category = "Areca nut",
                        imageRes = R.drawable.areca
                    ),
                    FarmingTip(
                        title = "Areca: Sunscorch Protection",
                        description = "Stem cracking due to heat.",
                        details = "Cover the southwest side of the stem with areca leaves or lime wash the stems to reflect heat.",
                        titleKn = "ಅಡಿಕೆ: ಬಿಸಿಲಿನ ಬೇಗೆಯಿಂದ ರಕ್ಷಣೆ",
                        descriptionKn = "ಶಾಖದಿಂದ ಕಾಂಡ ಬಿರುಕು ಬಿಡುವುದು.",
                        detailsKn = "ಕಾಂಡದ ನೈಋತ್ಯ ಭಾಗವನ್ನು ಅಡಿಕೆ ಎಲೆಗಳಿಂದ ಮುಚ್ಚಿ ಅಥವಾ ಶಾಖವನ್ನು ಪ್ರತಿಫಲಿಸಲು ಕಾಂಡಗಳಿಗೆ ಸುಣ್ಣ ಹಚ್ಚಿ.",
                        category = "Areca nut",
                        imageRes = R.drawable.areca
                    ),

                    // COCONUT - CARD 1
                    FarmingTip(
                        title = "Coconut: Rugose Whitefly",
                        description = "White powdery wax under leaves.",
                        details = "1. Install yellow sticky traps.\n2. Spray water forcefully on leaf underside.\n3. Avoid chemical pesticides.",
                        titleKn = "ತೆಂಗು: ಬಿಳಿ ನೊಣದ ಬಾಧೆ",
                        descriptionKn = "ಎಲೆಗಳ ಕೆಳಭಾಗದಲ್ಲಿ ಬಿಳಿ ಮೇಣದ ಪುಡಿ.",
                        detailsKn = "1. ಹಳದಿ ಅಂಟಿನ ಬಲೆಗಳನ್ನು ಅಳವಡಿಸಿ.\n2. ಎಲೆಗಳ ಕೆಳಭಾಗಕ್ಕೆ ಬಲವಾಗಿ ನೀರನ್ನು ಸಿಂಪಡಿಸಿ.\n3. ರಾಸಾಯನಿಕ ಕೀಟನಾಶಕಗಳನ್ನು ಬಳಸಬೇಡಿ.",
                        category = "Coconut",
                        imageRes = R.drawable.drip
                    ),
                    // COCONUT - CARD 2
                    FarmingTip(
                        title = "Coconut: Rhinoceros Beetle",
                        description = "V-shaped cuts on leaves.",
                        details = "Extract beetles using an iron hook. Fill the top leaf axils with a mixture of sand and Neem seed powder.",
                        titleKn = "ತೆಂಗು: ಕೆಂಪು ಮೂತಿ ಹುಳು",
                        descriptionKn = "ಎಲೆಗಳ ಮೇಲೆ ವಿ-ಆಕಾರದ ಕಟ್ಗಳು.",
                        detailsKn = "ಕಬ್ಬಿಣದ ಕೊಂಡಿಯನ್ನು ಬಳಸಿ ಜೀರುಂಡೆಗಳನ್ನು ಹೊರತೆಗೆಯಿರಿ. ಮೇಲಿನ ಎಲೆಗಳ ಸಂದಿಗಳಿಗೆ ಮರಳು ಮತ್ತು ಬೇವಿನ ಬೀಜದ ಪುಡಿಯ ಮಿಶ್ರಣವನ್ನು ತುಂಬಿಸಿ.",
                        category = "Coconut",
                        imageRes = R.drawable.coconut

                    ),

                    FarmingTip(
                        title = "Coconut: Red Palm Weevil",
                        description = "Holes on the trunk with fluid.",
                        details = "1. Avoid physical injury to the trunk.\n2. Use Pheromone traps.\n3. Clean the crown regularly.",
                        titleKn = "ತೆಂಗು: ಕೆಂಪು ಮೂತಿ ಹುಳು",
                        descriptionKn = "ಕಾಂಡದ ಮೇಲೆ ರಂಧ್ರಗಳು ಮತ್ತು ದ್ರವ.",
                        detailsKn = "1. ಕಾಂಡಕ್ಕೆ ಗಾಯವಾಗದಂತೆ ನೋಡಿಕೊಳ್ಳಿ.\n2. ಫೆರೊಮೋನ್ ಬಲೆಗಳನ್ನು ಬಳಸಿ.\n3. ಮರದ ಸುಳಿಯನ್ನು ನಿಯಮಿತವಾಗಿ ಸ್ವಚ್ಛಗೊಳಿಸಿ.",
                        category = "Coconut",
                        imageRes = R.drawable.coconut
                    ),
                    FarmingTip(
                        title = "Coconut: Intercropping",
                        description = "Increase income per acre.",
                        details = "Grow cocoa, pepper, or banana in coconut gardens. This utilizes space and water more efficiently.",
                        titleKn = "ತೆಂಗು: ಮಿಶ್ರ ಬೆಳೆ",
                        descriptionKn = "ಹೆಚ್ಚುವರಿ ಆದಾಯ ಗಳಿಸಿ.",
                        detailsKn = "ತೆಂಗಿನ ತೋಟದಲ್ಲಿ ಕೋಕೋ, ಮೆಣಸು ಅಥವಾ ಬಾಳೆ ಬೆಳೆಯಿರಿ. ಇದು ಸ್ಥಳ ಮತ್ತು ನೀರಿನ ಸಮರ್ಥ ಬಳಕೆಗೆ ಸಹಾಯ ಮಾಡುತ್ತದೆ.",
                        category = "Coconut",
                        imageRes = R.drawable.coconut
                    ),
                    FarmingTip(
                        title = "Success Story: Manjunath's Yield",
                        description = "Tomato yield increased by 30%.",
                        details = "By using the staking method suggested in this app, Manjunath from Mandya saved his crops from soil rot.",
                        titleKn = "ಯಶಸ್ಸಿನ ಕಥೆ: ಮಂಜುನಾಥ್ ಅವರ ಇಳುವರಿ",
                        descriptionKn = "ಟೊಮೆಟೊ ಇಳುವರಿ 30% ಹೆಚ್ಚಾಗಿದೆ.",
                        detailsKn = "ಈ ಅಪ್ಲಿಕೇಶನ್‌ನಲ್ಲಿ ಸೂಚಿಸಲಾದ ವಿಧಾನವನ್ನು ಬಳಸುವ ಮೂಲಕ, ಮಂಡ್ಯದ ಮಂಜುನಾಥ್ ತಮ್ಮ ಬೆಳೆಗಳನ್ನು ಕೊಳೆಯದಂತೆ ಉಳಿಸಿದ್ದಾರೆ.",
                        category = "Tomato",
                        imageRes = R.drawable.tomato // You can use the tomato image for now
                    )
                )
                tipDao.insertAll(initialTips)
            }
        }

        // Navigation setup
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_favorites -> {
                    loadFragment(FavoritesFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}