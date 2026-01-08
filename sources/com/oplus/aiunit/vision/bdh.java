package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: PlaybackSystem.kt */
/* loaded from: classes8.dex */
public final class bdh extends Lambda implements Function0<xc1> {
    final /* synthetic */ hdh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bdh(hdh hdh) {
        super(0);
        this.this$0 = hdh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final xc1 invoke() {
        hdh hdh = this.this$0;
        KProperty<Object>[] kPropertyArr = hdh.r;
        wol wol = hdh.d().d().get("audiorendering");
        if (wol instanceof xc1) {
            return (xc1) wol;
        }
        return null;
    }
}
