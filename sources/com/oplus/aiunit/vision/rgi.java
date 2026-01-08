package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.text.TextUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReceiverStore.kt */
/* loaded from: classes9.dex */
public final class rgi extends Lambda implements Function1<ske, Boolean> {
    final /* synthetic */ ske $originalReceiver;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rgi(ske ske) {
        super(1);
        this.$originalReceiver = ske;
    }

    public final Boolean invoke(ske ske) {
        BroadcastReceiver broadcastReceiver;
        Intrinsics.checkNotNullParameter(ske, "it");
        return Boolean.valueOf(TextUtils.equals(ske.b, this.$originalReceiver.b) && ((broadcastReceiver = this.$originalReceiver.c) == null || Intrinsics.areEqual(ske.c, broadcastReceiver)));
    }
}
