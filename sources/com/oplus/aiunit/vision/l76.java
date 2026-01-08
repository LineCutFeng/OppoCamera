package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class l76 extends Lambda implements Function0<String> {
    final /* synthetic */ AlbumViewData $data;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l76(AlbumViewData albumViewData) {
        super(0);
        this.$data = albumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateDataToNewPosition, type error, ");
        AlbumViewData albumViewData = this.$data;
        sb.append(albumViewData != null ? albumViewData.getClass() : null);
        return sb.toString();
    }
}
