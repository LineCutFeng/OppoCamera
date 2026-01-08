package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoDetailsInfoSection.kt */
/* loaded from: classes9.dex */
public final class vof<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoDetailsInfoSection f11362a;

    public vof(PhotoDetailsInfoSection photoDetailsInfoSection) {
        this.f11362a = photoDetailsInfoSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        twc twc = (twc) obj;
        PhotoDetailsInfoSection photoDetailsInfoSection = this.f11362a;
        photoDetailsInfoSection.getClass();
        qi8.b("PhotoInfoSection-pageTheme.updatePhotoTagTheme", new kpf(photoDetailsInfoSection));
        return Unit.INSTANCE;
    }
}
