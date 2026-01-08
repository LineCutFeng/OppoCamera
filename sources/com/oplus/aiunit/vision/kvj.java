package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SendByAppsFragment.kt */
/* loaded from: classes10.dex */
public final class kvj extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ SendByAppsFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kvj(SendByAppsFragment sendByAppsFragment) {
        super(1);
        this.this$0 = sendByAppsFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "it");
        kg8.e("SendByAppsFragment", "registerCloudFuncChangeListener: " + intent, null);
        SendByAppsFragment.N2(this.this$0);
    }
}
