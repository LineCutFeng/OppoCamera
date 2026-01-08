package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: MathUtil.kt */
@SourceDebugExtension({"SMAP\nMathUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MathUtil.kt\ncom/oplus/gallery/foundation/util/math/MathUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1089:1\n13309#2,2:1090\n13309#2,2:1092\n13309#2,2:1094\n13309#2,2:1096\n13316#2,2:1098\n13330#2,2:1100\n13337#2,2:1102\n13344#2,2:1104\n13351#2,2:1106\n13424#2,3:1108\n*S KotlinDebug\n*F\n+ 1 MathUtil.kt\ncom/oplus/gallery/foundation/util/math/MathUtil\n*L\n206#1:1090,2\n230#1:1092,2\n249#1:1094,2\n273#1:1096,2\n316#1:1098,2\n335#1:1100,2\n354#1:1102,2\n373#1:1104,2\n395#1:1106,2\n962#1:1108,3\n*E\n"})
/* loaded from: classes9.dex */
public final class tgc {

    /* compiled from: MathUtil.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Double.toScale, fail: " + this.$it;
        }
    }

    /* compiled from: MathUtil.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Float.toScale, fail: " + this.$it;
        }
    }

    @JvmStatic
    public static final int a(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        Intrinsics.checkNotNullParameter(number, "<this>");
        double d = (double) 2;
        return ((int) (((d / d) + number.doubleValue()) / d)) * 2;
    }

    @JvmStatic
    public static final int b(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        Intrinsics.checkNotNullParameter(number, "<this>");
        double d = (double) 4;
        return ((int) (((d / ((double) 2)) + number.doubleValue()) / d)) * 4;
    }

    @JvmStatic
    public static final boolean c(float f, float f2, float f3) {
        if (Math.abs(f - f2) < f3) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean d(float[] fArr, float[] fArr2) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        Intrinsics.checkNotNullParameter(fArr2, "b");
        if (fArr == fArr2) {
            return true;
        }
        if (fArr.length != fArr2.length) {
            return false;
        }
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            if (!c(fArr[i], fArr2[i2], 1.0E-4f)) {
                return false;
            }
            i++;
            i2 = i3;
        }
        return true;
    }

    @JvmStatic
    public static final int e(Number number, int i) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        double d = (double) i;
        return ((int) (((d - ((double) 1)) + number.doubleValue()) / d)) * i;
    }

    @JvmStatic
    public static final <T extends Comparable<?>> T f(T t, T t2, T t3) {
        Intrinsics.checkNotNullParameter(t, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(t2, PluginConfig.XML_ATTR_MIN);
        Intrinsics.checkNotNullParameter(t3, PluginConfig.XML_ATTR_MAX);
        if ((t instanceof Float) && Float.isNaN(((Number) t).floatValue())) {
            return t;
        }
        if ((t instanceof Double) && Double.isNaN(((Number) t).doubleValue())) {
            return t;
        }
        if (ComparisonsKt.compareValues(t, t2) < 0) {
            return t2;
        }
        if (ComparisonsKt.compareValues(t, t3) > 0) {
            return t3;
        }
        return t;
    }

    @JvmStatic
    public static final Comparable g(Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(num, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(num2, PluginConfig.XML_ATTR_MIN);
        if ((num instanceof Float) && Float.isNaN(num.floatValue())) {
            return num;
        }
        if ((!(num instanceof Double) || !Double.isNaN(num.doubleValue())) && ComparisonsKt.compareValues(num, num2) < 0) {
            return num2;
        }
        return num;
    }

    @JvmStatic
    public static final ArrayList h(long j, long j2) {
        ArrayList arrayList = new ArrayList();
        if (j2 <= 1) {
            return arrayList;
        }
        long j3 = j2 - 1;
        for (long j4 = 0; j4 < j2; j4++) {
            arrayList.add(Long.valueOf(MathKt.roundToLong((((double) j4) / ((double) j3)) * ((double) j))));
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean i(double d, double d2, double d3) {
        if (Math.abs(d - d2) <= Math.abs(d3)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean j(float f, float f2, float f3) {
        return i((double) f, (double) f2, (double) f3);
    }

    @JvmStatic
    public static final int l(Number number, int i) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return ((int) (number.doubleValue() / ((double) i))) * i;
    }

    @JvmStatic
    public static final int m(int i) {
        return l(Integer.valueOf(i), 4);
    }

    @JvmStatic
    public static final int n(int i) {
        return e(Integer.valueOf(i), 4);
    }

    @JvmStatic
    public static final boolean o(int i) {
        if ((i & 3) == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean p(float f) {
        if (f < 0.99f) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean q(float f) {
        boolean z;
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        float abs = Math.abs(f % ((float) 90));
        if (c(abs, 0.0f, 0.001f) || c(abs, 90.0f, 0.001f)) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Comparable */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final <T extends Comparable<?>> T r(T... tArr) {
        Intrinsics.checkNotNullParameter(tArr, "values");
        Object first = ArraysKt.first(tArr);
        for (T t : tArr) {
            if ((!(t instanceof Float) || !Float.isNaN(((Number) t).floatValue())) && (!(t instanceof Double) || !Double.isNaN(((Number) t).doubleValue()))) {
                Comparable comparable = (Comparable) first;
                if (ComparisonsKt.compareValues(t, comparable) <= 0) {
                    t = comparable;
                }
                first = t;
            }
        }
        return (T) ((Comparable) first);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Comparable */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final <T extends Comparable<?>> T s(T... tArr) {
        Intrinsics.checkNotNullParameter(tArr, "values");
        Object first = ArraysKt.first(tArr);
        for (T t : tArr) {
            if ((!(t instanceof Float) || !Float.isNaN(((Number) t).floatValue())) && (!(t instanceof Double) || !Double.isNaN(((Number) t).doubleValue()))) {
                Comparable comparable = (Comparable) first;
                if (ComparisonsKt.compareValues(t, comparable) >= 0) {
                    t = comparable;
                }
                first = t;
            }
        }
        return (T) ((Comparable) first);
    }

    @JvmStatic
    public static final float t(float f, float f2, float f3) {
        float floatValue = ((Number) f(Float.valueOf(f3), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        return (f2 * floatValue) + ((1.0f - floatValue) * f);
    }

    @JvmStatic
    public static final float u(float f, int i, int i2) {
        float floatValue = ((Number) f(Float.valueOf(f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
        return (((float) i2) * floatValue) + ((1.0f - floatValue) * ((float) i));
    }

    @JvmStatic
    public static final void v(Rect rect, Rect rect2, float f, Rect rect3) {
        Intrinsics.checkNotNullParameter(rect, "start");
        Intrinsics.checkNotNullParameter(rect2, "end");
        Intrinsics.checkNotNullParameter(rect3, "out");
        rect3.left = x(u(f, rect.left, rect2.left));
        rect3.top = x(u(f, rect.top, rect2.top));
        rect3.right = x(u(f, rect.right, rect2.right));
        rect3.bottom = x(u(f, rect.bottom, rect2.bottom));
    }

    @JvmStatic
    public static final int w(int i) {
        boolean z;
        if (i <= 0 || i > 1073741824) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            int i2 = i - 1;
            int i3 = i2 | (i2 >> 16);
            int i4 = i3 | (i3 >> 8);
            int i5 = i4 | (i4 >> 4);
            int i6 = i5 | (i5 >> 2);
            return (i6 | (i6 >> 1)) + 1;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @JvmStatic
    public static final int x(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        kg8.G(3, "MathUtil", "roundToInt is isNaN so return 0");
        return 0;
    }

    @JvmStatic
    public static final double y(double d, int i, RoundingMode roundingMode) {
        Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
        try {
            Result.Companion companion = Result.Companion;
            return new BigDecimal(String.valueOf(d)).setScale(i, roundingMode).doubleValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.H("MathUtil", 3, new a(c));
            }
            return d;
        }
    }

    @JvmStatic
    public static final float z(float f, int i, RoundingMode roundingMode) {
        Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
        try {
            Result.Companion companion = Result.Companion;
            return new BigDecimal(String.valueOf(f)).setScale(i, roundingMode).floatValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.H("MathUtil", 3, new b(c));
            }
            return f;
        }
    }
}
