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
public final class b56 extends Lambda implements Function2<EditGroupType, Function1<? super CopyOnWriteArrayList<AlbumViewData>, ? extends Boolean>, Boolean> {
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b56(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(2);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(EditGroupType editGroupType, Function1<? super CopyOnWriteArrayList<AlbumViewData>, ? extends Boolean> function1) {
        return invoke(editGroupType, (Function1<? super CopyOnWriteArrayList<AlbumViewData>, Boolean>) function1);
    }

    public final Boolean invoke(EditGroupType editGroupType, Function1<? super CopyOnWriteArrayList<AlbumViewData>, Boolean> function1) {
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        Intrinsics.checkNotNullParameter(function1, "opBlock");
        r56 r56 = this.this$0.getModel();
        return Boolean.valueOf(r56 != null ? ((Boolean) r56.e(editGroupType, function1)).booleanValue() : false);
    }
}
