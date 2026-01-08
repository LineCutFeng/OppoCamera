package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MosaicEffector.kt */
/* loaded from: classes10.dex */
public final class r4d extends Lambda implements Function1<d4a, Unit> {
    final /* synthetic */ Function1<mp6, Unit> $onResult;
    final /* synthetic */ com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a this$0;

    /* compiled from: MosaicEffector.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ Function1<mp6, Unit> $onResult;
        final /* synthetic */ com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.mp6, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a aVar, Function1<? super mp6, Unit> function1) {
            super(1);
            this.this$0 = aVar;
            this.$onResult = function1;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(Function1 function1, mp6 mp6) {
            Intrinsics.checkNotNullParameter(function1, "$onResult");
            Intrinsics.checkNotNullParameter(mp6, "$result");
            function1.invoke(mp6);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "result");
            com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a aVar = this.this$0;
            ntg ntg = new ntg(1, this.$onResult, mp6);
            aVar.getClass();
            if (s6o.j()) {
                ntg.run();
            } else {
                Job unused = BuildersKt__Builders_commonKt.launch$default(aVar, Dispatchers.getMain(), null, new t4d(ntg, null), 2, null);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.mp6, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r4d(com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a aVar, Function1<? super mp6, Unit> function1) {
        super(1);
        this.this$0 = aVar;
        this.$onResult = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
        invoke(d4a);
        return Unit.INSTANCE;
    }

    public final void invoke(d4a d4a) {
        if (d4a != null) {
            d4a.g(new a(this.this$0, this.$onResult));
        }
    }
}
