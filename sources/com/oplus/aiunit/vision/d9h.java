package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureEditorDM.kt */
/* loaded from: classes10.dex */
public final class d9h extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ Bundle $it;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d9h(Uri uri, Bundle bundle) {
        super(1);
        this.$uri = uri;
        this.$it = bundle;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        intent.setData(this.$uri);
        if (((Uri) this.$it.getParcelable("output")) == null) {
            Intrinsics.checkNotNullExpressionValue(intent.putExtra("return-data", true), "putExtra(...)");
        }
        intent.addFlags(CastModeFlagInfo.MODE_SINGLE_APP_CAST);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
