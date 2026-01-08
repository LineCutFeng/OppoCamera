package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class r36 extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ EditShortcutAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r36(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
        super(2);
        this.this$0 = editShortcutAlbumSetFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0.d0;
        if (editShortcutAlbumSetViewModel != null) {
            editShortcutAlbumSetViewModel.setVisibleRange(i, i2);
        }
    }
}
