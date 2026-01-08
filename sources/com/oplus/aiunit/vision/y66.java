package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class y66 extends Lambda implements Function0<String> {
    final /* synthetic */ EditShortcutAlbumViewData $customData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y66(EditShortcutAlbumViewData editShortcutAlbumViewData) {
        super(0);
        this.$customData = editShortcutAlbumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.$customData.getTitle() + " not find in shortcut and my list, remove this op";
    }
}
