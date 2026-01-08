package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.QueryActivityResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumDynamicViewModel.kt */
/* loaded from: classes10.dex */
public final class j06 extends Lambda implements Function1<QueryActivityResponse, Unit> {
    final /* synthetic */ Function1<List<? extends n06>, Unit> $successCallback;
    final /* synthetic */ l06 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<? extends com.oplus.aiunit.vision.n06>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j06(l06 l06, Function1<? super List<? extends n06>, Unit> function1) {
        super(1);
        this.this$0 = l06;
        this.$successCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(QueryActivityResponse queryActivityResponse) {
        invoke(queryActivityResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(QueryActivityResponse queryActivityResponse) {
        Intrinsics.checkNotNullParameter(queryActivityResponse, "res");
        l06 l06 = this.this$0;
        l06.c = queryActivityResponse;
        this.$successCallback.invoke(l06.d(l06.d));
    }
}
