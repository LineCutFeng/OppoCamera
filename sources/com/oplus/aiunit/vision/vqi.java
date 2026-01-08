package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.HashMap;

/* compiled from: RenameFileActionBuilder.kt */
/* loaded from: classes8.dex */
public final class vqi extends os {
    public Context d;
    public fue e;
    public Boolean f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("context", this.d);
        hashMap.put("current_path", this.e);
        hashMap.put("is_floating_window_mode", this.f);
        return hashMap;
    }
}
