package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class ci4 extends Lambda implements Function1<u1, Unit> {
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ Configs.b $popoutState;

    /* compiled from: CollageViewModel.kt */
    @SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$notifyPopout$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1369:1\n1#2:1370\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1.a, Unit> {
        final /* synthetic */ int $layoutSlot;
        final /* synthetic */ Configs.b $popoutState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, Configs.b bVar) {
            super(1);
            this.$layoutSlot = i;
            this.$popoutState = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(u1.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$assetStates");
            int i = this.$layoutSlot;
            boolean z = true;
            if (i >= 0 && i < aVar.b().getCount()) {
                aVar.b().set(this.$layoutSlot, this.$popoutState);
                Configs.b bVar = this.$popoutState;
                if (!bVar.c() && !bVar.d() && !bVar.b() && !bVar.a()) {
                    z = false;
                }
                if (z) {
                    aVar.c(this.$layoutSlot);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ci4(int i, Configs.b bVar) {
        super(1);
        this.$layoutSlot = i;
        this.$popoutState = bVar;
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
        u1Var.d(new a(this.$layoutSlot, this.$popoutState));
    }
}
