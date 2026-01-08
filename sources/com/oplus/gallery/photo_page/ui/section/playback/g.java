package com.oplus.gallery.photo_page.ui.section.playback;

import com.oplus.aiunit.vision.klg;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class g<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackSection f14465a;

    public g(PhotoPlaybackSection photoPlaybackSection) {
        this.f14465a = photoPlaybackSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        klg klg = (klg) obj;
        PhotoPlaybackSection photoPlaybackSection = this.f14465a;
        PhotoPlaybackSection.b bVar = photoPlaybackSection.d;
        if (bVar != null) {
            bVar.b(klg);
        }
        photoPlaybackSection.n0();
        return Unit.INSTANCE;
    }
}
