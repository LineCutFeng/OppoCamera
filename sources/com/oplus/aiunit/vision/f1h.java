package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.HashMap;
import java.util.List;

/* compiled from: PhotoToPdfActionBuilder.kt */
/* loaded from: classes8.dex */
public final class f1h extends os {
    public Context d;
    public List<String> e;
    public List<fue> f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("context", this.d);
        hashMap.put("current_path_list", this.e);
        hashMap.put("path_list", this.f);
        return hashMap;
    }
}
