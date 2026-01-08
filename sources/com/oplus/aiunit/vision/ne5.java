package com.oplus.aiunit.vision;

import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailInfoViewWrapper.kt */
/* loaded from: classes9.dex */
public final class ne5 extends Lambda implements Function0<String> {
    final /* synthetic */ ae5 $this_run;
    final /* synthetic */ ky0 $transition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ne5(ae5 ae5, ky0 ky0) {
        super(0);
        this.$this_run = ae5;
        this.$transition = ky0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "no find frame transition info currentState:" + this.$this_run.h + ",targetState:" + this.$this_run.i + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$this_run.h + " -> " + this.$transition;
    }
}
