package com.example.raithavarta
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    // Track current language state
    private var isKannada = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // 1. Get ALL data from Intent (Both English and Kannada)
        val titleEn = intent.getStringExtra("TIP_TITLE") ?: ""
        val descEn = intent.getStringExtra("TIP_DESC") ?: ""
        val detailEn = intent.getStringExtra("TIP_DETAILS") ?: ""

        val titleKn = intent.getStringExtra("TIP_TITLE_KN") ?: "ಕನ್ನಡ ಶೀರ್ಷಿಕೆ ಲಭ್ಯವಿಲ್ಲ"
        val descKn = intent.getStringExtra("TIP_DESC_KN") ?: ""
        val detailKn = intent.getStringExtra("TIP_DETAILS_KN") ?: ""
        val imgRes = intent.getIntExtra("TIP_IMAGE", 0)

        // 2. Views
        val image = findViewById<ImageView>(R.id.detailImage)
        val title = findViewById<TextView>(R.id.detailTitle)
        val shortDesc = findViewById<TextView>(R.id.detailShort)
        val longDesc = findViewById<TextView>(R.id.detailDesc)
        val btnShare = findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.btnShare)

        // 3. Add the Toggle Button (We'll add this to XML in next step)
        val btnLang = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnLanguage)

        // Set initial English data
        image.setImageResource(imgRes)
        title.text = titleEn
        shortDesc.text = descEn
        longDesc.text = detailEn

        // 4. Toggle Logic
        btnLang.setOnClickListener {
            isKannada = !isKannada
            if (isKannada) {
                title.text = titleKn
                shortDesc.text = descKn
                longDesc.text = detailKn
                btnLang.text = "English" // Button shows option to switch back
            } else {
                title.text = titleEn
                shortDesc.text = descEn
                longDesc.text = detailEn
                btnLang.text = "ಕನ್ನಡ"
            }
        }

        // Share button remains the same
        btnShare.setOnClickListener {
            val shareText = "Farming Tip: ${title.text}\n\n${longDesc.text}"
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(shareIntent, "Share via"))
        }
    }
}