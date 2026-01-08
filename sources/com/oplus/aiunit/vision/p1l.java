package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveFileTaskInfo.kt */
/* loaded from: classes10.dex */
public final class p1l {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f8314a;
    public final ColorSpace b;

    public p1l(Uri uri, ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(uri, "sourceUri");
        this.f8314a = uri;
        this.b = colorSpace;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1l)) {
            return false;
        }
        p1l p1l = (p1l) obj;
        if (Intrinsics.areEqual(this.f8314a, p1l.f8314a) && Intrinsics.areEqual(this.b, p1l.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f8314a.hashCode() * 31;
        ColorSpace colorSpace = this.b;
        if (colorSpace == null) {
            i = 0;
        } else {
            i = colorSpace.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "SourceBitmapProfile(sourceUri=" + this.f8314a + ", colorSpace=" + this.b + ')';
    }
}
