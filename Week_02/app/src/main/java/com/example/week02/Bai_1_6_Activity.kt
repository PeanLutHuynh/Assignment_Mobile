package com.example.week02

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

open class NhanVien(
    val maNV: String,
    val tenNV: String
) {
    open fun tinhLuong(): Double = 0.0
    override fun toString(): String {
        return "$maNV - $tenNV"
    }
}

class NhanVienChinhThuc(maNV: String, tenNV: String) : NhanVien(maNV, tenNV) {
    override fun tinhLuong(): Double = 500.0
    override fun toString(): String {
        return "${super.toString()} -->FullTime=${tinhLuong()}"
    }
}

class NhanVienThoiVu(maNV: String, tenNV: String) : NhanVien(maNV, tenNV) {
    override fun tinhLuong(): Double = 150.0
    override fun toString(): String {
        return "${super.toString()} -->PartTime=${tinhLuong()}"
    }
}

class Bai_1_6_Activity : AppCompatActivity() {

    private lateinit var edtMa: EditText
    private lateinit var edtTen: EditText
    private lateinit var rdoChinhThuc: RadioButton
    private lateinit var rdoThoiVu: RadioButton
    private lateinit var btnNhap: Button
    private lateinit var lvNhanVien: ListView
    private val dsNhanVien = ArrayList<NhanVien>()
    private lateinit var adapter: ArrayAdapter<NhanVien>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bai1_6)

        edtMa = findViewById(R.id.edtMa)
        edtTen = findViewById(R.id.edtTen)
        rdoChinhThuc = findViewById(R.id.rdoChinhThuc)
        rdoThoiVu = findViewById(R.id.rdoThoiVu)
        btnNhap = findViewById(R.id.btnNhap)
        lvNhanVien = findViewById(R.id.lvNhanVien)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, dsNhanVien)
        lvNhanVien.adapter = adapter

        btnNhap.setOnClickListener {
            val ma = edtMa.text.toString().trim()
            val ten = edtTen.text.toString().trim()

            if (ma.isEmpty() || ten.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val nv = if (rdoChinhThuc.isChecked)
                NhanVienChinhThuc(ma, ten)
            else
                NhanVienThoiVu(ma, ten)

            dsNhanVien.add(nv)
            adapter.notifyDataSetChanged()

            edtMa.text.clear()
            edtTen.text.clear()
            edtMa.requestFocus()
        }
    }
}