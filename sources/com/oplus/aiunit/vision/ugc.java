package com.oplus.aiunit.vision;

import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MathUtil.kt */
@SourceDebugExtension({"SMAP\nMathUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MathUtil.kt\ncom/oplus/gallery/common/MathUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,609:1\n13579#2,2:610\n13579#2,2:612\n13579#2,2:614\n13579#2,2:616\n13586#2,2:618\n13600#2,2:620\n13607#2,2:622\n13614#2,2:624\n13621#2,2:626\n*S KotlinDebug\n*F\n+ 1 MathUtil.kt\ncom/oplus/gallery/common/MathUtil\n*L\n147#1:610,2\n171#1:612,2\n190#1:614,2\n214#1:616,2\n257#1:618,2\n276#1:620,2\n295#1:622,2\n314#1:624,2\n336#1:626,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ugc {
    @JvmStatic
    public static final boolean a(float f, float f2, float f3) {
        if (Math.abs(((double) f) - ((double) f2)) <= Math.abs((double) f3)) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Comparable */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final <T extends Comparable<?>> T b(T... tArr) {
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
    public static final <T extends Comparable<?>> T c(T... tArr) {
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
}
