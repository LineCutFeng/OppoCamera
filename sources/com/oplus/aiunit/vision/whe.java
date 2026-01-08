package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.analytics.AnalyticsCollector;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.util.ListenerSet;
import com.oplus.tbl.exoplayer2.util.MutableFlags;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class whe implements bkl, ListenerSet.IterationFinishedEvent {
    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        cqe cqe = yhe.f12559a;
        return "onResume...";
    }

    @Override // com.oplus.tbl.exoplayer2.util.ListenerSet.IterationFinishedEvent
    public final void invoke(Object obj, MutableFlags mutableFlags) {
        AnalyticsCollector.lambda$new$0((AnalyticsListener) obj, (AnalyticsListener.Events) mutableFlags);
    }
}
