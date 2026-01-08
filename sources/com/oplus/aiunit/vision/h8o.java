package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.caching.xqip.o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class h8o extends Lambda implements Function0<String> {
    final /* synthetic */ o $this_loop;
    final /* synthetic */ gam $timeNode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h8o(o oVar, gam gam) {
        super(0);
        this.$this_loop = oVar;
        this.$timeNode = gam;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "not allowToContinue, needStop = " + this.$this_loop.f + ", curTimeNode=" + this.$timeNode;
    }
}
