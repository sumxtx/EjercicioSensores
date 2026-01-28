package com.sumtek.actividad_fisica_sensores

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var etActivityName: EditText
    private lateinit var etDuration: EditText
    private lateinit var btnSave: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ActivityAdapter

    private val sessionList = mutableListOf<ActivitySession>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupListeners()
    }

    private fun initViews() {
        etActivityName = findViewById(R.id.etActivityName)
        etDuration = findViewById(R.id.etDuration)
        btnSave = findViewById(R.id.btnSave)
        recyclerView = findViewById(R.id.recyclerView)
    }
    private fun setupRecyclerView() {
        adapter = ActivityAdapter(sessionList)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun setupListeners() {
        btnSave.setOnClickListener {
            saveActivity()
        }
    }

    private fun saveActivity() {
        val name = etActivityName.text.toString().trim()
        val durationStr = etDuration.text.toString().trim()

        if(name.isEmpty() || durationStr.isEmpty()) {
            android.widget.Toast.makeText(this, "Completa los campos", android.widget.Toast.LENGTH_SHORT).show()
            return
        }

        val duration =  durationStr.toIntOrNull()
        if(duration == null){
            android.widget.Toast.makeText(this, "Duracion Invalida", android.widget.Toast.LENGTH_SHORT).show()
            return
        }

        val newSession = ActivitySession(
            nombre = name,
            duration = duration,
            fecha = java.util.Date(),
            tipo = "Manual"
        )

        sessionList.add(newSession)
        adapter.submitList(sessionList.toList())

        etActivityName.text.clear()
        etDuration.text.clear()

        navigateToRealTimeSession()
    }

    private fun navigateToRealTimeSession() {
        val intent = Intent(this, RealTimeActivity::class.java)
        startActivity(intent)
    }


}