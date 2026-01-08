package com.oplus.aiunit.vision;

import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.gallery.basebiz.R$string;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCoverBinding.kt */
/* loaded from: classes8.dex */
public final class ce0 extends Lambda implements Function0<Map<Integer, ? extends PopupListItem>> {
    final /* synthetic */ de0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ce0(de0 de0) {
        super(0);
        this.this$0 = de0;
    }

    /* Return type fixed from 'java.util.Map<java.lang.Integer, com.coui.appcompat.poplist.PopupListItem>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final Map<Integer, ? extends PopupListItem> invoke() {
        return MapsKt.mapOf(TuplesKt.to(0, new PopupListItem.Builder().setTitle(de0.a(this.this$0).getString(R$string.base_album_custom_cover)).setIsEnable(true).build()), TuplesKt.to(1, new PopupListItem.Builder().setTitle(de0.a(this.this$0).getString(R$string.base_album_restore_default_custom_cover)).setIsEnable(true).build()));
    }
}
