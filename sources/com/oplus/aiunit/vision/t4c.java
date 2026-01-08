package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class t4c implements o9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainTabAlbumSetViewModel f10210a;

    public /* synthetic */ t4c(MainTabAlbumSetViewModel mainTabAlbumSetViewModel) {
        this.f10210a = mainTabAlbumSetViewModel;
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(a aVar, Uri uri) {
        MainTabAlbumSetViewModel mainTabAlbumSetViewModel = this.f10210a;
        Intrinsics.checkNotNullParameter(mainTabAlbumSetViewModel, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "<anonymous parameter 0>");
        qi8.c(new MainTabAlbumSetViewModel.b(mainTabAlbumSetViewModel), new MainTabAlbumSetViewModel.c(mainTabAlbumSetViewModel));
    }
}
