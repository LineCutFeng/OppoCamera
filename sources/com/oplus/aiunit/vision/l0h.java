package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class l0h<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoThumbLineSection f6570a;

    public l0h(PhotoThumbLineSection photoThumbLineSection) {
        this.f6570a = photoThumbLineSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Number) obj).intValue();
        PhotoThumbLineSection.c0(this.f6570a);
        return Unit.INSTANCE;
    }
}
