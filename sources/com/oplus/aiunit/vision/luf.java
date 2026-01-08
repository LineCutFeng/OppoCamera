package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoFunctionalSection.kt */
/* loaded from: classes9.dex */
public final class luf<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoFunctionalSection f6927a;

    public luf(PhotoFunctionalSection photoFunctionalSection) {
        this.f6927a = photoFunctionalSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        qi8.c(juf.INSTANCE, new kuf(this.f6927a));
        return Unit.INSTANCE;
    }
}
