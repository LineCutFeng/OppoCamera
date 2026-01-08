package com.oplus.gallery.albumsetpage.allalbum.ui;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ AlbumViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(AlbumViewData albumViewData) {
        super(0);
        this.$viewData = albumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onAlbumItemClick,item:" + this.$viewData;
    }
}
