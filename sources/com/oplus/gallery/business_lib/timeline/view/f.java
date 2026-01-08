package com.oplus.gallery.business_lib.timeline.view;

import android.content.Context;
import com.oplus.gallery.basebiz.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelinePinchController.kt */
/* loaded from: classes8.dex */
public final class f extends Lambda implements Function0<Integer> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_timeline_pinch_update_distance_threshold));
    }
}
