package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rn;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapConfigLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class y6c extends Lambda implements Function1<rn.a, Unit> {
    final /* synthetic */ c5i $result;
    final /* synthetic */ v6c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y6c(v6c v6c, c5i c5i) {
        super(1);
        this.this$0 = v6c;
        this.$result = c5i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(rn.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(rn.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        kg8.b("MapConfigLoadingTemplate", 3, "onFileDownloadFailure this vo " + this.this$0.d + ", result " + this.$result);
    }
}
