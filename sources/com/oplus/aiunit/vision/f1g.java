package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class f1g<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f3927a;

    public f1g(b bVar) {
        this.f3927a = bVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        qi8.c(d1g.INSTANCE, new e1g(this.f3927a));
        return Unit.INSTANCE;
    }
}
