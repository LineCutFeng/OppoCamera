package com.oplus.gallery.standard_lib.codec.glide.load.resource.gif;

import android.util.Size;
import com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RotatableGifDrawable.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function0<Size> {
    final /* synthetic */ RotatableGifDrawable this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(RotatableGifDrawable rotatableGifDrawable) {
        super(0);
        this.this$0 = rotatableGifDrawable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Size invoke() {
        GifDrawable.a aVar = this.this$0.f15524a;
        Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable.GifState");
        int i = aVar.f15525a.m;
        GifDrawable.a aVar2 = this.this$0.f15524a;
        Intrinsics.checkNotNull(aVar2, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.GifDrawable.GifState");
        return new Size(i, aVar2.f15525a.n);
    }
}
