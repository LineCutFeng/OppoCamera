package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class f76 extends Lambda implements Function1<AlbumViewData, Boolean> {
    final /* synthetic */ EditShortcutAlbumViewData $customData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f76(EditShortcutAlbumViewData editShortcutAlbumViewData) {
        super(1);
        this.$customData = editShortcutAlbumViewData;
    }

    public final Boolean invoke(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "it");
        return Boolean.valueOf(albumViewData.getAlbumId() == this.$customData.getAlbumId());
    }
}
