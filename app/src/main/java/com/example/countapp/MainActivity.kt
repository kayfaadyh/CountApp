package com.example.countapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.countapp.databinding.ActivityMainBinding

private lateinit var binding: ActivityMainBinding
private var count = 0

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // stup binding
        binding = ActivityMainBinding.inflate(layoutInflater)

        //setup UI dari activity dengan binding
        setContentView(binding.root)

        //gunakan bionding untuk akses ui components
        with(binding) {
            tvCount.text = count.toString()

            //
            btnCount.setOnClickListener {
                count++
                tvCount.text = count.toString()
            }
            btnToast.setOnClickListener {
                Toast.
                makeText(
                    this@MainActivity,
                    "Counter $count",
                    Toast.LENGTH_SHORT)
                    .show()
            }
        }

    }
}