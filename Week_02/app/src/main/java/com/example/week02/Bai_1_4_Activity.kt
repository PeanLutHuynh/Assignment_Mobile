package com.example.week02

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Bai_1_4_Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bai1_4)
        val edtTen = findViewById<EditText>(R.id.edtTen)
        val btnNhap = findViewById<Button>(R.id.btnNhap)
        val listView = findViewById<ListView>(R.id.listViewTen)
        val txtSelection = findViewById<TextView>(R.id.txtSelection)

        val arrTen = ArrayList<String>()
        arrTen.add("teo")
        arrTen.add("ty")

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, arrTen)
        listView.adapter = adapter

        btnNhap.setOnClickListener {
            val ten = edtTen.text.toString().trim()
            if (ten.isNotEmpty()) {
                arrTen.add(ten)
                adapter.notifyDataSetChanged()
                edtTen.text.clear()
            } else {
                Toast.makeText(this, "Vui lòng nhập tên!", Toast.LENGTH_SHORT).show()
            }
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val value = arrTen[position]
            txtSelection.text = "position : $position ; value = $value"
        }
    }
}