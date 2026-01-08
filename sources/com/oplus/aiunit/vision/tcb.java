package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.tdj;

/* compiled from: JpInterceptor.java */
/* loaded from: classes11.dex */
public final class tcb implements w7b<ix2, String> {
    @Override // com.oplus.aiunit.vision.w7b
    public final String a(tdj.b bVar) {
        boolean z;
        ix2 ix2 = (ix2) bVar.c;
        if (ix2 == null || !"JP".equalsIgnoreCase(ix2.h)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (gzb.c(ix2)) {
                return ix2.f;
            }
            if (!TextUtils.isEmpty(ix2.d)) {
                return ix2.d;
            }
            if (!TextUtils.isEmpty(ix2.f)) {
                return ix2.f;
            }
        }
        return (String) bVar.a(ix2);
    }
}
