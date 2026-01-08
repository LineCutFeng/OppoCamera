package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.gson.JsonObject;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;

/* compiled from: HardInfo.java */
/* loaded from: classes11.dex */
public final class pn9 extends dei {

    /* renamed from: a  reason: collision with root package name */
    public String f8579a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;

    public static String e() {
        Object invoke;
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            Field declaredField = defaultAdapter.getClass().getDeclaredField("mService");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(defaultAdapter);
            if (obj == null || (invoke = obj.getClass().getMethod("getAddress", new Class[0]).invoke(obj, new Object[0])) == null || !(invoke instanceof String)) {
                return "02:00:00:00:00:00";
            }
            return (String) invoke;
        } catch (Exception e) {
            pu8.c(e.toString());
            return "ERR";
        }
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void c(Context context) {
        int i;
        HashMap hashMap;
        String str;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        this.f8579a = displayMetrics.widthPixels + "," + displayMetrics.heightPixels;
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        if (displayMetrics2 != null) {
            i = displayMetrics2.densityDpi;
        } else {
            i = 0;
        }
        this.b = i;
        try {
            hashMap = ww4.a(new FileInputStream(UCDeviceInfoUtil.PROC_CPU_INFO), new qle());
        } catch (IOException e) {
            pu8.c(e.toString());
            hashMap = null;
        }
        if (hashMap != null) {
            str = ((String) hashMap.get("Features")) + "," + ((String) hashMap.get("Processor")) + "," + ((String) hashMap.get("CPU architecture")) + "," + ((String) hashMap.get("Hardware")) + "," + ((String) hashMap.get("Serial"));
        } else {
            str = "";
        }
        this.c = str;
        String[] strArr = Build.SUPPORTED_ABIS;
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArr) {
            sb.append(str2);
            sb.append(",");
        }
        sb.delete(sb.length() - 1, sb.length());
        this.d = sb.toString();
        if (context.getPackageManager().checkPermission("android.permission.BLUETOOTH", context.getPackageName()) != 0) {
            this.e = "NOP";
            return;
        }
        try {
            this.e = BluetoothAdapter.getDefaultAdapter().getName();
            this.f = e();
        } catch (Exception e2) {
            pu8.c(e2.toString());
            this.e = "ERR";
        }
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void d(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("screenSize", this.f8579a);
        jsonObject2.addProperty("screenDpi", Integer.valueOf(this.b));
        jsonObject2.addProperty("cpuID", this.c);
        jsonObject2.addProperty("cpuType", this.d);
        jsonObject2.addProperty("btName", this.e);
        jsonObject2.addProperty("btMac", this.f);
        jsonObject.add("HardInfo", jsonObject2);
    }
}
