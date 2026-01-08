package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;

/* compiled from: UIConfigUtils.kt */
@SourceDebugExtension({"SMAP\nUIConfigUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UIConfigUtils.kt\ncom/oplus/gallery/standard_lib/ui/util/UIConfigUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n223#2,2:119\n*S KotlinDebug\n*F\n+ 1 UIConfigUtils.kt\ncom/oplus/gallery/standard_lib/ui/util/UIConfigUtils\n*L\n77#1:119,2\n*E\n"})
/* loaded from: classes10.dex */
public final class w2n {

    /* compiled from: UIConfigUtils.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f11537a;
        public final int b;

        public a(int i, int i2) {
            this.f11537a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f11537a == (aVar = (a) obj).f11537a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f11537a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ListConfig(itemWidth=");
            sb.append(this.f11537a);
            sb.append(", column=");
            return kj1.a(sb, this.b, ')');
        }
    }

    @JvmStatic
    public static final a a(float f, float f2, float f3, ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        boolean z;
        Intrinsics.checkNotNullParameter(closedFloatingPointRange, "itemWidthRange");
        float f4 = (f - f2) + f3;
        Iterator<Integer> it = new IntRange((int) ((float) Math.floor((double) (f4 / (closedFloatingPointRange.getEndInclusive().floatValue() + f3)))), (int) ((float) Math.ceil((double) (f4 / (closedFloatingPointRange.getStart().floatValue() + f3))))).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            float f5 = (f4 / ((float) nextInt)) - f3;
            kg8.o("UIConfigUtils", "getItemMaxConfig: " + nextInt + ", " + f5 + ", " + closedFloatingPointRange, null);
            if (closedFloatingPointRange.contains(Float.valueOf(f5)) || f5 < closedFloatingPointRange.getStart().floatValue()) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                a aVar = new a((int) f5, nextInt);
                StringBuilder a2 = d0f.a("getItemMaxConfig() called with: screenWidth = ", f, ", edge = ", f2, ", itemGap = ");
                a2.append(f3);
                a2.append(", itemWidthRange = ");
                a2.append(closedFloatingPointRange);
                a2.append(", return: ");
                a2.append(aVar);
                kg8.e("UIConfigUtils", a2.toString(), null);
                return aVar;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @JvmStatic
    public static final float b(float f, float f2, float f3, int i, int i2) {
        if (i <= 0 || i2 > i) {
            kg8.K("UIConfigUtils", cfi.a("getRequireGridWidth: param error: colCount: ", i, ", requireColCount: ", i2), null);
            return 0.0f;
        }
        return (f3 * ((float) (i2 - 1))) + ((((f - (f2 * ((float) 2))) - (((float) (i - 1)) * f3)) / ((float) i)) * ((float) i2));
    }
}
