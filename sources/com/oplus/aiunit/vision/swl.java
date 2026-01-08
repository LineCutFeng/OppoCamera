package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: TextOcrComponent.kt */
/* loaded from: classes9.dex */
public final class swl<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextOcrComponent f10120a;

    public swl(TextOcrComponent textOcrComponent) {
        this.f10120a = textOcrComponent;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        qi8.c(pwl.INSTANCE, new qwl(this.f10120a));
        return Unit.INSTANCE;
    }
}
