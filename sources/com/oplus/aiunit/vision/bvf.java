package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoGoogleLensSection.kt */
@SourceDebugExtension({"SMAP\nPhotoGoogleLensSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoGoogleLensSection.kt\ncom/oplus/gallery/photo_page/ui/section/googlelens/PhotoGoogleLensSection$subscribeLiveDataFromViewModel$8\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,435:1\n1#2:436\n*E\n"})
/* loaded from: classes9.dex */
public final class bvf<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoGoogleLensSection f2545a;

    public bvf(PhotoGoogleLensSection photoGoogleLensSection) {
        this.f2545a = photoGoogleLensSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).booleanValue();
        PhotoGoogleLensSection photoGoogleLensSection = this.f2545a;
        if (brf.j(((PhotoViewModel) photoGoogleLensSection.f13946a.B0()).I())) {
            return Unit.INSTANCE;
        }
        View view = photoGoogleLensSection.d;
        if (view != null) {
            photoGoogleLensSection.a0(view);
        }
        return Unit.INSTANCE;
    }
}
