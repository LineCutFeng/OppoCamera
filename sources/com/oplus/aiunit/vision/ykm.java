package com.oplus.aiunit.vision;

import com.heytap.trace.TraceSegment;
import java.util.ArrayList;

/* compiled from: TraceUploadManager.kt */
/* loaded from: classes6.dex */
public final class ykm implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zkm f12592a;
    public final /* synthetic */ TraceSegment b;

    public ykm(zkm zkm, TraceSegment traceSegment) {
        this.f12592a = zkm;
        this.b = traceSegment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12592a.b(this.b, new ArrayList());
    }
}
