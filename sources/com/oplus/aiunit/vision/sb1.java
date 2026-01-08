package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.codec.frameprovider.impl.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class sb1 extends Lambda implements Function0<String> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sb1(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        a aVar = this.this$0;
        KProperty<Object>[] kPropertyArr = a.C;
        aVar.getClass();
        KProperty<?> kProperty = a.C[0];
        return "[seekInternal] audio frame provider seekTo " + ((ehm) aVar.x.getValue(aVar, kProperty));
    }
}
