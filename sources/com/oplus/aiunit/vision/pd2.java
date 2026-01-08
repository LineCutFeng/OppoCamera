package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: BrightenCompareComponent.kt */
/* loaded from: classes9.dex */
public final class pd2<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BrightenCompareComponent f8440a;

    public pd2(BrightenCompareComponent brightenCompareComponent) {
        this.f8440a = brightenCompareComponent;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        zrf zrf = (zrf) obj;
        COUIEaseInterpolator cOUIEaseInterpolator = BrightenCompareComponent.l;
        this.f8440a.c();
        return Unit.INSTANCE;
    }
}
