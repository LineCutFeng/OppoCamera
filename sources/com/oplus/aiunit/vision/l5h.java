package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.timelinepage.presentation.PickedDayPresentation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedDayPresentation.kt */
/* loaded from: classes10.dex */
public final class l5h extends Lambda implements Function0<Integer> {
    final /* synthetic */ PickedDayPresentation this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l5h(PickedDayPresentation pickedDayPresentation) {
        super(0);
        this.this$0 = pickedDayPresentation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.this$0.o().getContext().getResources().getDimensionPixelSize(R$dimen.base_picked_day_max_space_from_next_title));
    }
}
