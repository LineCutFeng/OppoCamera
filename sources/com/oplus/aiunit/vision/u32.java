package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.qyc;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageEncoder.kt */
/* loaded from: classes8.dex */
public final class u32 {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f10629a;
    public final Bitmap b;
    public final Bitmap c = null;
    public final qyc d;

    public u32(Uri uri, Bitmap bitmap) {
        qyc.a aVar = qyc.a.f9213a;
        Intrinsics.checkNotNullParameter(uri, "exportDestination");
        Intrinsics.checkNotNullParameter(bitmap, "primaryImage");
        Intrinsics.checkNotNullParameter(aVar, TtmlNode.TAG_METADATA);
        this.f10629a = uri;
        this.b = bitmap;
        this.d = aVar;
    }

    public final Uri a() {
        return this.f10629a;
    }

    public final Bitmap b() {
        return this.c;
    }

    public final qyc c() {
        return this.d;
    }

    public final Bitmap d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u32)) {
            return false;
        }
        u32 u32 = (u32) obj;
        if (Intrinsics.areEqual(this.f10629a, u32.f10629a) && Intrinsics.areEqual(this.b, u32.b) && Intrinsics.areEqual(this.c, u32.c) && Intrinsics.areEqual(this.d, u32.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = mi.a(this.b, this.f10629a.hashCode() * 31, 31);
        Bitmap bitmap = this.c;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        return this.d.hashCode() + ((a2 + i) * 31);
    }

    public final String toString() {
        return "BitmapExportContent(exportDestination=" + this.f10629a + ", primaryImage=" + this.b + ", gainmap=" + this.c + ", metadata=" + this.d + ")";
    }
}
