package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: HdrOliveTransformImpl.kt */
/* loaded from: classes6.dex */
public final class rs9 extends Lambda implements Function0<String> {
    final /* synthetic */ long $dateTaken;
    final /* synthetic */ Ref.ObjectRef<tt7> $targetOliveFile;
    final /* synthetic */ ps9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rs9(long j, ps9 ps9, Ref.ObjectRef<tt7> objectRef) {
        super(0);
        this.$dateTaken = j;
        this.this$0 = ps9;
        this.$targetOliveFile = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createOliveFile, dateTaken:" + this.$dateTaken + " targetOliveFileName = " + this.this$0.p + ", file = " + this.$targetOliveFile.element + ", savedOliveUri:" + this.this$0.q;
    }
}
