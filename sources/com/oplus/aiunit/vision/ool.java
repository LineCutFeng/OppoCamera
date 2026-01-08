package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.gson.JsonObject;
import com.oplus.dmp.sdk.BusinessConstants;

/* compiled from: SysInfo.java */
/* loaded from: classes11.dex */
public final class ool extends dei {

    /* renamed from: a  reason: collision with root package name */
    public String f8143a;
    public String b;
    public int c;
    public String d;
    public String e;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public final a j = new a();

    /* compiled from: SysInfo.java */
    /* loaded from: classes11.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Bundle extras;
            ool ool = ool.this;
            try {
                if (intent.getAction().equals("android.hardware.usb.action.USB_STATE") && (extras = intent.getExtras()) != null) {
                    ool.f = extras.getBoolean("connected");
                    boolean z = ool.f;
                }
            } catch (Exception e) {
                pu8.c(e.toString());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void b(Context context) {
        try {
            context.unregisterReceiver(this.j);
        } catch (Exception e) {
            pu8.c(e.toString());
        }
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void c(Context context) {
        this.f8143a = Build.VERSION.INCREMENTAL;
        this.b = Build.DISPLAY;
        this.c = Build.VERSION.SDK_INT;
        this.d = Build.VERSION.SECURITY_PATCH;
        this.e = Build.BOOTLOADER;
        this.g = System.currentTimeMillis();
        this.h = SystemClock.elapsedRealtime();
        this.i = SystemClock.uptimeMillis();
        context.registerReceiver(this.j, new IntentFilter("android.hardware.usb.action.USB_STATE"));
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void d(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("osVersion", this.f8143a);
        jsonObject2.addProperty("romVersion", this.b);
        jsonObject2.addProperty(BusinessConstants.API_VERSION_KEY, Integer.valueOf(this.c));
        jsonObject2.addProperty("secVersion", this.d);
        jsonObject2.addProperty("bootloaderVersion", this.e);
        jsonObject2.addProperty("usbStatus", Boolean.valueOf(this.f));
        jsonObject2.addProperty("curTime", Long.valueOf(this.g));
        jsonObject2.addProperty("upTime", Long.valueOf(this.h));
        jsonObject2.addProperty("activeTime", Long.valueOf(this.i));
        jsonObject.add("SysInfo", jsonObject2);
    }
}
