package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class k56 extends Lambda implements Function1<EditGroupType, Boolean> {
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k56(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(1);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    public final Boolean invoke(EditGroupType editGroupType) {
        Intrinsics.checkNotNullParameter(editGroupType, "it");
        EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0;
        editShortcutAlbumSetViewModel.getClass();
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        return Boolean.valueOf(editShortcutAlbumSetViewModel.p.contains(editGroupType));
    }
}
