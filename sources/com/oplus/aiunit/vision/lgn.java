package com.oplus.aiunit.vision;

import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutEntities.kt */
/* loaded from: classes8.dex */
public final class lgn {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f6760a;
    public final List<Rect> b;
    public final List<List<Point>> c;

    public lgn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lgn)) {
            return false;
        }
        lgn lgn = (lgn) obj;
        if (Intrinsics.areEqual(this.f6760a, lgn.f6760a) && Intrinsics.areEqual(this.b, lgn.b) && Intrinsics.areEqual(this.c, lgn.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ra3.a(this.b, this.f6760a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoMattingProduct(maskUri=");
        sb.append(this.f6760a);
        sb.append(", outerBounds=");
        sb.append(this.b);
        sb.append(", strokeCoordinates=");
        return irl.a(sb, this.c, ')');
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends java.util.List<? extends android.graphics.Point>> */
    /* JADX WARN: Multi-variable type inference failed */
    public lgn(Uri uri, List<Rect> list, List<? extends List<? extends Point>> list2) {
        Intrinsics.checkNotNullParameter(uri, "maskUri");
        Intrinsics.checkNotNullParameter(list, "outerBounds");
        Intrinsics.checkNotNullParameter(list2, "strokeCoordinates");
        this.f6760a = uri;
        this.b = list;
        this.c = list2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ lgn(int r3) {
        /*
            r2 = this;
            android.net.Uri r3 = android.net.Uri.EMPTY
            java.lang.String r0 = "EMPTY"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r2.<init>(r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lgn.<init>(int):void");
    }
}
