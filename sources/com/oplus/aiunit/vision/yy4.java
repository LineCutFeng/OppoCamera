package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CropRectSet.kt */
@SourceDebugExtension({"SMAP\nCropRectSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CropRectSet.kt\ncom/oplus/gallery/foundation/ui/autocrop/CropRectSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n288#2,2:235\n*S KotlinDebug\n*F\n+ 1 CropRectSet.kt\ncom/oplus/gallery/foundation/ui/autocrop/CropRectSet\n*L\n43#1:235,2\n*E\n"})
/* loaded from: classes9.dex */
public final class yy4 {

    /* renamed from: a  reason: collision with root package name */
    public final List<wy4> f12764a;

    /* compiled from: CropRectSet.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static LinkedHashMap a(String str) {
            if (str == null) {
                return new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            yy4 b = b(str);
            CropRatio[] values = CropRatio.values();
            for (CropRatio cropRatio : values) {
                for (wy4 wy4 : b.f12764a) {
                    if (Intrinsics.areEqual(cropRatio.getTypeName(), wy4.f11904a)) {
                        linkedHashMap.put(cropRatio, wy4);
                    }
                }
            }
            return linkedHashMap;
        }

        /* JADX WARNING: Removed duplicated region for block: B:21:0x00a7 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0015 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static com.oplus.aiunit.vision.yy4 b(java.lang.String r14) {
            /*
                java.lang.String r0 = "str"
                java.util.ArrayList r1 = com.oplus.aiunit.vision.vk4.b(r14, r0)
                java.lang.String r2 = "-"
                java.lang.String[] r2 = new java.lang.String[]{r2}
                java.util.List r14 = kotlin.text.StringsKt.G(r14, r2)
                java.util.Iterator r14 = r14.iterator()
            L_0x0015:
                boolean r2 = r14.hasNext()
                if (r2 == 0) goto L_0x00ac
                java.lang.Object r2 = r14.next()
                java.lang.String r2 = (java.lang.String) r2
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                java.lang.String r3 = ":"
                java.lang.String[] r3 = new java.lang.String[]{r3}
                java.util.List r2 = kotlin.text.StringsKt.G(r2, r3)
                int r3 = r2.size()
                r4 = 1
                int r3 = r3 - r4
                r5 = 6
                if (r3 >= r5) goto L_0x0038
                goto L_0x00a4
            L_0x0038:
                com.oplus.aiunit.vision.wy4 r3 = new com.oplus.aiunit.vision.wy4
                r6 = 0
                java.lang.Object r7 = r2.get(r6)
                java.lang.String r7 = (java.lang.String) r7
                android.graphics.Rect r8 = new android.graphics.Rect
                java.lang.Object r9 = r2.get(r4)
                java.lang.String r9 = (java.lang.String) r9
                int r9 = java.lang.Integer.parseInt(r9)
                r10 = 2
                java.lang.Object r10 = r2.get(r10)
                java.lang.String r10 = (java.lang.String) r10
                int r10 = java.lang.Integer.parseInt(r10)
                r11 = 3
                java.lang.Object r12 = r2.get(r11)
                java.lang.String r12 = (java.lang.String) r12
                int r12 = java.lang.Integer.parseInt(r12)
                r13 = 4
                java.lang.Object r13 = r2.get(r13)
                java.lang.String r13 = (java.lang.String) r13
                int r13 = java.lang.Integer.parseInt(r13)
                r8.<init>(r9, r10, r12, r13)
                r9 = 5
                java.lang.Object r9 = r2.get(r9)
                java.lang.String r9 = (java.lang.String) r9
                int r9 = java.lang.Integer.parseInt(r9)
                java.lang.Object r2 = r2.get(r5)
                java.lang.String r2 = (java.lang.String) r2
                int r2 = java.lang.Integer.parseInt(r2)
                r3.<init>(r9, r8, r7, r2)
                int r2 = r3.c
                if (r2 <= 0) goto L_0x009b
                int r2 = r3.d
                if (r2 <= 0) goto L_0x009b
                android.graphics.Rect r2 = r3.b
                boolean r2 = r2.isEmpty()
                if (r2 == 0) goto L_0x009a
                goto L_0x009b
            L_0x009a:
                r4 = r6
            L_0x009b:
                if (r4 == 0) goto L_0x00a5
                java.lang.String r2 = "CropRect"
                com.oplus.aiunit.vision.ty4 r3 = com.oplus.aiunit.vision.ty4.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r2, r11, r3)
            L_0x00a4:
                r3 = 0
            L_0x00a5:
                if (r3 == 0) goto L_0x0015
                r1.add(r3)
                goto L_0x0015
            L_0x00ac:
                com.oplus.aiunit.vision.yy4 r14 = new com.oplus.aiunit.vision.yy4
                r14.<init>(r1)
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yy4.a.b(java.lang.String):com.oplus.aiunit.vision.yy4");
        }
    }

    public yy4(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "cropRectList");
        this.f12764a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof yy4) && Intrinsics.areEqual(this.f12764a, ((yy4) obj).f12764a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12764a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        List<wy4> list = this.f12764a;
        int i = 0;
        for (wy4 wy4 : list) {
            int i2 = i + 1;
            sb.append(wy4.toString());
            if (i < list.size() - 1) {
                sb.append("-");
            }
            i = i2;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
