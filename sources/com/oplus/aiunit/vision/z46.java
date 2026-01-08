package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class z46 extends Lambda implements Function1<AlbumViewData, Unit> {
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z46(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
        super(1);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
        invoke(albumViewData);
        return Unit.INSTANCE;
    }

    public final void invoke(AlbumViewData albumViewData) {
        EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0;
        int i = EditShortcutAlbumSetViewModel.q;
        editShortcutAlbumSetViewModel.buildThumbnailTask(albumViewData);
    }
}
