package com.sumtek.actividad_fisica_sensores

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RealTimeActivity: AppCompatActivity(), SensorEventListener {

    private lateinit var tvMovementStatus: TextView
    private lateinit var tvAccelerometerStatus: TextView
    private lateinit var btnFinish: Button
    private lateinit var sensorManager: SensorManager
    private var accelerometer: Sensor? = null




    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_real_time)

        initViews()
        setupSensors()
    }

    private fun setupSensors() {
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        btnFinish.setOnClickListener {
            finishSession()
        }
    }

    override fun onResume() {
        super.onResume()
        accelerometer?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause(){
        super.onPause()
        sensorManager.unregisterListener(this)
    }


    private fun initViews() {
        tvMovementStatus = findViewById(R.id.tvMovementStatus)
        tvAccelerometerStatus = findViewById(R.id.tvAccelerometerStatus)
        btnFinish = findViewById(R.id.btnFinish)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {

    }

    override fun onSensorChanged(event: SensorEvent?){
        if(event == null || event.sensor.type != Sensor.TYPE_ACCELEROMETER) return

        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]

        val acceleration = Math.sqrt(((x * x) + (y * y) + (z * z)).toDouble()) - SensorManager.GRAVITY_EARTH

        updateUI(acceleration)
    }

    private fun updateUI(acceleration: Double) {
        val layout = findViewById<android.view.View>(R.id.realTimeLayout)
        tvAccelerometerStatus.text = acceleration.toString()
        when {
            acceleration < 1.0 -> {
                tvMovementStatus.text = "Sin movimiento"
                layout.setBackgroundColor(android.graphics.Color.WHITE)
            }
            acceleration < 5.0 -> {
                tvMovementStatus.text = "Movimiento suave"
                layout.setBackgroundColor(android.graphics.Color.BLUE)
            }
            else -> {
                tvMovementStatus.text = "Movimiento intenso"
                layout.setBackgroundColor(android.graphics.Color.GREEN)

            }
        }

    }
}

private fun RealTimeActivity.finishSession() {
    finish()
}
