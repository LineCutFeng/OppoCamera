package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageMenuFragment.kt */
/* loaded from: classes8.dex */
public final class ac4 extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ac4(Uri uri) {
        super(1);
        this.$uri = uri;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(this.$uri);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
