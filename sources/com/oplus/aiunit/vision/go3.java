package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPageHelper.kt */
/* loaded from: classes9.dex */
public final class go3 extends Lambda implements Function1<Intent, Unit> {
    public static final go3 INSTANCE = new go3();

    public go3() {
        super(1);
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        intent.addFlags(268468224);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
