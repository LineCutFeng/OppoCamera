package com.oplus.aiunit.vision;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: SetAsContactPhotoActionBuilder.kt */
/* loaded from: classes8.dex */
public final class a1k extends os {
    public fue d;
    public Activity e;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("image_path", this.d);
        hashMap.put("activity", new WeakReference(this.e));
        return hashMap;
    }
}
