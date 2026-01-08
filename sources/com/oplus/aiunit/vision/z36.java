package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditShortcutLoadingType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class z36 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ EditShortcutAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z36(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
        super(1);
        this.this$0 = editShortcutAlbumSetFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                EditShortcutAlbumSetFragment editShortcutAlbumSetFragment = this.this$0;
                EditShortcutLoadingType editShortcutLoadingType = EditShortcutLoadingType.ContentSaving;
                int i = EditShortcutAlbumSetFragment.q0;
                editShortcutAlbumSetFragment.E3(editShortcutLoadingType);
                return;
            }
            EditShortcutAlbumSetFragment editShortcutAlbumSetFragment2 = this.this$0;
            EditShortcutLoadingType editShortcutLoadingType2 = EditShortcutLoadingType.ContentSaving;
            int i2 = EditShortcutAlbumSetFragment.q0;
            editShortcutAlbumSetFragment2.C3(editShortcutLoadingType2);
        }
    }
}
