package com.example.recyclerviewesspresso

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.test.espresso.idling.CountingIdlingResource
import com.example.socket.Test
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity2 : AppCompatActivity() {
    lateinit var editText: EditText
    lateinit var button: Button
    lateinit var textView: TextView

    lateinit var idlingResource: CountingIdlingResource
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        //Only after implementing in dependencies add this line
        val test = Test()
        idlingResource = CountingIdlingResource("DATA_LOADING")

        editText = findViewById(R.id.edit_text_id)
        button = findViewById(R.id.button)
        textView = findViewById(R.id.textView2)
        button.setOnClickListener {
            idlingResource.increment()
           lifecycleScope.launch(Dispatchers.IO) {
                delay(5000)
               idlingResource.decrement()
                Log.d("THREAD", "onCreate: ${Thread.currentThread()}")
               withContext(Dispatchers.Main){
                   textView.text = editText.text
               }
           }
        }
    }
}