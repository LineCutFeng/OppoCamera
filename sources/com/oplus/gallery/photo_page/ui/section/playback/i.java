package com.oplus.gallery.photo_page.ui.section.playback;

import com.oplus.aiunit.vision.twc;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class i<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackSection f14466a;

    public i(PhotoPlaybackSection photoPlaybackSection) {
        this.f14466a = photoPlaybackSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Pair pair = (Pair) obj;
        PhotoPlaybackSection photoPlaybackSection = this.f14466a;
        PhotoPlaybackSection.b bVar = photoPlaybackSection.d;
        if (bVar != null) {
            bVar.d(((twc) pair.getSecond()).c);
        }
        photoPlaybackSection.n0();
        return Unit.INSTANCE;
    }
}
