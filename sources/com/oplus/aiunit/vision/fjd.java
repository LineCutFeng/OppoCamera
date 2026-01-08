package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveResult.kt */
/* loaded from: classes10.dex */
public final class fjd {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f4166a;
    public final fue b;
    public final fue c;
    public final String d;
    public final Bitmap e;

    public fjd(Uri uri, fue fue, fue fue2, String str, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(uri, "resultUri");
        this.f4166a = uri;
        this.b = fue;
        this.c = fue2;
        this.d = str;
        this.e = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fjd)) {
            return false;
        }
        fjd fjd = (fjd) obj;
        if (Intrinsics.areEqual(this.f4166a, fjd.f4166a) && Intrinsics.areEqual(this.b, fjd.b) && Intrinsics.areEqual(this.c, fjd.c) && Intrinsics.areEqual(this.d, fjd.d) && Intrinsics.areEqual(this.e, fjd.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int hashCode = this.f4166a.hashCode() * 31;
        int i4 = 0;
        fue fue = this.b;
        if (fue == null) {
            i = 0;
        } else {
            i = fue.hashCode();
        }
        int i5 = (hashCode + i) * 31;
        fue fue2 = this.c;
        if (fue2 == null) {
            i2 = 0;
        } else {
            i2 = fue2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        String str = this.d;
        if (str == null) {
            i3 = 0;
        } else {
            i3 = str.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        Bitmap bitmap = this.e;
        if (bitmap != null) {
            i4 = bitmap.hashCode();
        }
        return i7 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NewFileInfo(resultUri=");
        sb.append(this.f4166a);
        sb.append(", itemPath=");
        sb.append(this.b);
        sb.append(", albumPath=");
        sb.append(this.c);
        sb.append(", filePath=");
        sb.append(this.d);
        sb.append(", previewBitmap=");
        return lg2.b(sb, this.e, ')');
    }
}
