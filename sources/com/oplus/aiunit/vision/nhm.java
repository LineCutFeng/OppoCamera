package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorRes;
import com.oplus.gallery.basebiz.R$color;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintBlurDrawableElement.kt */
/* loaded from: classes8.dex */
public final class nhm extends ohm {
    public final int o;
    public final Lazy p;

    public /* synthetic */ nhm(Context context, Drawable drawable, wj5 wj5) {
        this(context, drawable, wj5, R$color.base_blur_button_color);
    }

    @Override // com.oplus.aiunit.vision.ohm, com.oplus.aiunit.vision.bz1
    public final int h() {
        return ((Number) this.p.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final int i() {
        return this.o;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nhm(Context context, Drawable drawable, wj5 wj5, @ColorRes int i) {
        super(drawable, (gja) wj5, false, 12);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(wj5, "changer");
        this.o = context.getColor(!nj1.b() ? R$color.base_blur_disable_button_color : i);
        this.p = LazyKt.lazy(new mhm(context));
    }
}
