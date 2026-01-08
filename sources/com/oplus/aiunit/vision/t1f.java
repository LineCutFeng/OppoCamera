package com.oplus.aiunit.vision;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonPetGroupCoverUtils.kt */
@SourceDebugExtension({"SMAP\nPersonPetGroupCoverUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupCoverUtils.kt\ncom/oplus/gallery/framework/abilities/scan/personpet/PersonPetGroupCoverUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,127:1\n1855#2:128\n1856#2:130\n1855#2,2:131\n1855#2,2:135\n1855#2,2:139\n1#3:129\n13309#4,2:133\n13309#4,2:137\n*S KotlinDebug\n*F\n+ 1 PersonPetGroupCoverUtils.kt\ncom/oplus/gallery/framework/abilities/scan/personpet/PersonPetGroupCoverUtils\n*L\n44#1:128\n44#1:130\n62#1:131,2\n72#1:135,2\n99#1:139,2\n71#1:133,2\n84#1:137,2\n*E\n"})
/* loaded from: classes9.dex */
public final class t1f {
    @JvmStatic
    public static final float a(ArrayList arrayList) {
        float floatValue;
        Float f;
        int i;
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(arrayList, "peronPetInfoList");
        Iterator it = arrayList.iterator();
        int i5 = 0;
        int i6 = Integer.MAX_VALUE;
        int i7 = 0;
        int i8 = 0;
        int i9 = Integer.MAX_VALUE;
        int i10 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            p2f p2f = (p2f) it.next();
            Integer num = p2f.e;
            if (num != null) {
                i9 = Math.min(num.intValue(), i9);
            }
            Integer num2 = p2f.f;
            if (num2 != null) {
                i10 = Math.min(num2.intValue(), i10);
            }
            Integer num3 = p2f.g;
            if (num3 != null) {
                i7 = Math.max(num3.intValue(), i7);
            }
            Integer num4 = p2f.h;
            if (num4 != null) {
                i8 = Math.max(num4.intValue(), i8);
            }
        }
        int i11 = i7 - i9;
        int i12 = i8 - i10;
        int[][] iArr = new int[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            iArr[i13] = new int[i12];
        }
        for (int i14 = 0; i14 < i11; i14++) {
            int[] iArr2 = iArr[i14];
            for (int i15 = 0; i15 < i12; i15++) {
                iArr2[i15] = 0;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            p2f p2f2 = (p2f) it2.next();
            Integer num5 = p2f2.e;
            if (num5 != null) {
                i = num5.intValue();
            } else {
                i = 0;
            }
            Integer num6 = p2f2.g;
            if (num6 != null) {
                i2 = num6.intValue();
            } else {
                i2 = 0;
            }
            int i16 = i2 - i9;
            Integer num7 = p2f2.f;
            if (num7 != null) {
                i3 = num7.intValue();
            } else {
                i3 = 0;
            }
            int i17 = i3 - i10;
            Integer num8 = p2f2.h;
            if (num8 != null) {
                i4 = num8.intValue();
            } else {
                i4 = 0;
            }
            int i18 = i4 - i10;
            for (int i19 = i - i9; i19 < i16; i19++) {
                for (int i20 = i17; i20 < i18; i20++) {
                    iArr[i19][i20] = 1;
                }
            }
        }
        int i21 = 0;
        for (int i22 = 0; i22 < i11; i22++) {
            int[] iArr3 = iArr[i22];
            for (int i23 = 0; i23 < i12; i23++) {
                i21 += iArr3[i23];
            }
        }
        float f2 = (((float) i21) / ((float) (i11 * i12))) * 1.0f;
        Iterator it3 = arrayList.iterator();
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = Integer.MAX_VALUE;
        while (it3.hasNext()) {
            p2f p2f3 = (p2f) it3.next();
            Integer num9 = p2f3.j;
            if (num9 != null) {
                i26 = num9.intValue();
            }
            Integer num10 = p2f3.k;
            if (num10 != null) {
                i27 = num10.intValue();
            }
            Integer num11 = p2f3.e;
            if (num11 != null) {
                i6 = Math.min(num11.intValue(), i6);
            }
            Integer num12 = p2f3.f;
            if (num12 != null) {
                i28 = Math.min(num12.intValue(), i28);
            }
            Integer num13 = p2f3.g;
            if (num13 != null) {
                i24 = Math.max(num13.intValue(), i24);
            }
            Integer num14 = p2f3.h;
            if (num14 != null) {
                i25 = Math.max(num14.intValue(), i25);
            }
        }
        int i29 = i24 - i6;
        int i30 = i25 - i28;
        float f3 = ((float) (i24 + i6)) / 2.0f;
        float f4 = ((float) (i25 + i28)) / 2.0f;
        float max = (((float) Math.max(i29, i30)) * 1.1f) / 2.0f;
        RectF rectF = new RectF(f3 - max, f4 - max, f3 + max, f4 + max);
        float f5 = 0.0f;
        if (rectF.left < 0.0f || rectF.top < 0.0f || rectF.right > ((float) i26) || rectF.bottom > ((float) i27)) {
            i5 = -10000;
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            p2f p2f4 = (p2f) it4.next();
            String str = p2f4.d;
            if (Intrinsics.areEqual(str, "person")) {
                Float f6 = p2f4.i;
                if (f6 != null) {
                    floatValue = f6.floatValue();
                    f5 += floatValue * 1.0f;
                }
            } else if (Intrinsics.areEqual(str, "pet") && (f = p2f4.i) != null) {
                floatValue = f.floatValue();
                f5 += floatValue * 1.0f;
            }
        }
        return f5 + f2 + ((float) i5);
    }
}
