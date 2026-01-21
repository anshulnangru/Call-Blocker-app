package com.example.callblockerapp
import android.telecom.CallScreeningService.CallResponse
import android.telecom.CallScreeningService
import android.telecom.Call.Details
import android.content.Context

class CallBlockerService : CallScreeningService() {

    override fun onScreenCall(callDetails: Details) {
        val sharedPreferences = getSharedPreferences("CallBlockerPrefs", Context.MODE_PRIVATE)
        val isBlocking = sharedPreferences.getBoolean("isBlocking", false)

        val phoneNumber = callDetails.handle.schemeSpecificPart

        if (isBlocking) {
            // Example: block a specific number or block all calls if you want
            if (phoneNumber == "+917982173135") {
                val response = CallResponse.Builder()
                    .setDisallowCall(true)
                    .setRejectCall(true)
                    .setSkipCallLog(false)
                    .setSkipNotification(false)
                    .build()

                respondToCall(callDetails, response)
                return
            }
        }

        // Allow all calls if not blocking or number is not blocked
        val response = CallResponse.Builder()
            .setDisallowCall(false)
            .setRejectCall(false)
            .build()

        respondToCall(callDetails, response)
    }}
