package com.oplus.aiunit.vision;

import com.oplus.aiunit.travelalbum.client.TravelAlbumClient;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelCoverSelectApi.kt */
/* loaded from: classes9.dex */
public final class dxm extends Lambda implements Function0<String> {
    final /* synthetic */ axm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dxm(axm axm) {
        super(0);
        this.this$0 = axm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "init, aiClusterClient:" + ((TravelAlbumClient) this.this$0.b.getValue()) + ", version:" + this.this$0.c;
    }
}
