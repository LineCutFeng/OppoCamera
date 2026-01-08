package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wj4;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class xh4 extends Lambda implements Function1<u1, Unit> {
    final /* synthetic */ int $color;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1.d, Unit> {
        final /* synthetic */ int $color;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(1);
            this.$color = i;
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
            Lazy<wj4> lazy = wj4.d;
            dVar.c(wj4.g.d(this.$color));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xh4(int i) {
        super(1);
        this.$color = i;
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
        u1Var.e(new a(this.$color));
    }
}
