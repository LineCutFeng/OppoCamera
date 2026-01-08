package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSViewSaveResultOperation.kt */
/* loaded from: classes8.dex */
public final class asb extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ bsb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public asb(bsb bsb) {
        super(1);
        this.this$0 = bsb;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        bsb bsb = this.this$0;
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        intent.setDataAndType(bsb.l, VideoUtils.IMAGE_UNSPECIFIED);
        if (!TextUtils.isEmpty(bsb.k)) {
            intent.setPackage(bsb.k);
        } else {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            intent.setPackage(context.getPackageName());
        }
        intent.putExtra("navigate_title_id", R$string.common_back);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
