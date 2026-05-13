package com.example.sweetescape

import DessertAdapter
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class MainActivity : AppCompatActivity() {
    private lateinit var rvDessert: RecyclerView
    private val list = ArrayList<Dessert>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inisialisasi RecyclerView dari XML
        rvDessert = findViewById(R.id.rv_dessert)
        rvDessert.setHasFixedSize(true)

        // 2. Ambil data dari strings.xml dan masukkan ke list
        list.addAll(getListDessert())

        // 3. Tampilkan list menggunakan Adapter
        showRecyclerList()
    }

    private fun getListDessert(): ArrayList<Dessert> {
        val dataName = resources.getStringArray(R.array.data_name)
        val dataPrice = resources.getStringArray(R.array.data_price)
        val dataPhoto = resources.obtainTypedArray(R.array.data_photo)

        val listDessert = ArrayList<Dessert>()
        for (i in dataName.indices) {
            val dessert = Dessert(dataName[i], dataPrice[i], dataPhoto.getResourceId(i, -1))
            listDessert.add(dessert)
        }
        dataPhoto.recycle() // Penting untuk membebaskan memori
        return listDessert
    }

    private fun showRecyclerList() {
        // Mengatur agar list berderet secara vertikal
        rvDessert.layoutManager = LinearLayoutManager(this)

        // Memasang Adapter ke RecyclerView
        val dessertAdapter = DessertAdapter(list)
        rvDessert.adapter = dessertAdapter
    }
}