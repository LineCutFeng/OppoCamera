package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: EliminatePath.kt */
@SourceDebugExtension({"SMAP\nEliminatePath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminatePath.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/engine/EliminatePath\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n766#2:87\n857#2,2:88\n*S KotlinDebug\n*F\n+ 1 EliminatePath.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/engine/EliminatePath\n*L\n49#1:87\n49#1:88,2\n*E\n"})
/* loaded from: classes10.dex */
public final class u17 {

    /* renamed from: a  reason: collision with root package name */
    public final a f10610a;
    public final RectF b;
    public final ArrayList c;
    public final ArrayList d;

    /* compiled from: EliminatePath.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f10611a;
        public int b;

        public a(int i, int i2) {
            this.f10611a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f10611a == aVar.f10611a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f10611a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Size(strokeWidthProgress=");
            sb.append(this.f10611a);
            sb.append(", strokeWidth=");
            return kj1.a(sb, this.b, ')');
        }
    }

    public u17(a aVar, RectF rectF) {
        Intrinsics.checkNotNullParameter(aVar, "size");
        Intrinsics.checkNotNullParameter(rectF, "drawingOutBound");
        this.f10610a = aVar;
        this.b = rectF;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = arrayList;
    }

    public final void a(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "mapPoint");
        this.c.add(pointF);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0034 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x000b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int b() {
        /*
            r6 = this;
            java.util.ArrayList r6 = r6.d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x000b:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0038
            java.lang.Object r1 = r6.next()
            r2 = r1
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            float r3 = r2.x
            r4 = 0
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 < 0) goto L_0x0031
            r5 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L_0x0031
            float r2 = r2.y
            int r3 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r3 < 0) goto L_0x0031
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 > 0) goto L_0x0031
            r2 = 1
            goto L_0x0032
        L_0x0031:
            r2 = 0
        L_0x0032:
            if (r2 == 0) goto L_0x000b
            r0.add(r1)
            goto L_0x000b
        L_0x0038:
            java.util.List r6 = kotlin.collections.CollectionsKt.toList(r0)
            int r6 = r6.size()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u17.b():int");
    }

    public final float c(int i, int i2) {
        RectF rectF = this.b;
        boolean isEmpty = rectF.isEmpty();
        a aVar = this.f10610a;
        if (isEmpty) {
            kg8.o("EliminatePath", "[mapStrokeSize] drawingOutBound is empty", null);
            return (float) aVar.b;
        }
        return RangesKt.coerceAtLeast(((float) aVar.b) * RangesKt.coerceAtMost(((float) i) / rectF.width(), ((float) i2) / rectF.height()), 0.03f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u17)) {
            return false;
        }
        u17 u17 = (u17) obj;
        if (Intrinsics.areEqual(this.f10610a, u17.f10610a) && Intrinsics.areEqual(this.b, u17.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f10610a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EliminatePath(size=");
        sb.append(this.f10610a);
        sb.append(", drawingOutBound=");
        return ou8.a(sb, this.b, ')');
    }
}
