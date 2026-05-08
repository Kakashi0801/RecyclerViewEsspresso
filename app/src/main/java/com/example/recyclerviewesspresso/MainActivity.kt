package com.example.recyclerviewesspresso

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity(), onClicked {
    lateinit var mRecycler: RecyclerView
    lateinit var textView: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        textView = findViewById(R.id.textView)
        mRecycler = findViewById(R.id.recyclerView)
        mRecycler.layoutManager = LinearLayoutManager(this)
        val data = ArrayList<String>()

        for (i in 1..100) {
            data.add("Item $i")
        }
        val adapter = CustomAdapter(data,this)
        mRecycler.adapter = adapter

    }

    override fun onItemClick(position: Int, value: String) {
        textView.text = value
    }
}