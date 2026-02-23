package com.soponivtk.myinventory

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter
    private lateinit var dao: ProductDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dao = ProductDao(this)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = ProductAdapter(
            mutableListOf(),
            onEdit = { product ->
                val intent = Intent(this, AddEditProductActivity::class.java)
                intent.putExtra("PRODUCT_ID", product.id)
                intent.putExtra("PRODUCT_NAME", product.name)
                intent.putExtra("PRODUCT_PRICE", product.price)
                intent.putExtra("PRODUCT_QUANTITY", product.quantity)
                startActivity(intent)
            },
            onDelete = { product ->
                AlertDialog.Builder(this)
                    .setTitle("ลบสินค้า")
                    .setMessage("ต้องการลบ \"${product.name}\" ใช่หรือไม่?")
                    .setPositiveButton("ลบ") { _, _ ->
                        dao.deleteProduct(product.id)
                        loadProducts()
                    }
                    .setNegativeButton("ยกเลิก", null)
                    .show()
            }
        )
        recyclerView.adapter = adapter

        val fab: FloatingActionButton = findViewById(R.id.fab)
        fab.setOnClickListener {
            startActivity(Intent(this, AddEditProductActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadProducts()
    }

    private fun loadProducts() {
        adapter.updateData(dao.getAllProducts())
    }
}
