package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.platform.account.net.log.CloudLogLevel;
import org.json.JSONObject;

/* compiled from: DeviceSecurityHeader.java */
/* loaded from: classes4.dex */
public final class yh5 {
    public static String a(Context context, @Nullable q4a q4a) {
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject();
            if (q4a != null) {
                jSONObject.put("imei", q4a.getImei());
                jSONObject.put("imei1", q4a.getImei1());
                jSONObject.put("mac", q4a.getMac());
                jSONObject.put("serialNum", q4a.getSerialNum());
                jSONObject.put("serial", q4a.getSerial());
                jSONObject.put("wifissid", q4a.getWifiSsid());
                if (!TextUtils.isEmpty(q4a.getSlot0Iccid()) || !TextUtils.isEmpty(q4a.getSlot0Imsi()) || !TextUtils.isEmpty(q4a.getSlot0PhoneNum())) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("iccid", q4a.getSlot0Iccid());
                    jSONObject2.put("imsi", q4a.getSlot0Imsi());
                    jSONObject2.put("phoneNum", q4a.getSlot0PhoneNum());
                    jSONObject.put("slot0", jSONObject2.toString());
                }
                if (!TextUtils.isEmpty(q4a.getSlot1Iccid()) || !TextUtils.isEmpty(q4a.getSlot1Imsi()) || !TextUtils.isEmpty(q4a.getSlot1PhoneNum())) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("iccid", q4a.getSlot1Iccid());
                    jSONObject3.put("imsi", q4a.getSlot1Imsi());
                    jSONObject3.put("phoneNum", q4a.getSlot1PhoneNum());
                    jSONObject.put("slot1", jSONObject3.toString());
                }
            }
            if (context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            String str = "DeviceSecurityHeader state hasPermission = " + z;
            CloudLogLevel cloudLogLevel = jn3.f5961a;
            if (jn3.d(CloudLogLevel.LEVEL_DEBUG)) {
                Log.d(jn3.b("DeviceSecurityHeader"), str);
            }
            jSONObject.put("hasPermission", z);
            jSONObject.put("deviceName", o2n.b(context));
            String str2 = s2n.f9740a;
            String a2 = epl.a(bse.d("zg&~mflgz&gxd}{&eizcm|&fiem"), "");
            if (TextUtils.isEmpty(a2)) {
                a2 = epl.a(bse.d("zg&gxxg&eizcm|&fiem"), "");
            }
            if (!TextUtils.isEmpty(a2) && a2.length() >= 100) {
                a2 = TextUtils.substring(a2, 0, 99);
            }
            jSONObject.put("marketName", a2);
            return jSONObject.toString();
        } catch (Exception e) {
            jn3.a("DeviceSecurityHeader", "DeviceSecurityHeader" + e);
            return "";
        }
    }
}
