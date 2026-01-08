package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class e4c implements AlbumRecycleView.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainTabAlbumSetFragment f3537a;

    public e4c(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
        this.f3537a = mainTabAlbumSetFragment;
    }

    @Override // com.oplus.gallery.basebiz.widget.AlbumRecycleView.a
    public final void a(int i) {
        MainTabAlbumSetFragment mainTabAlbumSetFragment = this.f3537a;
        if (mainTabAlbumSetFragment.e0 <= 0) {
            TemplateFragment.a aVar = mainTabAlbumSetFragment.T;
            if (aVar != null) {
                aVar.V(i);
            }
            bda bda = (bda) mainTabAlbumSetFragment.H0.getValue();
            if (bda != null) {
                bda.g(i, false, true);
            }
        }
    }
}
