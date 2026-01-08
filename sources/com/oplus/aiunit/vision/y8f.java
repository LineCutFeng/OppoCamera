package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class y8f<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoBrightenSectionCompatLHDR f12452a;

    public y8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        this.f12452a = photoBrightenSectionCompatLHDR;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        qi8.c(w8f.INSTANCE, new x8f(this.f12452a));
        return Unit.INSTANCE;
    }
}
