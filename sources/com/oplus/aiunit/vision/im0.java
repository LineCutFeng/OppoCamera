package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncUtil.kt */
/* loaded from: classes9.dex */
public final class im0 extends Lambda implements Function0<String> {
    final /* synthetic */ List<a> $shortcutAlbums;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public im0(List<a> list) {
        super(0);
        this.$shortcutAlbums = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "orderShortcutAlbums: exception size=" + this.$shortcutAlbums.size() + FileHighlighter.PARAMS_DIVIDER + this.$shortcutAlbums;
    }
}
