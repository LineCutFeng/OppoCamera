package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveCoverProXDRInterceptors.kt */
/* loaded from: classes10.dex */
public final class exd extends twd {
    public final Context b;
    public final String c = "";
    public final Lazy d = LazyKt.lazy(new a(this));

    /* compiled from: OliveCoverProXDRInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ exd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(exd exd) {
            super(0);
            this.this$0 = exd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = this.this$0.b.getResources().getString(R$string.base_plugin_request_network, this.this$0.c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public exd(Context context, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return vid.d();
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new khd(0, null, 0, 0, aVar, (String) this.d.getValue(), 47);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        vid.h(true);
    }
}
