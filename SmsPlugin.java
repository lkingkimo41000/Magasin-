package com.mastermagasin.app;

import android.Manifest;
import android.telephony.SmsManager;

import com.getcapacitor.PermissionState;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import com.getcapacitor.annotation.PermissionCallback;

import java.util.ArrayList;

@CapacitorPlugin(
    name = "SmsSender",
    permissions = { @Permission(strings = { Manifest.permission.SEND_SMS }, alias = "sms") }
)
public class SmsPlugin extends Plugin {

    @PluginMethod
    public void send(PluginCall call) {
        if (getPermissionState("sms") != PermissionState.GRANTED) {
            requestPermissionForAlias("sms", call, "smsPermsCallback");
            return;
        }
        doSend(call);
    }

    @PermissionCallback
    private void smsPermsCallback(PluginCall call) {
        if (getPermissionState("sms") == PermissionState.GRANTED) {
            doSend(call);
        } else {
            call.reject("تم رفض إذن إرسال الرسائل");
        }
    }

    private void doSend(PluginCall call) {
        String to = call.getString("to");
        String message = call.getString("message");
        if (to == null || message == null || to.isEmpty()) {
            call.reject("رقم أو نص ناقص");
            return;
        }
        try {
            SmsManager sm = SmsManager.getDefault();
            ArrayList<String> parts = sm.divideMessage(message);
            sm.sendMultipartTextMessage(to, null, parts, null, null);
            call.resolve();
        } catch (Exception e) {
            call.reject(e.getMessage() == null ? "فشل الإرسال" : e.getMessage());
        }
    }
}
