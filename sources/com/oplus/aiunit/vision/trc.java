package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.meicam.sdk.NvsVideoFrameRetriever;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoThumbnailDecoder.kt */
/* loaded from: classes10.dex */
public final class trc extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ int $inputHeight;
    final /* synthetic */ long $timeUs;
    final /* synthetic */ qrc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public trc(qrc qrc, long j, int i) {
        super(0);
        this.this$0 = qrc;
        this.$timeUs = j;
        this.$inputHeight = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        NvsVideoFrameRetriever nvsVideoFrameRetriever = this.this$0.b;
        if (nvsVideoFrameRetriever != null) {
            return nvsVideoFrameRetriever.getFrameAtTimeWithCustomVideoFrameHeight(this.$timeUs, this.$inputHeight);
        }
        return null;
    }
}
