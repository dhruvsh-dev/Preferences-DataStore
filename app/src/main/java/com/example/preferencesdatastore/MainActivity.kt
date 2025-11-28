package com.example.preferencesdatastore

import android.os.Bundle
import android.text.TextUtils
import androidx.appcompat.app.AppCompatActivity
import com.example.preferencesdatastore.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val pref = ApplicationPref(this)
        val scope = CoroutineScope(Dispatchers.Main)

        binding.saveBtn.setOnClickListener {
            val name = binding.inputText.text.toString()

            if (!TextUtils.isEmpty(name)) {
                scope.launch {
                    // save
                    pref.saveStringPref("name", name)

                    // load & show
                    val savedName = pref.getStringPref("name") ?: ""
                    binding.outputText.text = savedName

                    // clear input
                    binding.inputText.text.clear()
                }
            }
        }
    }
}
