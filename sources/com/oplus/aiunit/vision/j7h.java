package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedYearSlotDrawer.kt */
/* loaded from: classes10.dex */
public final class j7h extends Lambda implements Function0<Float> {
    final /* synthetic */ k7h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j7h(k7h k7h) {
        super(0);
        this.this$0 = k7h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        return Float.valueOf(this.this$0.o.getResources().getDimension(R$dimen.base_timeline_picked_year_title_text_size));
    }
}
