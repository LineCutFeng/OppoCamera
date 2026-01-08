package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.xfd;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class yfd extends Lambda implements Function0<xfd.a<AlbumViewData>> {
    final /* synthetic */ xfd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yfd(xfd xfd) {
        super(0);
        this.this$0 = xfd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final xfd.a<AlbumViewData> invoke() {
        return new xfd.a<>(this.this$0.j);
    }
}
