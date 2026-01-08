package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.standard_lib.file.utils.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiFlowInterceptors.kt */
/* loaded from: classes8.dex */
public final class rcl extends fr4 {
    public final Context b;
    public final long c = 20971520;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rcl(Application application, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = application;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, this.c);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        int i = R$string.photopage_group_photo_ai_graffiti_fail_tips_content;
        long j = this.c;
        Context context = this.b;
        String A = a.A(j, context);
        Intrinsics.checkNotNullExpressionValue(A, "getUnitValue(...)");
        String string = context.getString(i, Integer.valueOf(Integer.parseInt(A)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new qcl(string, aVar);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        wcl.d(activity);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void g(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.b(aVar.getParam());
    }
}
