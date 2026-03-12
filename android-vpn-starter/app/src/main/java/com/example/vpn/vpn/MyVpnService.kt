package com.example.vpn.vpn

import android.app.PendingIntent
import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor
import java.io.IOException

class MyVpnService : VpnService() {
    private var vpnInterface: ParcelFileDescriptor? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // В реальном проекте получайте сервер/конфиг из intent extras.
        connectToServer()
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        disconnect()
    }

    private fun connectToServer() {
        // TODO: интегрируйте WireGuard/OpenVPN SDK здесь.
        val builder = Builder()
            .setSession("MyVpnSession")
            .addAddress("10.0.0.2", 24)
            .addDnsServer("1.1.1.1")
            .addRoute("0.0.0.0", 0)
            .setConfigureIntent(configurePendingIntent())

        try {
            vpnInterface = builder.establish()
        } catch (e: Exception) {
            disconnect()
        }
    }

    private fun disconnect() {
        try {
            vpnInterface?.close()
            vpnInterface = null
        } catch (_: IOException) {
            // no-op
        }
    }

    private fun configurePendingIntent(): PendingIntent {
        val intent = packageManager.getLaunchIntentForPackage(packageName)
            ?: Intent()
        return PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }
}
