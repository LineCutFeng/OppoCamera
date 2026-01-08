package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class pwd {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f8722a;
    public final Bitmap b;

    public pwd(Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(bitmap, "coverBitmap");
        this.f8722a = bitmap;
        this.b = bitmap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pwd)) {
            return false;
        }
        pwd pwd = (pwd) obj;
        if (Intrinsics.areEqual(this.f8722a, pwd.f8722a) && Intrinsics.areEqual(this.b, pwd.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f8722a.hashCode() * 31;
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OliveCoverInfo(coverBitmap=");
        sb.append(this.f8722a);
        sb.append(", gainMap=");
        return lg2.b(sb, this.b, ')');
    }
}
