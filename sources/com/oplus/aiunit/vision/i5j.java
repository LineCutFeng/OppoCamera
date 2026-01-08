package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.RotatableGifDrawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RotatableGifDrawable.kt */
/* loaded from: classes10.dex */
public final class i5j extends Lambda implements Function0<RectF> {
    final /* synthetic */ RotatableGifDrawable this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i5j(RotatableGifDrawable rotatableGifDrawable) {
        super(0);
        this.this$0 = rotatableGifDrawable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RectF invoke() {
        return new RectF(this.this$0.getBounds());
    }
}
