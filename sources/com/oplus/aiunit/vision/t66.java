package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditOpType;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class t66 extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, Boolean> {
    final /* synthetic */ EditShortcutAlbumViewData $viewData;
    final /* synthetic */ k66 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t66(EditShortcutAlbumViewData editShortcutAlbumViewData, k66 k66) {
        super(1);
        this.$viewData = editShortcutAlbumViewData;
        this.this$0 = k66;
    }

    public final Boolean invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "list");
        int size = copyOnWriteArrayList.size();
        EditShortcutAlbumViewData editShortcutAlbumViewData = this.$viewData;
        k66 k66 = this.this$0;
        EditOpType editOpType = EditOpType.Add;
        List<EditGroupType> list = k66.h;
        k66.g(size, editShortcutAlbumViewData, editOpType, 0);
        editShortcutAlbumViewData.setPosition(size);
        copyOnWriteArrayList.add(editShortcutAlbumViewData);
        k66.f6172a.invoke(editShortcutAlbumViewData);
        return Boolean.TRUE;
    }
}
