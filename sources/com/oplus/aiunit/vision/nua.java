package com.oplus.aiunit.vision;

import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutEntities.kt */
/* loaded from: classes8.dex */
public final class nua {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f7777a;
    public final Rect b;
    public final List<Point> c;

    public nua() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nua)) {
            return false;
        }
        nua nua = (nua) obj;
        if (Intrinsics.areEqual(this.f7777a, nua.f7777a) && Intrinsics.areEqual(this.b, nua.b) && Intrinsics.areEqual(this.c, nua.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + vm2.a(this.b, this.f7777a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageMattingProduct(maskUri=");
        sb.append(this.f7777a);
        sb.append(", outerBounds=");
        sb.append(this.b);
        sb.append(", strokeCoordinates=");
        return irl.a(sb, this.c, ')');
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends android.graphics.Point> */
    /* JADX WARN: Multi-variable type inference failed */
    public nua(Uri uri, Rect rect, List<? extends Point> list) {
        Intrinsics.checkNotNullParameter(uri, "maskUri");
        Intrinsics.checkNotNullParameter(rect, "outerBounds");
        Intrinsics.checkNotNullParameter(list, "strokeCoordinates");
        this.f7777a = uri;
        this.b = rect;
        this.c = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ nua(int r3) {
        /*
            r2 = this;
            android.net.Uri r3 = android.net.Uri.EMPTY
            java.lang.String r0 = "EMPTY"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r2.<init>(r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nua.<init>(int):void");
    }
}
