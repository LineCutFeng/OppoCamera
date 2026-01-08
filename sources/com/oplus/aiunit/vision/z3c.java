package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MoreAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class z3c implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12830a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z3c(Object obj, int i) {
        this.f12830a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        ShortcutAlbumSetViewModel shortcutAlbumSetViewModel;
        MoreAlbumSetViewModel moreAlbumSetViewModel;
        int i = this.f12830a;
        Object obj = this.b;
        switch (i) {
            case 0:
                MainTabAlbumSetFragment mainTabAlbumSetFragment = (MainTabAlbumSetFragment) obj;
                int i2 = MainTabAlbumSetFragment.I0;
                Intrinsics.checkNotNullParameter(mainTabAlbumSetFragment, "this$0");
                Intrinsics.checkNotNullParameter(str, "it");
                kg8.c("MainTabAlbumSetFragment", 3, new MainTabAlbumSetFragment.p(str));
                b4d b4d = mainTabAlbumSetFragment.j0;
                if (!(b4d == null || (moreAlbumSetViewModel = (MoreAlbumSetViewModel) b4d.q) == null)) {
                    moreAlbumSetViewModel.updateSafeBoxEntryAsync();
                }
                jkk jkk = mainTabAlbumSetFragment.h0;
                if (jkk != null && (shortcutAlbumSetViewModel = jkk.i) != null) {
                    ShortcutAlbumSetViewModel.updateSafeBoxStatus$default(shortcutAlbumSetViewModel, null, 1, null);
                    return;
                }
                return;
            default:
                fq9 fq9 = (fq9) obj;
                Intrinsics.checkNotNullParameter(fq9, "this$0");
                Intrinsics.checkNotNullParameter(str, "it");
                if (Intrinsics.areEqual(str, "local_hdr_switch")) {
                    fq9.b = bq4.e("local_hdr_switch_read", false, 6);
                    return;
                }
                return;
        }
    }
}
