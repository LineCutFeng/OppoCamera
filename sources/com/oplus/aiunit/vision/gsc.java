package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.Member;
import com.oplus.sharealbum.bean.QueryMemberResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumMemberViewModel.kt */
/* loaded from: classes10.dex */
public final class gsc extends Lambda implements Function1<QueryMemberResponse, Unit> {
    final /* synthetic */ Function1<List<Member>, Unit> $successCallback;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.sharealbum.bean.Member>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gsc(Function1<? super List<Member>, Unit> function1) {
        super(1);
        this.$successCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(QueryMemberResponse queryMemberResponse) {
        invoke(queryMemberResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(QueryMemberResponse queryMemberResponse) {
        this.$successCallback.invoke(queryMemberResponse != null ? queryMemberResponse.getMembers() : null);
    }
}
