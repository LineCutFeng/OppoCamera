package com.oplus.gallery.albumsetpage.shortcutedit.viewmodel;

import com.oplus.aiunit.vision.dic;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ List<AlbumViewData> $newList;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.gallery.basebiz.uikit.AlbumViewData> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(List<? extends AlbumViewData> list) {
        super(0);
        this.$newList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$newList, new StringBuilder("calculateDiff, newSize is "));
    }
}
