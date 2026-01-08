package com.oplus.aiunit.vision;

import android.app.Activity;
import java.util.HashMap;
import java.util.List;

/* compiled from: PhotoToOcrScannerActionBuilder.kt */
/* loaded from: classes8.dex */
public final class x0h extends os {
    public Activity d;
    public Boolean e = Boolean.FALSE;
    public boolean f;
    public List<fue> g;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("activity", this.d);
        hashMap.put("type_pdf", this.e);
        hashMap.put("type_super_text", Boolean.valueOf(this.f));
        hashMap.put("path_list", this.g);
        return hashMap;
    }
}
