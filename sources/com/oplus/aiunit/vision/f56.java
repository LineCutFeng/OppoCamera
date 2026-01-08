package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class f56 extends Lambda implements Function0<Unit> {
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f56(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(0);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        r56 r56 = this.this$0.getModel();
        if (r56 != null) {
            EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0;
            editShortcutAlbumSetViewModel.J(editShortcutAlbumSetViewModel.H(r56));
        }
    }
}
