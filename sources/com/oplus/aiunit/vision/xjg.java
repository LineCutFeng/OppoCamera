package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class xjg extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $region;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xjg(Rect rect) {
        super(0);
        this.$region = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifySlotPresentRegionChanged] region=" + this.$region;
    }
}
