package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* compiled from: OldDeviceConverter.java */
/* loaded from: classes11.dex */
public final class wvd extends hni {
    @Override // com.oplus.aiunit.vision.hni
    /* renamed from: b */
    public final String a(ix2 ix2) {
        if (ix2 == null) {
            return "";
        }
        return c(ix2);
    }

    @Override // com.oplus.aiunit.vision.hni
    public final void d(StringBuilder sb, ix2 ix2, int i, boolean z) {
        String str;
        String str2;
        String str3 = "，";
        if (i == 0) {
            if (z) {
                str = ix2.g;
            } else {
                str = ix2.c;
            }
            boolean z2 = !TextUtils.isEmpty(str);
            if (z2) {
                sb.append(str);
            }
            if (z) {
                str2 = ix2.c;
            } else {
                str2 = ix2.g;
            }
            if (!TextUtils.isEmpty(str2)) {
                if (z2) {
                    if (!z) {
                        str3 = ", ";
                    }
                    sb.append(str3);
                }
                sb.append(str2);
            }
        } else if (1 == i && ix2 != null && !TextUtils.isEmpty(ix2.c)) {
            if (this.f5147a == null || !z) {
                sb.insert(0, ", ").insert(0, ix2.c);
                return;
            }
            sb.append(str3);
            sb.append(ix2.c);
        }
    }

    @Override // com.oplus.aiunit.vision.hni
    public final String f(ix2 ix2) {
        return c(ix2);
    }
}
