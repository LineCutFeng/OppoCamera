package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class qif<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoContainerSection f9005a;

    public qif(PhotoContainerSection photoContainerSection) {
        this.f9005a = photoContainerSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).booleanValue();
        PhotoContainerSection.h0(this.f9005a);
        return Unit.INSTANCE;
    }
}
