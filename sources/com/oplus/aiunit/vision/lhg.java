package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoOliveViewModel.kt */
/* loaded from: classes8.dex */
public final class lhg<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoOliveViewModel f6772a;

    public lhg(PhotoOliveViewModel photoOliveViewModel) {
        this.f6772a = photoOliveViewModel;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        qi8.c(jhg.INSTANCE, new khg(this.f6772a));
        return Unit.INSTANCE;
    }
}
