package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.business.trim.OperatorType;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class er6 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ITimeline f3812a;

    public /* synthetic */ er6(ITimeline iTimeline) {
        this.f3812a = iTimeline;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((i9a) obj).a(this.f3812a, OperatorType.SORT);
    }
}
