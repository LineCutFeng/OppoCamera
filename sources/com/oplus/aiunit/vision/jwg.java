package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class jwg extends Lambda implements Function1<kbf, Unit> {
    final /* synthetic */ boolean $isVideo;
    final /* synthetic */ d $this_setupPhotoCastingOverlay;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ d $this_setupPhotoCastingOverlay;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar) {
            super(0);
            this.$this_setupPhotoCastingOverlay = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$this_setupPhotoCastingOverlay.b);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jwg(boolean z, vvg vvg, d dVar) {
        super(1);
        this.$isVideo = z;
        this.this$0 = vvg;
        this.$this_setupPhotoCastingOverlay = dVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(kbf kbf) {
        invoke(kbf);
        return Unit.INSTANCE;
    }

    public final void invoke(kbf kbf) {
        Intrinsics.checkNotNullParameter(kbf, "overlay");
        kbf.h = new a(this.$this_setupPhotoCastingOverlay);
        boolean z = this.$isVideo;
        kbf.i = z;
        kbf.a(z && this.this$0.b.P().h().m(this.$this_setupPhotoCastingOverlay.b));
    }
}
