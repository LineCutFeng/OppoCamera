package com.baidu.mshield.x6.c;

import android.view.InputDevice;
import com.baidu.mshield.x6.f.f;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SystemInfoUtils.java */
/* loaded from: classes.dex */
public class b {
    public static String a() {
        int i;
        try {
            int[] deviceIds = InputDevice.getDeviceIds();
            JSONArray jSONArray = new JSONArray();
            for (int i2 : deviceIds) {
                InputDevice device = InputDevice.getDevice(i2);
                if (device != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("0", device.getName());
                    jSONObject.put("1", device.isVirtual() ? 1 : 0);
                    jSONObject.put("2", device.getVendorId());
                    jSONObject.put("3", device.getSources());
                    String inputDevice = device.toString();
                    if (inputDevice.indexOf("Location: built-in") > 0) {
                        i = 1;
                    } else if (inputDevice.indexOf("Location: external") > 0) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("4", i);
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray.toString().replace("   ", "");
        } catch (Exception e) {
            f.b(e);
            return "";
        }
    }

    public static boolean b() {
        return true;
    }
}
