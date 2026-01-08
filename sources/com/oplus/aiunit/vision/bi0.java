package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetFooterItemAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class bi0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $viewType;
    final /* synthetic */ AlbumSetFooterItemAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bi0(AlbumSetFooterItemAdapter albumSetFooterItemAdapter, int i) {
        super(0);
        this.this$0 = albumSetFooterItemAdapter;
        this.$viewType = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("onCreateViewHolder:type=");
        sb.append(this.this$0.f13311a);
        sb.append(",viewType=");
        return kj1.a(sb, this.$viewType, ' ');
    }
}
