package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class lng implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPagerSection f6844a;

    public /* synthetic */ lng(PhotoPagerSection photoPagerSection) {
        this.f6844a = photoPagerSection;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        PhotoPagerSection photoPagerSection = this.f6844a;
        Intrinsics.checkNotNullParameter(photoPagerSection, "this$0");
        qi8.c(yng.INSTANCE, new zng((lj5) obj, photoPagerSection));
    }
}
