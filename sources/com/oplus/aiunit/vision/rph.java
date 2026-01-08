package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PresentationPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class rph extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Drawable $drawable;
    final /* synthetic */ Ref.BooleanRef $isReleased;
    final /* synthetic */ qph this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rph(Ref.BooleanRef booleanRef, Drawable drawable, qph qph) {
        super(1);
        this.$isReleased = booleanRef;
        this.$drawable = drawable;
        this.this$0 = qph;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (z) {
            this.$isReleased.element = true;
            Drawable drawable = this.$drawable;
            if (drawable instanceof e9m) {
                c7m c7m = ((e9m) drawable).w;
                d9m d9m = this.this$0.f9098a.V().j;
                Intrinsics.checkNotNull(c7m, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                d9m.e((t0h) c7m);
            }
        }
    }
}
