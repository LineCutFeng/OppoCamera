package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.y61;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class wh4 extends Lambda implements Function1<u1, Unit> {
    final /* synthetic */ y61.a $aspectRatio;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1.g, Unit> {
        final /* synthetic */ y61.a $aspectRatio;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(y61.a aVar) {
            super(1);
            this.$aspectRatio = aVar;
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
            gVar.a(this.$aspectRatio);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wh4(y61.a aVar) {
        super(1);
        this.$aspectRatio = aVar;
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
        u1Var.c(new a(this.$aspectRatio));
    }
}
