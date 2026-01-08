package com.oplus.gallery.business.renderer.olive;

import com.oplus.aiunit.vision.yod;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class f extends Lambda implements Function0<String> {
    final /* synthetic */ yod $oliveContent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(yod yod) {
        super(0);
        this.$oliveContent = yod;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getVideoPlayRange] time is error, videoStartUs=" + this.$oliveContent.u() + " videoEndUs=" + this.$oliveContent.m();
    }
}
