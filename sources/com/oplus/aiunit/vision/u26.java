package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.core.os.BundleKt;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditMultipleVideoOperation.kt */
/* loaded from: classes8.dex */
public final class u26 extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ v26 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u26(v26 v26) {
        super(1);
        this.this$0 = v26;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        v26 v26 = this.this$0;
        v26.getClass();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        intent.setPackage(context.getPackageName());
        intent.setAction((String) y11.a.u.getValue());
        Boolean bool = Boolean.TRUE;
        intent.putExtras(BundleKt.bundleOf(TuplesKt.to("is_from_editor_sdk", bool), TuplesKt.to("is_multiple_edit_type", bool), TuplesKt.to("edit_video_data", v26.j), TuplesKt.to("start_time_millis", Long.valueOf(v26.m))));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
