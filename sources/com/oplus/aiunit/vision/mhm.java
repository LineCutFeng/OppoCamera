package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$color;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TintBlurDrawableElement.kt */
/* loaded from: classes8.dex */
public final class mhm extends Lambda implements Function0<Integer> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mhm(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.$context.getColor(R$color.base_button_color_not_immersive));
    }
}
