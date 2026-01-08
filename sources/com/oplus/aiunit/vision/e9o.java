package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.timelinepage.presentation.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YearMonthPresentation.kt */
/* loaded from: classes10.dex */
public final class e9o extends Lambda implements Function0<Integer> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e9o(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.this$0.o().getContext().getResources().getDimensionPixelSize(R$dimen.base_timeline_time_title_start_space_from_next_title));
    }
}
