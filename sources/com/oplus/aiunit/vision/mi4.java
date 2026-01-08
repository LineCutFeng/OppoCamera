package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.components.PlaybackOrder;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class mi4 extends Lambda implements Function1<u1, Unit> {
    final /* synthetic */ PlaybackOrder $order;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1.e, Unit> {
        final /* synthetic */ PlaybackOrder $order;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PlaybackOrder playbackOrder) {
            super(1);
            this.$order = playbackOrder;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1.e eVar) {
            invoke(eVar);
            return Unit.INSTANCE;
        }

        public final void invoke(u1.e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "$this$playback");
            eVar.b(this.$order);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mi4(PlaybackOrder playbackOrder) {
        super(1);
        this.$order = playbackOrder;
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
        u1Var.b(new a(this.$order));
    }
}
