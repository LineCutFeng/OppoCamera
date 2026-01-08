package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.playback.FrameType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class o04 extends Lambda implements Function0<String> {
    final /* synthetic */ zri $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o04(zri zri) {
        super(0);
        this.$it = zri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        zri zri = this.$it;
        Intrinsics.checkNotNullParameter(zri, "<this>");
        int i = zri.t.getInt("frame_type");
        FrameType.Companion.getClass();
        FrameType frameType = FrameType.IMAGE;
        if (i != frameType.ordinal()) {
            FrameType frameType2 = FrameType.VIDEO;
            if (i == frameType2.ordinal()) {
                frameType = frameType2;
            }
        }
        return "[enqueueFrame]  Unsupported frame type " + frameType;
    }
}
