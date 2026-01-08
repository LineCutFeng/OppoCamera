package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class oqg<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackSection f8170a;

    public oqg(PhotoPlaybackSection photoPlaybackSection) {
        this.f8170a = photoPlaybackSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        qi8.b("PhotoPlaybackSection.focusSlotViewDataDiff", new nqg((jj5) obj, this.f8170a));
        return Unit.INSTANCE;
    }
}
