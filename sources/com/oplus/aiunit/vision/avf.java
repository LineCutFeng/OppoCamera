package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoGoogleLensSection.kt */
/* loaded from: classes9.dex */
public final class avf<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoGoogleLensSection f2110a;

    public avf(PhotoGoogleLensSection photoGoogleLensSection) {
        this.f2110a = photoGoogleLensSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        zrf zrf = (zrf) obj;
        this.f2110a.b0();
        return Unit.INSTANCE;
    }
}
