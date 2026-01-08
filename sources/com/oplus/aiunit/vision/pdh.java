package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: PlaybackSystem.kt */
/* loaded from: classes8.dex */
public final class pdh extends Lambda implements Function0<uch> {
    final /* synthetic */ hdh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pdh(hdh hdh) {
        super(0);
        this.this$0 = hdh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final uch invoke() {
        hdh hdh = this.this$0;
        KProperty<Object>[] kPropertyArr = hdh.r;
        wol wol = hdh.d().d().get("playback");
        if (wol instanceof uch) {
            return (uch) wol;
        }
        return null;
    }
}
