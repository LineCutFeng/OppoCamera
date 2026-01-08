package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class cua {

    /* renamed from: a  reason: collision with root package name */
    public final String f2995a;
    public final Uri b;
    public final fue c;
    public final nc9 d;
    public final int e;
    public final ColorSpace f;
    public final boolean g;

    public cua(String str, Uri uri, fue fue, nc9 nc9, int i, ColorSpace colorSpace, boolean z) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(uri, "srcUri");
        Intrinsics.checkNotNullParameter(fue, "srcPath");
        Intrinsics.checkNotNullParameter(nc9, "srcOptimizedState");
        Intrinsics.checkNotNullParameter(colorSpace, "srcColorSpace");
        this.f2995a = str;
        this.b = uri;
        this.c = fue;
        this.d = nc9;
        this.e = i;
        this.f = colorSpace;
        this.g = z;
    }

    public final ColorSpace a() {
        return this.f;
    }

    public final nc9 b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cua)) {
            return false;
        }
        cua cua = (cua) obj;
        if (Intrinsics.areEqual(this.f2995a, cua.f2995a) && Intrinsics.areEqual(this.b, cua.b) && Intrinsics.areEqual(this.c, cua.c) && Intrinsics.areEqual(this.d, cua.d) && this.e == cua.e && Intrinsics.areEqual(this.f, cua.f) && this.g == cua.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        int a2 = l65.a(this.e, (hashCode3 + ((hashCode2 + ((hashCode + (this.f2995a.hashCode() * 31)) * 31)) * 31)) * 31, 31);
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + a2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageInfoParams(filePath=");
        sb.append(this.f2995a);
        sb.append(", srcUri=");
        sb.append(this.b);
        sb.append(", srcPath=");
        sb.append(this.c);
        sb.append(", srcOptimizedState=");
        sb.append(this.d);
        sb.append(", rotation=");
        sb.append(this.e);
        sb.append(", srcColorSpace=");
        sb.append(this.f);
        sb.append(", isNeedChangeSuffix=");
        return lg2.c(sb, this.g, ')');
    }
}
