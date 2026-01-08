package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import com.oplus.aiunit.vision.qlc;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncAlbumActivity.kt */
/* loaded from: classes9.dex */
public final class g extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(qlc qlc) {
        super(0);
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestImageJob createResourceKey fail, item:" + this.$item;
    }
}
