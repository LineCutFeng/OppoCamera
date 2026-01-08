package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class gm1 implements c9e<AlbumViewData> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fm1<BaseFooterAlbumSetViewModel<?>> f4644a;

    public gm1(fm1<BaseFooterAlbumSetViewModel<?>> fm1) {
        this.f4644a = fm1;
    }

    /* renamed from: a */
    public final void o(int i, int i2, View view, AlbumViewData albumViewData) {
        fm1<BaseFooterAlbumSetViewModel<?>> fm1 = this.f4644a;
        COUIRecyclerView cOUIRecyclerView = fm1.n;
        if (cOUIRecyclerView != null) {
            qmi.c(cOUIRecyclerView);
        }
        c9e<AlbumViewData> c9e = fm1.i;
        if (c9e != null) {
            c9e.o(i, i2, view, albumViewData);
        }
    }

    /* renamed from: b */
    public final boolean p0(int i, int i2, View view, AlbumViewData albumViewData) {
        Bundle supportedAbilities;
        Intrinsics.checkNotNullParameter(view, "view");
        if (albumViewData != null) {
            Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
            if (supportedAbilities2 == null) {
                supportedAbilities2 = new Bundle();
            }
            albumViewData.setSupportedAbilities(supportedAbilities2);
        }
        fm1<BaseFooterAlbumSetViewModel<?>> fm1 = this.f4644a;
        if (!(albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null)) {
            BaseFooterAlbumSetViewModel<?> baseFooterAlbumSetViewModel = fm1.q;
            boolean z = false;
            if (baseFooterAlbumSetViewModel != null && baseFooterAlbumSetViewModel.isAlbumInShortCut(albumViewData.getAlbumId())) {
                z = true;
            }
            supportedAbilities.putBoolean(AlbumViewData.SUPPORT_IS_ADDED, z);
        }
        int i3 = ti0.h;
        int i4 = ti0.h;
        Bundle bundle = new Bundle();
        BaseFooterAlbumSetViewModel<?> baseFooterAlbumSetViewModel2 = fm1.q;
        if (!(baseFooterAlbumSetViewModel2 instanceof AlbumMovable)) {
            baseFooterAlbumSetViewModel2 = null;
        }
        bundle.putSerializable("album_moveable_shortcut", baseFooterAlbumSetViewModel2);
        Unit unit = Unit.INSTANCE;
        view.setTag(i4, bundle);
        c9e<AlbumViewData> c9e = fm1.i;
        if (c9e != null) {
            c9e.p0(i, i2, view, albumViewData);
        }
        return true;
    }
}
