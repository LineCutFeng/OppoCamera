package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class c56 extends Lambda implements Function2<EditGroupType, Function1<? super CopyOnWriteArrayList<AlbumViewData>, ? extends AlbumViewData>, AlbumViewData> {
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c56(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(2);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    public final AlbumViewData invoke(EditGroupType editGroupType, Function1<? super CopyOnWriteArrayList<AlbumViewData>, ? extends AlbumViewData> function1) {
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        Intrinsics.checkNotNullParameter(function1, "opBlock");
        r56 r56 = this.this$0.getModel();
        if (r56 != null) {
            return (AlbumViewData) r56.e(editGroupType, function1);
        }
        return null;
    }
}
