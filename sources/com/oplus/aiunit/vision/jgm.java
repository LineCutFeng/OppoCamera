package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Message;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class jgm implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimelineViewModel f5892a;

    public /* synthetic */ jgm(TimelineViewModel timelineViewModel) {
        this.f5892a = timelineViewModel;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return TimelineViewModel.f.invoke$lambda$1(this.f5892a, message);
    }
}
