package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class iof implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoDetailsInfoSection f5578a;

    public /* synthetic */ iof(PhotoDetailsInfoSection photoDetailsInfoSection) {
        this.f5578a = photoDetailsInfoSection;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        PhotoDetailsInfoSection photoDetailsInfoSection = this.f5578a;
        Intrinsics.checkNotNullParameter(photoDetailsInfoSection, "this$0");
        PhotoMenuSection photoMenuSection = (PhotoMenuSection) ((PhotoFragment) photoDetailsInfoSection.f13946a.w1()).getSections().a(PhotoMenuSection.class);
        if (photoMenuSection != null) {
            photoMenuSection.n = i4;
        }
    }
}
