package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MpfInfo.kt */
/* loaded from: classes9.dex */
public final class cad {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f2696a;
    public final int b;
    public final int c;

    public cad() {
        this(0, 0, 7);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        if (!Intrinsics.areEqual(cad.class, cls)) {
            return false;
        }
        if (obj != null) {
            cad cad = (cad) obj;
            if (Arrays.equals(this.f2696a, cad.f2696a) && this.b == cad.b && this.c == cad.c) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.oplus.gallery.olive_decoder.mpf.MpfItem");
    }

    public final int hashCode() {
        return (((Arrays.hashCode(this.f2696a) * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MpfItem(typeCode=");
        tb.b(this.f2696a, sb, ", offset=");
        sb.append(this.b);
        sb.append(", size=");
        return kj1.a(sb, this.c, ')');
    }

    public cad(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "typeCode");
        this.f2696a = bArr;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ cad(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? dad.j : null, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
