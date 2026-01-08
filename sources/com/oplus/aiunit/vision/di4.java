package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class di4 extends Lambda implements Function1<u1, Unit> {
    final /* synthetic */ Configs.PresentationView $view;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1.g, Unit> {
        final /* synthetic */ Configs.PresentationView $view;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Configs.PresentationView presentationView) {
            super(1);
            this.$view = presentationView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1.g gVar) {
            invoke(gVar);
            return Unit.INSTANCE;
        }

        public final void invoke(u1.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "$this$solutions");
            gVar.c(this.$view);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public di4(Configs.PresentationView presentationView) {
        super(1);
        this.$view = presentationView;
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
        u1Var.c(new a(this.$view));
    }
}
