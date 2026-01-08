package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIEliminateInterceptors.kt */
/* loaded from: classes10.dex */
public final class db implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3179a;
    public final Function1<NotificationAction, Unit> b;

    public db(Application application, Function1 function1) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.f3179a = application;
        this.b = function1;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Intrinsics.checkNotNullParameter(zfi, "chain");
        boolean z = false;
        int f = bq4.f("ai_eliminate_detect_state", 0);
        Object obj = zfi.c;
        if (f != 12) {
            zfi.proceed(obj);
        } else {
            boolean e = bq4.e("eliminate_ai_has_shown_offline", false, 4);
            boolean e2 = bq4.e("ai_eliminate_has_used", false, 4);
            kg8.e("AIEliminateOfflineInterceptor", x8b.a("[shouldShowOfflineAlert] hasShownDialog:", e, ", hasUsedAIEliminate:", e2), null);
            if (!e && e2) {
                z = true;
            }
            if (z) {
                this.b.invoke(new xf6(null, null, null, Integer.valueOf(R$string.picture3d_editor_text_eliminate_removal_notice_title), Integer.valueOf(R$string.picture3d_editor_text_eliminate_removal_notice_content), false, null, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_cancel), null, null, new cb(this, zfi), 7887));
            } else {
                zfi.b(obj);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
    }
}
