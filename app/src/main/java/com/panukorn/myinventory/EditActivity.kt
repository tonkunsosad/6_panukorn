package com.panukorn.myinventory

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private var productId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit)

        db = DatabaseHelper(this)
        productId = intent.getIntExtra("id", -1)

        val etName = findViewById<EditText>(R.id.etName)
        val etPrice = findViewById<EditText>(R.id.etPrice)
        val etQuantity = findViewById<EditText>(R.id.etQuantity)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        val cursor = db.getProductById(productId)
        if (cursor.moveToFirst()) {
            etName.setText(cursor.getString(1))
            etPrice.setText(cursor.getInt(2).toString())
            etQuantity.setText(cursor.getInt(3).toString())
        }
        cursor.close()

        btnUpdate.setOnClickListener {
            val name = etName.text.toString()
            val priceStr = etPrice.text.toString()
            val quantityStr = etQuantity.text.toString()

            if (name.isNotEmpty() && priceStr.isNotEmpty() && quantityStr.isNotEmpty()) {
                val price = priceStr.toInt()
                val quantity = quantityStr.toInt()
                val success = db.updateProduct(productId, name, price, quantity)
                if (success) {
                    Toast.makeText(this, "อัปเดตข้อมูลสำเร็จ", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "เกิดข้อผิดพลาดในการอัปเดต", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "กรุณากรอกข้อมูลให้ครบถ้วน", Toast.LENGTH_SHORT).show()
            }
        }

        btnDelete.setOnClickListener {
            val success = db.deleteProduct(productId)
            if (success) {
                Toast.makeText(this, "ลบข้อมูลสำเร็จ", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "เกิดข้อผิดพลาดในการลบ", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
