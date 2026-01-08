package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class yjm extends Lambda implements Function0<String> {
    final /* synthetic */ egn $firstVideoSpecInfo;
    final /* synthetic */ Size $videoSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yjm(egn egn, Size size) {
        super(0);
        this.$firstVideoSpecInfo = egn;
        this.$videoSize = size;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refreshDoneButtonClickable, resolutionSize changed. firstVideoSpecInfo size: " + this.$firstVideoSpecInfo.e + 'x' + this.$firstVideoSpecInfo.f + ", source file size: " + this.$firstVideoSpecInfo.h + 'x' + this.$firstVideoSpecInfo.i + "videoSize: " + this.$videoSize.getWidth() + 'x' + this.$videoSize.getHeight();
    }
}
