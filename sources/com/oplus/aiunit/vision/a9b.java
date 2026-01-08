package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.InviteMsg;
import com.oplus.sharealbum.bean.QueryInviteMsgResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumInviteMsgViewModel.kt */
/* loaded from: classes10.dex */
public final class a9b extends Lambda implements Function1<QueryInviteMsgResponse, Unit> {
    final /* synthetic */ Function1<List<InviteMsg>, Unit> $successCallback;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.sharealbum.bean.InviteMsg>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a9b(Function1<? super List<InviteMsg>, Unit> function1) {
        super(1);
        this.$successCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(QueryInviteMsgResponse queryInviteMsgResponse) {
        invoke(queryInviteMsgResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(QueryInviteMsgResponse queryInviteMsgResponse) {
        this.$successCallback.invoke(queryInviteMsgResponse != null ? queryInviteMsgResponse.getInviteMsgs() : null);
    }
}
