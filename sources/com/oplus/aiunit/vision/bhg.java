package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bhg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoOliveViewModel f2371a;

    public /* synthetic */ bhg(PhotoOliveViewModel photoOliveViewModel) {
        this.f2371a = photoOliveViewModel;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        ((Boolean) obj).booleanValue();
        PhotoOliveViewModel photoOliveViewModel = this.f2371a;
        Intrinsics.checkNotNullParameter(photoOliveViewModel, "this$0");
        bd2.g(photoOliveViewModel.e, Boolean.valueOf(photoOliveViewModel.h()));
    }
}
