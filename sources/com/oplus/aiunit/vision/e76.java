package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class e76 extends Lambda implements Function0<String> {
    final /* synthetic */ EditShortcutAlbumViewData $customData;
    final /* synthetic */ boolean $success;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e76(boolean z, EditShortcutAlbumViewData editShortcutAlbumViewData) {
        super(0);
        this.$success = z;
        this.$customData = editShortcutAlbumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "mixUserAndShortcutData, remove, success: " + this.$success + ", customData=" + this.$customData + ". ";
    }
}
