package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortcutAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class ikk extends tv1<ShortcutAlbumSetViewModel> {
    public final /* synthetic */ jkk n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ikk(jkk jkk, n3c n3c, MainTabAlbumSetFragment.b.a aVar) {
        super(null, n3c, aVar);
        this.n = jkk;
    }

    @Override // com.oplus.aiunit.vision.tv1
    public final String e() {
        return "ShortcutRVSection";
    }

    @Override // com.oplus.aiunit.vision.tv1
    public final ShortcutAlbumSetViewModel g() {
        jkk jkk = this.n;
        ShortcutAlbumSetViewModel shortcutAlbumSetViewModel = (ShortcutAlbumSetViewModel) new ViewModelProvider(jkk.c.f.invoke()).get(ShortcutAlbumSetViewModel.class);
        jkk.i = shortcutAlbumSetViewModel;
        return shortcutAlbumSetViewModel;
    }

    @Override // com.oplus.aiunit.vision.tv1
    /* renamed from: h */
    public final boolean b(int i, View view, AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) view.findViewById(R$id.base_album_set_item);
        int i2 = ti0.h;
        int i3 = ti0.h;
        Bundle bundle = new Bundle();
        jkk jkk = this.n;
        ShortcutAlbumSetViewModel shortcutAlbumSetViewModel = jkk.i;
        if (!(shortcutAlbumSetViewModel instanceof AlbumMovable)) {
            shortcutAlbumSetViewModel = null;
        }
        bundle.putSerializable("album_moveable_shortcut", shortcutAlbumSetViewModel);
        Unit unit = Unit.INSTANCE;
        imageView.setTag(i3, bundle);
        c9e<AlbumViewData> c9e = jkk.d;
        Intrinsics.checkNotNull(imageView);
        return c9e.p0(i, 1, imageView, albumViewData);
    }

    @Override // com.oplus.aiunit.vision.tv1
    public final void j(int i) {
        jkk jkk = this.n;
        if (jkk.h == -1 && i > 0) {
            COUITextView cOUITextView = jkk.f;
            if (cOUITextView != null) {
                cOUITextView.setVisibility(0);
            }
            COUITextView cOUITextView2 = jkk.e;
            if (cOUITextView2 != null) {
                cOUITextView2.setVisibility(0);
            }
        }
    }
}
