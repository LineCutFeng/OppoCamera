package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoFunctionalSection.kt */
/* loaded from: classes9.dex */
public final class iuf<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoFunctionalSection f5640a;
    public final /* synthetic */ View b;

    public iuf(PhotoFunctionalSection photoFunctionalSection, View view) {
        this.f5640a = photoFunctionalSection;
        this.b = view;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        qi8.c(guf.INSTANCE, new huf(this.f5640a, this.b));
        return Unit.INSTANCE;
    }
}
