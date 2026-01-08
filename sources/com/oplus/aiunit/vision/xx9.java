package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.heytap.nearx.cloudconfig.api.ExceptionHandler;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyCenterHelper.kt */
/* loaded from: classes6.dex */
public final class xx9 implements ExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qx9 f12311a;

    public xx9(qx9 qx9) {
        this.f12311a = qx9;
    }

    @Override // com.heytap.nearx.cloudconfig.api.ExceptionHandler
    public final void onUnexpectedException(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkNotNullParameter(th, "throwable");
        yoa yoa = (yoa) this.f12311a.b(yoa.class);
        if (yoa != null) {
            yoa.a();
        }
    }
}
