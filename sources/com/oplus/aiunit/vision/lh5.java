package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.customer.feedback.sdk.model.RequestData;
import com.google.gson.JsonObject;

/* compiled from: DevInfo.java */
/* loaded from: classes11.dex */
public final class lh5 extends dei {

    /* renamed from: a  reason: collision with root package name */
    public String f6768a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "phone";

    @Override // com.oplus.aiunit.vision.dei
    public final void c(Context context) {
        this.f6768a = Build.getRadioVersion();
        this.b = Build.MODEL;
        this.c = Build.PRODUCT;
        this.d = Build.BRAND;
        this.e = Build.HARDWARE;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        double sqrt = Math.sqrt(Math.pow((double) displayMetrics.heightPixels, 2.0d) + Math.pow((double) displayMetrics.widthPixels, 2.0d)) / ((double) displayMetrics.densityDpi);
        int i = context.getResources().getConfiguration().screenLayout & 192;
        boolean z = true;
        if (context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("plugged", -1) != 1) {
            z = false;
        }
        if (sqrt >= 10.0d && i > 3 && z) {
            this.f = "TV";
        } else if (sqrt <= 2.5d) {
            this.f = "watch";
        } else {
            this.f = "phone";
        }
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void d(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("buildID", this.f6768a);
        jsonObject2.addProperty(RequestData.TYPE_MODEL, this.b);
        jsonObject2.addProperty("product", this.c);
        jsonObject2.addProperty(RequestData.TYPE_BRAND, this.d);
        jsonObject2.addProperty("hwName", this.e);
        jsonObject2.addProperty("platform", this.f);
        jsonObject.add("DevInfo", jsonObject2);
    }
}
