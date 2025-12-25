package com.example.kt20251112


import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.device.DeviceManager
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.ComponentActivity


class MainActivity : ComponentActivity() {

    private val btnSIM1 by lazy { findViewById<Button>(R.id.btnSIM0) }
    private val btnSIM2 by lazy { findViewById<Button>(R.id.btnSIM1) }
    private val btnSetKiosk by lazy { findViewById<Button>(R.id.btnSetKiosk) }
    private val btnSetPassword by lazy { findViewById<Button>(R.id.btnSetPassword) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnSIM1.setOnClickListener { onSIM1ButtonClicked() }
        btnSIM2.setOnClickListener { onSIM2ButtonClicked() }
        btnSetKiosk.setOnClickListener { onSetKioskButtonClicked() }
        btnSetPassword.setOnClickListener { onSetPasswordButtonClicked() }
    }


    private fun onSIM1ButtonClicked() {
//        DeviceManager().setSettingProperty()
        DeviceManager().setDeviceOwner(
            ComponentName("com.example.kt20251112", "com.example.kt20251112.MainActivity"))
        getSystemService(DevicePolicyManager::class.java).lockNow()

    }


    private fun onSIM2ButtonClicked() {
        DeviceManager().setPreferData(1)
    }


    private fun onSetKioskButtonClicked() {
        DeviceManager().setLockTaskMode("com.example.kt20251112", true)
        DeviceManager().setSettingProperty("persist-persist.sys.urv.start.activity.onboot","com.example.kt20251112")
        DeviceManager().setSettingProperty("persist-persist.sys.urv.long.press.back.quit_screen_pinning","false")
        DeviceManager().setSettingProperty("persist-persist.sys.urv.replace.start.activity", "com.example.kt20251112")
    }


    private fun onSetPasswordButtonClicked() {
        DeviceManager().setSettingProperty("persist-persist.sys.urv.disable.appinfo", "true");
        DeviceManager().setSettingProperty("persist-persist.sys.urv.set.settings.password", "11");
    }


}

