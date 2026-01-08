package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: BrightenCompareComponent.kt */
/* loaded from: classes9.dex */
public final class nd2<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BrightenCompareComponent f7547a;

    public nd2(BrightenCompareComponent brightenCompareComponent) {
        this.f7547a = brightenCompareComponent;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        qi8.c(ld2.INSTANCE, new md2(this.f7547a));
        return Unit.INSTANCE;
    }
}
