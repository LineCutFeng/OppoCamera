package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: TextOcrComponent.kt */
/* loaded from: classes9.dex */
public final class xwl<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextOcrComponent f12305a;

    public xwl(TextOcrComponent textOcrComponent) {
        this.f12305a = textOcrComponent;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        zrf zrf = (zrf) obj;
        this.f12305a.b();
        return Unit.INSTANCE;
    }
}
