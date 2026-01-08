package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class xjm extends Lambda implements Function0<String> {
    final /* synthetic */ int $firstVideoFps;
    final /* synthetic */ Integer $nearestFps;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xjm(int i, Integer num) {
        super(0);
        this.$firstVideoFps = i;
        this.$nearestFps = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refreshDoneButtonClickable, fps changed. firstVideoFps:" + this.$firstVideoFps + ", nearestFps:" + this.$nearestFps;
    }
}
