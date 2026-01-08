package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetFooterItemAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class ai0 extends Lambda implements Function0<String> {
    final /* synthetic */ MediaAlbumViewData $data;
    final /* synthetic */ int $position;
    final /* synthetic */ AlbumSetFooterItemAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ai0(AlbumSetFooterItemAdapter albumSetFooterItemAdapter, int i, MediaAlbumViewData mediaAlbumViewData) {
        super(0);
        this.this$0 = albumSetFooterItemAdapter;
        this.$position = i;
        this.$data = mediaAlbumViewData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onBindViewHolder:type=" + this.this$0.f13311a + " position=" + this.$position + ';' + this.$data + ';' + this.$data.getMediaEntry();
    }
}
