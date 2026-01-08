package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rn;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DownloadManager.kt */
/* loaded from: classes9.dex */
public final class it5 extends Lambda implements Function1<yt5, Unit> {
    final /* synthetic */ rn.a $loadingListener;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public it5(rn.a aVar) {
        super(1);
        this.$loadingListener = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(yt5 yt5) {
        invoke(yt5);
        return Unit.INSTANCE;
    }

    public final void invoke(yt5 yt5) {
        Intrinsics.checkNotNullParameter(yt5, "task");
        rn.a aVar = this.$loadingListener;
        yt5.getClass();
        Intrinsics.checkNotNullParameter(aVar, "loadingListener");
        kg8.e("DownloadTask", "removeLoadingListener", null);
        rn rnVar = yt5.d;
        rnVar.getClass();
        Intrinsics.checkNotNullParameter(aVar, "loadingListener");
        rnVar.b.remove(aVar);
    }
}
