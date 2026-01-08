package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.u1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class ai4 extends Lambda implements Function1<u1, Unit> {
    final /* synthetic */ float $spacing;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1.d, Unit> {
        final /* synthetic */ float $spacing;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f) {
            super(1);
            this.$spacing = f;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1.d dVar) {
            invoke(dVar);
            return Unit.INSTANCE;
        }

        public final void invoke(u1.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "$this$layout");
            dVar.a(RangesKt.coerceIn(this.$spacing, 0.0f, 1.0f));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ai4(float f) {
        super(1);
        this.$spacing = f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(u1 u1Var) {
        invoke(u1Var);
        return Unit.INSTANCE;
    }

    public final void invoke(u1 u1Var) {
        Intrinsics.checkNotNullParameter(u1Var, "$this$config");
        u1Var.e(new a(this.$spacing));
    }
}
