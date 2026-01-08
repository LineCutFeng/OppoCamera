package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final class xu6 extends Lambda implements Function0<String> {
    final /* synthetic */ ITimeline $transformTimeline;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xu6(ITimeline iTimeline) {
        super(0);
        this.$transformTimeline = iTimeline;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[changeToTransformTimelineIfNeed] change clipOnlyTimeline size failed, newSize=" + this.$transformTimeline;
    }
}
