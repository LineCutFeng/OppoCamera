package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedYearPresentation.kt */
/* loaded from: classes10.dex */
public final class b7h extends Lambda implements Function0<Integer> {
    final /* synthetic */ z6h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b7h(z6h z6h) {
        super(0);
        this.this$0 = z6h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.this$0.o().getContext().getResources().getDimensionPixelSize(R$dimen.base_year_switch_animation_distance));
    }
}
