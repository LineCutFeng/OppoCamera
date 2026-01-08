package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class v46 extends Lambda implements Function0<Unit> {
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v46(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(0);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Boolean value = this.this$0.e.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            this.this$0.e.setValue(bool);
            this.this$0.g = System.currentTimeMillis();
        }
    }
}
