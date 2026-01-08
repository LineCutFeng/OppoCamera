package com.oplus.gallery.photo_page.ui.section.photomenu;

import com.oplus.aiunit.vision.twc;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class b<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoMenuSection f14436a;

    public b(PhotoMenuSection photoMenuSection) {
        this.f14436a = photoMenuSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        twc twc = (twc) obj;
        this.f14436a.q0("page_theme", true, null);
        return Unit.INSTANCE;
    }
}
