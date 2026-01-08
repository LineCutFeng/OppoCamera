package com.oplus.gallery.business_lib.timeline.view;

import com.oplus.aiunit.vision.bq4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelinePinchController.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function0<Boolean> {
    public static final e INSTANCE = new e();

    public e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_timeline_page_multi_view_switch", false, 6));
    }
}
