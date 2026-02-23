package com.soponivtk.myinventory

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddEditProductActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etPrice: EditText
    private lateinit var etQuantity: EditText
    private lateinit var btnSave: Button
    private lateinit var dao: ProductDao

    private var productId: Int = -1 // -1 = Add mode, else = Edit mode

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_product)

        dao = ProductDao(this)

        etName = findViewById(R.id.etName)
        etPrice = findViewById(R.id.etPrice)
        etQuantity = findViewById(R.id.etQuantity)
        btnSave = findViewById(R.id.btnSave)

        // รับข้อมูลจาก Intent (กรณี Edit)
        productId = intent.getIntExtra("PRODUCT_ID", -1)
        if (productId != -1) {
            title = "แก้ไขสินค้า"
            etName.setText(intent.getStringExtra("PRODUCT_NAME"))
            etPrice.setText(intent.getDoubleExtra("PRODUCT_PRICE", 0.0).toString())
            etQuantity.setText(intent.getIntExtra("PRODUCT_QUANTITY", 0).toString())
        } else {
            title = "เพิ่มสินค้า"
        }

        btnSave.setOnClickListener {
            saveProduct()
        }
    }

    private fun saveProduct() {
        val name = etName.text.toString().trim()
        val priceStr = etPrice.text.toString().trim()
        val quantityStr = etQuantity.text.toString().trim()

        if (name.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty()) {
            Toast.makeText(this, "กรุณากรอกข้อมูลให้ครบ", Toast.LENGTH_SHORT).show()
            return
        }

        val price = priceStr.toDoubleOrNull()
        val quantity = quantityStr.toIntOrNull()

        if (price == null || quantity == null) {
            Toast.makeText(this, "ราคาและจำนวนต้องเป็นตัวเลข", Toast.LENGTH_SHORT).show()
            return
        }

        val product = Product(id = productId, name = name, price = price, quantity = quantity)

        if (productId == -1) {
            dao.insertProduct(product)
            Toast.makeText(this, "เพิ่มสินค้าสำเร็จ", Toast.LENGTH_SHORT).show()
        } else {
            dao.updateProduct(product)
            Toast.makeText(this, "แก้ไขสินค้าสำเร็จ", Toast.LENGTH_SHORT).show()
        }

        finish()
    }
}
