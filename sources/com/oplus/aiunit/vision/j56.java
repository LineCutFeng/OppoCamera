package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class j56 extends Lambda implements Function1<EditGroupType, wmc> {
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j56(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(1);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    public final wmc invoke(EditGroupType editGroupType) {
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0;
        String d = editShortcutAlbumSetViewModel.m != null ? k66.d(editShortcutAlbumSetViewModel.getContext(), editGroupType) : null;
        if (d == null) {
            return null;
        }
        aim aim = new aim(t1l.b1, editShortcutAlbumSetViewModel.getContext(), d);
        aim.B0(editGroupType.hashCode());
        return aim;
    }
}
