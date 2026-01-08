package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class k0h<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoThumbLineSection f6113a;

    public k0h(PhotoThumbLineSection photoThumbLineSection) {
        this.f6113a = photoThumbLineSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        int i = ((twc) ((Pair) obj).getSecond()).c;
        PhotoThumbLineSection photoThumbLineSection = this.f6113a;
        photoThumbLineSection.t = i;
        PhotoThumbLineSection.c0(photoThumbLineSection);
        return Unit.INSTANCE;
    }
}
