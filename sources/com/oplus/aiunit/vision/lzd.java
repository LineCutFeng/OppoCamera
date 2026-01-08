package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsTimeline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveEditorImpl.kt */
/* loaded from: classes10.dex */
public final class lzd extends Lambda implements Function0<String> {
    final /* synthetic */ NvsTimeline $nvsTimeline;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lzd(NvsTimeline nvsTimeline) {
        super(0);
        this.$nvsTimeline = nvsTimeline;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "dumpTimeline, " + this.$nvsTimeline.getVideoRes().imageWidth + 'x' + this.$nvsTimeline.getVideoRes().imageHeight;
    }
}
