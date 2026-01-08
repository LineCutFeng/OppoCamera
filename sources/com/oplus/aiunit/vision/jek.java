package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.DeleteInviteeResponse;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumMemberRepository.kt */
/* loaded from: classes10.dex */
public final class jek extends Lambda implements Function1<DeleteInviteeResponse, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $successCallback;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jek(Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$successCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DeleteInviteeResponse deleteInviteeResponse) {
        invoke(deleteInviteeResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(DeleteInviteeResponse deleteInviteeResponse) {
        Function1<Boolean, Unit> function1 = this.$successCallback;
        Set<String> fails = deleteInviteeResponse != null ? deleteInviteeResponse.getFails() : null;
        function1.invoke(Boolean.valueOf(fails == null || fails.isEmpty()));
    }
}
