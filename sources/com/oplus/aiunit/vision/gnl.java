package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SyncLinkTrackProcessor.kt */
/* loaded from: classes9.dex */
public final class gnl extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Ref.ObjectRef<String> $sdkReportInfo;
    final /* synthetic */ dnl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gnl(Ref.ObjectRef<String> objectRef, dnl dnl) {
        super(1);
        this.$sdkReportInfo = objectRef;
        this.this$0 = dnl;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public final void invoke(int i) {
        this.$sdkReportInfo.element = dnl.a(this.this$0);
    }
}
