package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.codec.frameprovider.impl.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class tfn extends Lambda implements Function0<String> {
    final /* synthetic */ i this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tfn(i iVar) {
        super(0);
        this.this$0 = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        i iVar = this.this$0;
        KProperty<Object>[] kPropertyArr = i.K;
        ehm j = iVar.j();
        return "[onFocusChanged] focusPts:" + j;
    }
}
