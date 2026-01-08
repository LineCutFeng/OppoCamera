package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionPersonPetAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class ptj extends Lambda implements Function0<String> {
    final /* synthetic */ AlbumViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ptj(AlbumViewData albumViewData) {
        super(0);
        this.$viewData = albumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onItemClick: viewData: " + this.$viewData;
    }
}
