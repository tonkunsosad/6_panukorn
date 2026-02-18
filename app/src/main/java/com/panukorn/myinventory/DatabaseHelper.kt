package com.panukorn.myinventory

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "Inventory.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE products (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "price INTEGER," +
                    "quantity INTEGER)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS products")
        onCreate(db)
    }

    fun insertProduct(name: String, price: Int, quantity: Int): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("name", name)
        values.put("price", price)
        values.put("quantity", quantity)
        val result = db.insert("products", null, values)
        return result != -1L
    }

    fun getAllProducts() = readableDatabase.rawQuery("SELECT * FROM products", null)

    fun getProductById(id: Int) = readableDatabase.rawQuery("SELECT * FROM products WHERE id=?", arrayOf(id.toString()))

    fun updateProduct(id: Int, name: String, price: Int, quantity: Int): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("name", name)
        values.put("price", price)
        values.put("quantity", quantity)
        val result = db.update("products", values, "id=?", arrayOf(id.toString()))
        return result > 0
    }

    fun deleteProduct(id: Int): Boolean {
        val db = writableDatabase
        val result = db.delete("products", "id=?", arrayOf(id.toString()))
        return result > 0
    }
}
