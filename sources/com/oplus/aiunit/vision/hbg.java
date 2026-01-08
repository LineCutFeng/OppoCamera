package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuLaunchGalleryActionRule.kt */
/* loaded from: classes8.dex */
public final class hbg extends Lambda implements Function1<Intent, Unit> {
    public static final hbg INSTANCE = new hbg();

    public hbg() {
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
