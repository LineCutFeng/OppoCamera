package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicMapCover.kt */
/* loaded from: classes8.dex */
public final class kz5 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $accessNetworkEnabled;
    final /* synthetic */ boolean $mapAgreed;
    final /* synthetic */ boolean $result;
    final /* synthetic */ DynamicMapCover this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kz5(DynamicMapCover dynamicMapCover, boolean z, boolean z2, boolean z3) {
        super(0);
        this.this$0 = dynamicMapCover;
        this.$mapAgreed = z;
        this.$accessNetworkEnabled = z2;
        this.$result = z3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        boolean z = DynamicMapCover.p;
        boolean z2 = DynamicMapCover.p;
        this.this$0.c();
        return "agreed: " + this.$mapAgreed + ", accessNetworkEnabled: " + this.$accessNetworkEnabled + ", result " + this.$result;
    }
}
