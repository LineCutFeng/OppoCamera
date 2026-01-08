package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetMenuManager.kt */
/* loaded from: classes8.dex */
public final class ui0 extends Lambda implements Function0<String> {
    final /* synthetic */ AlbumViewData $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ui0(AlbumViewData albumViewData) {
        super(0);
        this.$viewData = albumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "showMenuIfNeed: album not support edit " + this.$viewData;
    }
}
