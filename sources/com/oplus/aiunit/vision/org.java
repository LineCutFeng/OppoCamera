package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class org extends Lambda implements Function0<String> {
    final /* synthetic */ int $extra;
    final /* synthetic */ int $what;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public org(int i, int i2) {
        super(0);
        this.$what = i;
        this.$extra = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[playerTblErrorReason], current error code is:[");
        sb.append(this.$what);
        sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        return kj1.a(sb, this.$extra, ']');
    }
}
