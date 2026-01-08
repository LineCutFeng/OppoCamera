package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScanNotificationInterceptor.kt */
/* loaded from: classes10.dex */
public final class hej extends fr4 {
    public final Function0<Unit> b;
    public final Context c;

    /* compiled from: ScanNotificationInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAgreed scanCallback invoke";
        }
    }

    /* compiled from: ScanNotificationInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isNotificationEnable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isNotificationEnable = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckCondition, isNotificationEnable: " + this.$isNotificationEnable;
        }
    }

    /* compiled from: ScanNotificationInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onConditionPassed scanCallback invoke";
        }
    }

    /* compiled from: ScanNotificationInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onRefused scanCallback invoke";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hej(Function0<Unit> function0, Context context, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = function0;
        this.c = context;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        boolean e = owe.e(this.c);
        kg8.c("ScanNotificationInterceptor", 3, new b(e));
        return e;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void d(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        super.d(aVar);
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
        kg8.c("ScanNotificationInterceptor", 3, c.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new xf6(null, null, null, Integer.valueOf(R$string.authorizing_request_notification_title), Integer.valueOf(com.oplus.gallery.photoeditor.R$string.photoeditorpage_best_take_scan_progress_prompt), false, Integer.valueOf(com.oplus.gallery.photoeditor.R$string.photoeditorpage_best_take_scan_allow), Integer.valueOf(com.oplus.gallery.photoeditor.R$string.photoeditorpage_best_take_scan_refuse), null, null, aVar, 7759);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy lazy = owe.f8258a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ActivityCompat.requestPermissions(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 3);
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
        kg8.c("ScanNotificationInterceptor", 3, a.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void i() {
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
        kg8.c("ScanNotificationInterceptor", 3, d.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void j(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.proceed(aVar.getParam());
    }
}
