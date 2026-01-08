package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.u1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class gi4 extends Lambda implements Function1<u1, Unit> {
    final /* synthetic */ tii $previewArea;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1.f, Unit> {
        final /* synthetic */ tii $previewArea;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tii tii) {
            super(1);
            this.$previewArea = tii;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1.f fVar) {
            invoke(fVar);
            return Unit.INSTANCE;
        }

        public final void invoke(u1.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "$this$preview");
            fVar.e(this.$previewArea.k());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gi4(tii tii) {
        super(1);
        this.$previewArea = tii;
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
        u1Var.h(new a(this.$previewArea));
    }
}
