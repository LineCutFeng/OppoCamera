package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoCropComponent.kt */
/* loaded from: classes9.dex */
public final class blf<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoCropComponent f2422a;

    public blf(PhotoCropComponent photoCropComponent) {
        this.f2422a = photoCropComponent;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        zrf zrf = (zrf) obj;
        COUIEaseInterpolator cOUIEaseInterpolator = PhotoCropComponent.k;
        this.f2422a.n();
        return Unit.INSTANCE;
    }
}
