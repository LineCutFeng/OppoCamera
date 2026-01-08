package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.caching.StorageType;
import com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheJob;
import com.oplus.gallery.framework.abilities.caching.xqip.i;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheManager.kt */
/* loaded from: classes9.dex */
public final class s7o extends Lambda implements Function0<XqipCacheJob> {
    final /* synthetic */ i this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s7o(i iVar) {
        super(0);
        this.this$0 = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final XqipCacheJob invoke() {
        av2 av2 = new av2(new WeakReference(this.this$0.f), null, null, StorageType.MEMORY_ONLY, false, 22);
        n7o j = this.this$0.j();
        i iVar = this.this$0;
        return new XqipCacheJob("XQIP-ALL-MEM", av2, j, iVar.f14081a, iVar);
    }
}
