package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.gson.JsonObject;
import com.oplus.dmp.sdk.BusinessConstants;

/* compiled from: OtherInfo.java */
/* loaded from: classes11.dex */
public final class ele extends dei {

    /* renamed from: a  reason: collision with root package name */
    public String f3744a;
    public int b;
    public boolean c;

    @Override // com.oplus.aiunit.vision.dei
    public final void c(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            int intExtra = registerReceiver.getIntExtra("status", -1);
            if (intExtra == 1) {
                this.f3744a = "unknown";
            } else if (intExtra == 2) {
                this.f3744a = "charging";
            } else if (intExtra == 3) {
                this.f3744a = "discharging";
            } else if (intExtra == 4) {
                this.f3744a = "not_charging";
            } else if (intExtra != 5) {
                this.f3744a = "unknown";
            } else {
                this.f3744a = "full";
            }
            this.c = registerReceiver.getBooleanExtra("present", false);
            this.b = registerReceiver.getIntExtra(BusinessConstants.AI_RECALL_RESOURCE_HEALTH, 1);
        }
    }

    @Override // com.oplus.aiunit.vision.dei
    public final void d(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("batteryStatus", this.f3744a);
        jsonObject2.addProperty("batteryPresent", Boolean.valueOf(this.c));
        jsonObject2.addProperty("batteryHealth", Integer.valueOf(this.b));
        jsonObject2.addProperty("sdkVersion", "1.1.0");
        jsonObject.add("OtherInfo", jsonObject2);
    }
}
