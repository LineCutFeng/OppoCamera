package com.oplus.aiunit.vision;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: ProjectionActionBuilder.kt */
/* loaded from: classes8.dex */
public final class d7i extends os {
    public Integer d;
    public Activity e;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity_ref", new WeakReference(this.e));
        hashMap.put("request_code", this.d);
        return hashMap;
    }
}
