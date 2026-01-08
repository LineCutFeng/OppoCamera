package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OutputData.kt */
/* loaded from: classes11.dex */
public final class f4j {

    /* renamed from: a  reason: collision with root package name */
    public final String f3989a;
    public final Uri b;
    public final Bitmap c;

    public f4j(String str, Uri uri, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(str, "targetAbsolutePath");
        this.f3989a = str;
        this.b = uri;
        this.c = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4j)) {
            return false;
        }
        f4j f4j = (f4j) obj;
        if (Intrinsics.areEqual(this.f3989a, f4j.f3989a) && Intrinsics.areEqual(this.b, f4j.b) && Intrinsics.areEqual(this.c, f4j.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f3989a.hashCode() * 31;
        int i2 = 0;
        Uri uri = this.b;
        if (uri == null) {
            i = 0;
        } else {
            i = uri.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            i2 = bitmap.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResultSaveFileData(targetAbsolutePath=");
        sb.append(this.f3989a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", thumbBitmap=");
        return lg2.b(sb, this.c, ')');
    }
}
