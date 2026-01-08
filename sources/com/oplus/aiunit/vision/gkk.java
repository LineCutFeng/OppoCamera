package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShortcutAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class gkk extends Lambda implements Function0<String> {
    final /* synthetic */ String $actionType;
    final /* synthetic */ AlbumViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gkk(String str, AlbumViewData albumViewData) {
        super(0);
        this.$actionType = str;
        this.$viewData = albumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("changeViewDataAddToShortCutState actionType = ");
        sb.append(this.$actionType);
        sb.append(",viewDataName = ");
        AlbumViewData albumViewData = this.$viewData;
        return q15.a(sb, albumViewData != null ? albumViewData.getTitle() : null, ' ');
    }
}
