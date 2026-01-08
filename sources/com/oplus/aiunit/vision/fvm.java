package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class fvm {
    public static final a e = new a();

    /* renamed from: a  reason: collision with root package name */
    public final Size f4302a;
    public final String b;
    public final Drawable c;
    public final Bundle d;

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    public fvm(Size size, String str, Drawable drawable, Bundle bundle) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intrinsics.checkNotNullParameter(bundle, "extra");
        this.f4302a = size;
        this.b = str;
        this.c = drawable;
        this.d = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fvm)) {
            return false;
        }
        fvm fvm = (fvm) obj;
        if (Intrinsics.areEqual(this.f4302a, fvm.f4302a) && Intrinsics.areEqual(this.b, fvm.b) && Intrinsics.areEqual(this.c, fvm.c) && Intrinsics.areEqual(this.d, fvm.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.b, this.f4302a.hashCode() * 31, 31);
        Drawable drawable = this.c;
        if (drawable == null) {
            i = 0;
        } else {
            i = drawable.hashCode();
        }
        return this.d.hashCode() + ((b + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionPreviewData(size=");
        sb.append(this.f4302a);
        sb.append(", mimeType=");
        sb.append(this.b);
        sb.append(", drawable=");
        sb.append(this.c);
        sb.append(", extra=");
        return kjd.a(sb, this.d, ')');
    }
}
