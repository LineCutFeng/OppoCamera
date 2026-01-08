package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class bwg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Drawable $drawable;
    final /* synthetic */ Ref.BooleanRef $isReleased;
    final /* synthetic */ vvg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bwg(Ref.BooleanRef booleanRef, Drawable drawable, vvg vvg) {
        super(1);
        this.$isReleased = booleanRef;
        this.$drawable = drawable;
        this.this$0 = vvg;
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
                d9m o = this.this$0.b.E().o();
                Intrinsics.checkNotNull(c7m, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                o.e((t0h) c7m);
            } else if (drawable instanceof yod) {
                Drawable drawable2 = ((yod) drawable).f12644a;
                if (drawable2 instanceof e9m) {
                    c7m c7m2 = ((e9m) drawable2).w;
                    d9m o2 = this.this$0.b.E().o();
                    Intrinsics.checkNotNull(c7m2, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                    o2.e((t0h) c7m2);
                }
            }
        }
    }
}
