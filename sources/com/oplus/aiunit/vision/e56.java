package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class e56 extends Lambda implements Function1<EditGroupType, List<? extends AlbumViewData>> {
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e56(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(1);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    public final List<AlbumViewData> invoke(EditGroupType editGroupType) {
        Intrinsics.checkNotNullParameter(editGroupType, "it");
        r56 r56 = this.this$0.getModel();
        if (r56 != null) {
            return r56.i(editGroupType);
        }
        return null;
    }
}
