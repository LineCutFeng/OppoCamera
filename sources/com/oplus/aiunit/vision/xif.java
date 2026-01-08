package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class xif<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoContainerSection f12136a;

    public xif(PhotoContainerSection photoContainerSection) {
        this.f12136a = photoContainerSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        qi8.c(vif.INSTANCE, new wif(this.f12136a));
        return Unit.INSTANCE;
    }
}
