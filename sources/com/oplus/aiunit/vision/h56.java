package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class h56 extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, Unit> {
    final /* synthetic */ int $from;
    final /* synthetic */ int $to;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h56(int i, int i2) {
        super(1);
        this.$from = i;
        this.$to = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        invoke(copyOnWriteArrayList);
        return Unit.INSTANCE;
    }

    public final void invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "list");
        AlbumViewData remove = copyOnWriteArrayList.remove(this.$from);
        EditShortcutAlbumViewData editShortcutAlbumViewData = remove instanceof EditShortcutAlbumViewData ? (EditShortcutAlbumViewData) remove : null;
        if (editShortcutAlbumViewData != null) {
            copyOnWriteArrayList.add(this.$to, editShortcutAlbumViewData);
        }
    }
}
