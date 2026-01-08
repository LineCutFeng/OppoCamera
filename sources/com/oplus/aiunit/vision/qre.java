package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PanoramicSegmentationInfo.kt */
/* loaded from: classes10.dex */
public final class qre implements h16 {

    /* renamed from: a  reason: collision with root package name */
    public final sqj f9136a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final int f;

    public qre(sqj sqj, boolean z, boolean z2, boolean z3, int i, int i2) {
        this.f9136a = sqj;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = i;
        this.f = i2;
    }

    @Override // com.oplus.aiunit.vision.h16
    public final void clear() {
        Bitmap bitmap;
        sqj sqj = this.f9136a;
        if (sqj != null) {
            bitmap = sqj.f10041a;
        } else {
            bitmap = null;
        }
        w42.g(bitmap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qre)) {
            return false;
        }
        qre qre = (qre) obj;
        if (Intrinsics.areEqual(this.f9136a, qre.f9136a) && this.b == qre.b && this.c == qre.c && this.d == qre.d && this.e == qre.e && this.f == qre.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        sqj sqj = this.f9136a;
        if (sqj == null) {
            i = 0;
        } else {
            i = sqj.hashCode();
        }
        return Integer.hashCode(this.f) + l65.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, i * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PanoramicSegmentationInfo(segmentResult=");
        sb.append(this.f9136a);
        sb.append(", isContentSensitive=");
        sb.append(this.b);
        sb.append(", isContentDoubtful=");
        sb.append(this.c);
        sb.append(", isSizeSupport=");
        sb.append(this.d);
        sb.append(", code=");
        sb.append(this.e);
        sb.append(", specifyCode=");
        return kj1.a(sb, this.f, ')');
    }
}
