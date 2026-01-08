package com.oplus.aiunit.vision;

import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: CloseCardCaseActionBuilder.kt */
/* loaded from: classes8.dex */
public final class yc3 extends os {
    public WeakReference<Fragment> d;
    public String e = "";

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("fragment_ref", this.d);
        hashMap.put("dialog_title", this.e);
        return hashMap;
    }
}
