package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class fdg<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoMenuSection f4090a;

    public fdg(PhotoMenuSection photoMenuSection) {
        this.f4090a = photoMenuSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        PhotoMenuSection photoMenuSection = this.f4090a;
        Function0<Unit> function0 = photoMenuSection.p;
        if (function0 != null) {
            function0.invoke();
        }
        photoMenuSection.p = null;
        photoMenuSection.p0();
        return Unit.INSTANCE;
    }
}
