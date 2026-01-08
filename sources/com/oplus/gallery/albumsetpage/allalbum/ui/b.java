package com.oplus.gallery.albumsetpage.allalbum.ui;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ AlbumViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i, AlbumViewData albumViewData) {
        super(0);
        this.$position = i;
        this.$viewData = albumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onItemLongClick:" + this.$position + ' ' + this.$viewData;
    }
}
