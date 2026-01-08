package com.oplus.gallery.albumsetpage.base;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseAlbumSetTabFragment.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i) {
        super(0);
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isItemSortable. skip title, pos=" + this.$position;
    }
}
