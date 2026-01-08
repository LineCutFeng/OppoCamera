package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CloudPortraitGenerator.kt */
/* loaded from: classes10.dex */
public final class lp3 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<byte[]> $bitmapByteArray;
    final /* synthetic */ ip3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lp3(Ref.ObjectRef<byte[]> objectRef, ip3 ip3) {
        super(0);
        this.$bitmapByteArray = objectRef;
        this.this$0 = ip3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[generate] bitmap2ByteArray.size " + this.$bitmapByteArray.element.length + " > " + this.this$0.c;
    }
}
