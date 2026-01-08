package com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy;

import com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: ScrollablePresentationTransformStrategy.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function4<Float, Float, Float, Float, Float> {
    final /* synthetic */ float $scaledLimitation;
    final /* synthetic */ a this$0;

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13819a;

        static {
            int[] iArr = new int[PresentationTransformStrategy.ScrollDirection.values().length];
            try {
                iArr[PresentationTransformStrategy.ScrollDirection.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PresentationTransformStrategy.ScrollDirection.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13819a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, float f) {
        super(4);
        this.this$0 = aVar;
        this.$scaledLimitation = f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Float invoke(Float f, Float f2, Float f3, Float f4) {
        return invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue());
    }

    public final Float invoke(float f, float f2, float f3, float f4) {
        float f5;
        int i = a.f13819a[this.this$0.e.d.ordinal()];
        if (i == 1) {
            float f6 = this.$scaledLimitation;
            f5 = RangesKt.coerceAtMost(((-(f3 - f)) + this.this$0.e.f.d) - f6, f6);
        } else if (i == 2) {
            float f7 = this.$scaledLimitation;
            f5 = RangesKt.coerceAtMost(((-(f4 - f2)) + this.this$0.e.f.e) - f7, f7);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Float.valueOf(f5);
    }
}
