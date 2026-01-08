package com.oplus.aiunit.vision;

import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: MatrixUtil.kt */
/* loaded from: classes11.dex */
public final class dhc extends Lambda implements Function1<Integer, CharSequence> {
    final /* synthetic */ float[] $array;
    final /* synthetic */ int $cols;
    final /* synthetic */ Function1<Float, String> $elementFormat;
    final /* synthetic */ String $elementSeparator;
    final /* synthetic */ int $rows;

    /* compiled from: MatrixUtil.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<Integer, CharSequence> {
        final /* synthetic */ float[] $array;
        final /* synthetic */ Function1<Float, String> $elementFormat;
        final /* synthetic */ int $rowIndex;
        final /* synthetic */ int $rows;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.String> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Float, String> function1, float[] fArr, int i, int i2) {
            super(1);
            this.$elementFormat = function1;
            this.$array = fArr;
            this.$rows = i;
            this.$rowIndex = i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final CharSequence invoke(int i) {
            return this.$elementFormat.invoke(Float.valueOf(this.$array[(i * this.$rows) + this.$rowIndex]));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.String> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dhc(int i, String str, Function1<? super Float, String> function1, float[] fArr, int i2) {
        super(1);
        this.$cols = i;
        this.$elementSeparator = str;
        this.$elementFormat = function1;
        this.$array = fArr;
        this.$rows = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final CharSequence invoke(int i) {
        return CollectionsKt___CollectionsKt.joinToString$default(RangesKt.until(0, this.$cols), this.$elementSeparator, null, null, 0, null, new a(this.$elementFormat, this.$array, this.$rows, i), 30, null);
    }
}
