package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class g56 extends Lambda implements Function0<String> {
    final /* synthetic */ int $from;
    final /* synthetic */ List<AlbumViewData> $list;
    final /* synthetic */ int $to;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.gallery.basebiz.uikit.AlbumViewData> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g56(int i, int i2, List<? extends AlbumViewData> list) {
        super(0);
        this.$from = i;
        this.$to = i2;
        this.$list = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("moveElement move:");
        sb.append(this.$from);
        sb.append(" -> ");
        sb.append(this.$to);
        sb.append(" size:");
        return dic.a(this.$list, sb);
    }
}
