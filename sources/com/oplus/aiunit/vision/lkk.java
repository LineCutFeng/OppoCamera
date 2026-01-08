package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShortcutAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class lkk extends Lambda implements Function1<pwc, Unit> {
    final /* synthetic */ jkk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lkk(jkk jkk) {
        super(1);
        this.this$0 = jkk;
    }

    public static final void invoke$lambda$0(jkk jkk) {
        Intrinsics.checkNotNullParameter(jkk, "this$0");
        ShortcutAlbumSetViewModel shortcutAlbumSetViewModel = jkk.i;
        if (shortcutAlbumSetViewModel != null) {
            shortcutAlbumSetViewModel.setNeedSkipRefreshData(false);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(pwc pwc) {
        invoke(pwc);
        return Unit.INSTANCE;
    }

    public final void invoke(pwc pwc) {
        Bundle supportedAbilities;
        Bundle supportedAbilities2;
        Bundle bundle = pwc.b;
        AlbumViewData albumViewData = null;
        Integer valueOf = bundle != null ? Integer.valueOf(bundle.getInt("actionState")) : null;
        Bundle bundle2 = pwc.b;
        if (bundle2 != null) {
            albumViewData = (AlbumViewData) bundle2.getParcelable("selectedAlbumViewData");
        }
        if (valueOf != null && valueOf.intValue() == 1) {
            ShortcutAlbumSetViewModel shortcutAlbumSetViewModel = this.this$0.i;
            if (shortcutAlbumSetViewModel != null) {
                shortcutAlbumSetViewModel.setNeedSkipRefreshData(true);
            }
        } else {
            jkk jkk = this.this$0;
            COUIRecyclerView cOUIRecyclerView = jkk.g;
            if (cOUIRecyclerView != null) {
                cOUIRecyclerView.postDelayed(new kkk(jkk, 0), 100);
            }
        }
        if (valueOf != null && valueOf.intValue() == 2) {
            this.this$0.getClass();
            String str = pwc.f8721a;
            if (Intrinsics.areEqual(str, "moveInShortCut")) {
                if (albumViewData != null && (supportedAbilities2 = albumViewData.getSupportedAbilities()) != null) {
                    supportedAbilities2.putBoolean(AlbumViewData.SUPPORT_IS_ADDED, true);
                }
            } else if (!Intrinsics.areEqual(str, "moveOutShortcut")) {
                kg8.H("ShortcutAlbumSetViewDataBinding", 3, new gkk(str, albumViewData));
            } else if (albumViewData != null && (supportedAbilities = albumViewData.getSupportedAbilities()) != null) {
                supportedAbilities.putBoolean(AlbumViewData.SUPPORT_IS_ADDED, false);
            }
        }
    }
}
