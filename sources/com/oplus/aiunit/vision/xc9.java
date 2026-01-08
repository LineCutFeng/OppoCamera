package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class xc9 {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f12053a;
    public final fue b;
    public final fue c;
    public final String d;
    public final Bitmap e;
    public final int f;

    public /* synthetic */ xc9(int i) {
        this(null, null, null, null, null, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc9)) {
            return false;
        }
        xc9 xc9 = (xc9) obj;
        if (Intrinsics.areEqual(this.f12053a, xc9.f12053a) && Intrinsics.areEqual(this.b, xc9.b) && Intrinsics.areEqual(this.c, xc9.c) && Intrinsics.areEqual(this.d, xc9.d) && Intrinsics.areEqual(this.e, xc9.e) && this.f == xc9.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        Uri uri = this.f12053a;
        if (uri == null) {
            i = 0;
        } else {
            i = uri.hashCode();
        }
        int i6 = i * 31;
        fue fue = this.b;
        if (fue == null) {
            i2 = 0;
        } else {
            i2 = fue.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        fue fue2 = this.c;
        if (fue2 == null) {
            i3 = 0;
        } else {
            i3 = fue2.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        String str = this.d;
        if (str == null) {
            i4 = 0;
        } else {
            i4 = str.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        Bitmap bitmap = this.e;
        if (bitmap != null) {
            i5 = bitmap.hashCode();
        }
        return Integer.hashCode(this.f) + ((i9 + i5) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GroupPhotoSaveResultInfo(resultUri=");
        sb.append(this.f12053a);
        sb.append(", itemPath=");
        sb.append(this.b);
        sb.append(", albumPath=");
        sb.append(this.c);
        sb.append(", filePath=");
        sb.append(this.d);
        sb.append(", savedBitmap=");
        sb.append(this.e);
        sb.append(", resultCode=");
        return kj1.a(sb, this.f, ')');
    }

    public xc9(Uri uri, fue fue, fue fue2, String str, Bitmap bitmap, int i) {
        this.f12053a = uri;
        this.b = fue;
        this.c = fue2;
        this.d = str;
        this.e = bitmap;
        this.f = i;
    }
}
