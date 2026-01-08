package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class q46 extends Lambda implements Function0<String> {
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q46(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(0);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gg8.a(System.currentTimeMillis(), this.this$0.g, new StringBuilder("data load time = "));
    }
}
