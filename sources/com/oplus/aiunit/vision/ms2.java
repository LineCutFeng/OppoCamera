package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumBackupRestore.kt */
/* loaded from: classes8.dex */
public final class ms2 extends Lambda implements Function0<String> {
    final /* synthetic */ List<hh0> $onlyNewOtherAlbum;
    final /* synthetic */ ns2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ms2(ns2 ns2, List<hh0> list) {
        super(0);
        this.this$0 = ns2;
        this.$onlyNewOtherAlbum = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getUpdateOtherAlbumOrders, onlyNewOtherAlbumAfterMore=" + ns2.a(this.this$0, this.$onlyNewOtherAlbum);
    }
}
