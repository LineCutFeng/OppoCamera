package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairRequestObserver.kt */
/* loaded from: classes10.dex */
public final class mf {

    /* renamed from: a  reason: collision with root package name */
    public final int f7155a;
    public final int b;
    public final String c;
    public final Bitmap d;

    public mf(Bitmap bitmap, int i, int i2, String str) {
        this.f7155a = i;
        this.b = i2;
        this.c = str;
        this.d = bitmap;
    }

    public final boolean equals(Object obj) {
        mf mfVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mf) && this.f7155a == (mfVar = (mf) obj).f7155a && this.b == mfVar.b && Intrinsics.areEqual(this.c, mfVar.c) && Intrinsics.areEqual(this.d, mfVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.b, Integer.hashCode(this.f7155a) * 31, 31);
        int i2 = 0;
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (a2 + i) * 31;
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            i2 = bitmap.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIRepairResult(code=");
        sb.append(this.f7155a);
        sb.append(", specificCode=");
        sb.append(this.b);
        sb.append(", msg=");
        sb.append(this.c);
        sb.append(", mask=");
        return lg2.b(sb, this.d, ')');
    }
}
