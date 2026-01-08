package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedYearSlotDrawer.kt */
/* loaded from: classes10.dex */
public final class h7h extends Lambda implements Function0<Integer> {
    final /* synthetic */ k7h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h7h(k7h k7h) {
        super(0);
        this.this$0 = k7h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.this$0.o.getResources().getDimensionPixelSize(R$dimen.base_timeline_picked_year_title_layout_padding_start));
    }
}
