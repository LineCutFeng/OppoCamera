package com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy;

import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.red;
import com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy;
import com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScrollablePresentationTransformStrategy.kt */
/* loaded from: classes8.dex */
public final class h extends Lambda implements Function4<Float, Float, Float, Float, Unit> {
    final /* synthetic */ g38 $operating;
    final /* synthetic */ a this$0;

    /* compiled from: ScrollablePresentationTransformStrategy.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13821a;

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
            f13821a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(a aVar, g38 g38) {
        super(4);
        this.this$0 = aVar;
        this.$operating = g38;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3, Float f4) {
        invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        a aVar = this.this$0;
        int i = a.f13821a[aVar.e.d.ordinal()];
        a.b bVar = aVar.e;
        if (i == 1) {
            float L1 = bVar.h.L1();
            f5 = bVar.i.L1();
            f6 = f4 - f2;
            f7 = L1;
        } else if (i == 2) {
            f7 = bVar.h.m2();
            f5 = bVar.i.m2();
            f6 = f3 - f;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        float f8 = (((f5 - f7) / 2.0f) + f7) / f6;
        g38 g38 = this.$operating;
        red red = this.this$0.e.f;
        g38.q1(f8, f8, red.d / 2.0f, red.e / 2.0f);
        g38.e3(this.$operating, this.this$0.h);
        this.this$0.m(this.$operating);
    }
}
