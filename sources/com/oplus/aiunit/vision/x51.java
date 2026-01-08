package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppsSecurityData.kt */
/* loaded from: classes9.dex */
public final class x51 {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f11972a;
    public final String b;

    public x51(byte[] bArr, String str) {
        Intrinsics.checkNotNullParameter(bArr, "aesKey");
        Intrinsics.checkNotNullParameter(str, "aesEncryptKey");
        this.f11972a = bArr;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(x51.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.security.AppsSecurityData");
        x51 x51 = (x51) obj;
        if (Arrays.equals(this.f11972a, x51.f11972a) && Intrinsics.areEqual(this.b, x51.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Arrays.hashCode(this.f11972a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppsSecurityData(aesKey=");
        tb.b(this.f11972a, sb, ", aesEncryptKey=");
        return q15.a(sb, this.b, ')');
    }
}
