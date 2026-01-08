package com.oplus.gallery.sharepage.sendbyoshare;

import android.content.Intent;
import com.oplus.gallery.addon.oshare.OplusOshareDeviceWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SendByOShareFragment.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ OplusOshareDeviceWrapper $receiver;
    final /* synthetic */ SendByOShareFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(SendByOShareFragment sendByOShareFragment, OplusOshareDeviceWrapper oplusOshareDeviceWrapper) {
        super(1);
        this.this$0 = sendByOShareFragment;
        this.$receiver = oplusOshareDeviceWrapper;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }

    public final void invoke(Intent intent) {
        SendByOShareFragment.G2(this.this$0, intent, this.$receiver);
    }
}
