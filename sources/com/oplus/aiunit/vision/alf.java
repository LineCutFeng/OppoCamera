package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoCropComponent.kt */
/* loaded from: classes9.dex */
public final class alf<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoCropComponent f1980a;

    public alf(PhotoCropComponent photoCropComponent) {
        this.f1980a = photoCropComponent;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        jj5 jj5 = (jj5) obj;
        DynamicVisibility dynamicVisibility = DynamicVisibility.HIDE;
        COUIEaseInterpolator cOUIEaseInterpolator = PhotoCropComponent.k;
        elf elf = elf.INSTANCE;
        PhotoCropComponent photoCropComponent = this.f1980a;
        photoCropComponent.o(dynamicVisibility, "diffed", elf);
        photoCropComponent.l();
        return Unit.INSTANCE;
    }
}
