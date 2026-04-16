package com.example.medishelf

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley

class MainActivity : AppCompatActivity() {

    private val API_URL = "https://mocki.io/v1/your-medicine-api"

    private lateinit var btnFetch: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var tvStatus: TextView
    private lateinit var recyclerView: RecyclerView

    private val medicineList = mutableListOf<Medicine>()
    private lateinit var adapter: MedicineAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnFetch = findViewById(R.id.btnFetch)
        progressBar = findViewById(R.id.progressBar)
        tvStatus = findViewById(R.id.tvStatus)
        recyclerView = findViewById(R.id.recyclerView)

        adapter = MedicineAdapter(medicineList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnFetch.setOnClickListener {
            fetchMedicineData()
        }
    }

    private fun fetchMedicineData() {
        progressBar.visibility = View.VISIBLE
        tvStatus.text = "Fetching medicines..."
        medicineList.clear()

        val queue = Volley.newRequestQueue(this)

        val request = JsonArrayRequest(
            Request.Method.GET,
            API_URL,
            null,
            { response ->
                for (i in 0 until response.length()) {
                    val obj = response.getJSONObject(i)

                    val medicine = Medicine(
                        obj.getString("name"),
                        obj.getInt("quantity"),
                        obj.getString("expiry"),
                        obj.getString("status")
                    )

                    medicineList.add(medicine)
                }

                adapter.notifyDataSetChanged()
                tvStatus.text = "Fetched ${medicineList.size} medicines"
                progressBar.visibility = View.GONE
            },
            { error ->
                tvStatus.text = "Error: ${error.message}"
                progressBar.visibility = View.GONE
                Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
            }
        )

        queue.add(request)
    }
}