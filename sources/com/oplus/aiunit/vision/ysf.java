package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class ysf<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f12699a;

    public ysf(c cVar) {
        this.f12699a = cVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.f12699a, Dispatchers.getIO(), null, new xsf(this.f12699a, null), 2, null);
        return Unit.INSTANCE;
    }
}
