package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WallPaperParam.kt */
/* loaded from: classes11.dex */
public final class qnn extends Lambda implements Function0<String> {
    final /* synthetic */ rnn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qnn(rnn rnn) {
        super(0);
        this.this$0 = rnn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Wallpaper param, finish_VideoWallPaperCut:" + this.this$0.f9557a + ",video-trim-min-duration:" + this.this$0.b + ",video-trim-max-duration:" + this.this$0.c + ",video-trim-target-max-width:" + this.this$0.d + ",video-trim-target-max-frame-rate:" + this.this$0.g + ",video-trim-target-max-bit-rate:" + this.this$0.h + ",video-trim-target-container-format:" + this.this$0.i + ",video-trim-target-codec-format:" + this.this$0.j + ",video-trim-keep-hdr:" + this.this$0.k + ",video-trim-max-support-bit:" + this.this$0.l;
    }
}
