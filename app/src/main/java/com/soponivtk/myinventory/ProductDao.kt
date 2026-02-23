package com.soponivtk.myinventory

import android.content.ContentValues
import android.content.Context

class ProductDao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    // CREATE
    fun insertProduct(product: Product): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NAME, product.name)
            put(DatabaseHelper.COL_PRICE, product.price)
            put(DatabaseHelper.COL_QUANTITY, product.quantity)
        }
        val id = db.insert(DatabaseHelper.TABLE_NAME, null, values)
        db.close()
        return id
    }

    // READ ALL
    fun getAllProducts(): List<Product> {
        val products = mutableListOf<Product>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DatabaseHelper.TABLE_NAME, null, null, null, null, null,
            "${DatabaseHelper.COL_ID} ASC"
        )
        cursor.use {
            while (it.moveToNext()) {
                products.add(
                    Product(
                        id = it.getInt(it.getColumnIndexOrThrow(DatabaseHelper.COL_ID)),
                        name = it.getString(it.getColumnIndexOrThrow(DatabaseHelper.COL_NAME)),
                        price = it.getDouble(it.getColumnIndexOrThrow(DatabaseHelper.COL_PRICE)),
                        quantity = it.getInt(it.getColumnIndexOrThrow(DatabaseHelper.COL_QUANTITY))
                    )
                )
            }
        }
        db.close()
        return products
    }

    // UPDATE
    fun updateProduct(product: Product): Int {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_NAME, product.name)
            put(DatabaseHelper.COL_PRICE, product.price)
            put(DatabaseHelper.COL_QUANTITY, product.quantity)
        }
        val rows = db.update(
            DatabaseHelper.TABLE_NAME, values,
            "${DatabaseHelper.COL_ID} = ?", arrayOf(product.id.toString())
        )
        db.close()
        return rows
    }

    // DELETE
    fun deleteProduct(id: Int): Int {
        val db = dbHelper.writableDatabase
        val rows = db.delete(
            DatabaseHelper.TABLE_NAME,
            "${DatabaseHelper.COL_ID} = ?", arrayOf(id.toString())
        )
        db.close()
        return rows
    }
}
