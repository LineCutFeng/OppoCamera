package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class t36 extends Lambda implements Function0<String> {
    final /* synthetic */ EditShortcutAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t36(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
        super(0);
        this.this$0 = editShortcutAlbumSetFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "show loding, type=" + this.this$0.m0 + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
