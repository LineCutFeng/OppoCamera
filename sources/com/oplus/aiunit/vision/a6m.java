package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThumbnailResponse.kt */
/* loaded from: classes9.dex */
public final class a6m {

    /* renamed from: a  reason: collision with root package name */
    public int f1806a;
    public Bitmap b;

    public a6m() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a6m)) {
            return false;
        }
        a6m a6m = (a6m) obj;
        if (this.f1806a == a6m.f1806a && Intrinsics.areEqual(this.b, a6m.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f1806a) * 31;
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThumbnailResponse(resultCode=");
        sb.append(this.f1806a);
        sb.append(", bitmap=");
        return lg2.b(sb, this.b, ')');
    }

    public a6m(int i) {
        this.f1806a = 0;
        this.b = null;
    }
}
