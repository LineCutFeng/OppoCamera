package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicMapCover.kt */
/* loaded from: classes8.dex */
public final class oz5 extends Lambda implements Function0<String> {
    final /* synthetic */ DynamicMapCover this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oz5(DynamicMapCover dynamicMapCover) {
        super(0);
        this.this$0 = dynamicMapCover;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processOnDestroy this " + this.this$0;
    }
}
