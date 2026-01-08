package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class uqg<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackSection f10940a;

    public uqg(PhotoPlaybackSection photoPlaybackSection) {
        this.f10940a = photoPlaybackSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).booleanValue();
        int i = PhotoPlaybackSection.B;
        this.f10940a.p0();
        return Unit.INSTANCE;
    }
}
