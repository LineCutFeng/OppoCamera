package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfirmInterceptor.kt */
/* loaded from: classes9.dex */
public abstract class fr4 extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<NotificationAction, Unit> f4249a;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public fr4(Function1<? super NotificationAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.f4249a = function1;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        this.f4249a.invoke(e(new a(this, aVar)));
    }

    public abstract NotificationAction.a e(a aVar);

    public void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public void g(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.proceed(aVar.getParam());
    }

    public void j(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.b(aVar.getParam());
    }

    /* compiled from: ConfirmInterceptor.kt */
    /* loaded from: classes9.dex */
    public static final class a implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fr4 f4250a;
        public final /* synthetic */ hca.a<Bundle, Unit> b;

        public a(fr4 fr4, hca.a<Bundle, Unit> aVar) {
            this.f4250a = fr4;
            this.b = aVar;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
            fr4 fr4 = this.f4250a;
            fr4.i();
            fr4.j(this.b);
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void c() {
            this.f4250a.h();
            hca.a<Bundle, Unit> aVar = this.b;
            Intrinsics.checkNotNullParameter(aVar, "chain");
            aVar.b(aVar.getParam());
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            fr4 fr4 = this.f4250a;
            fr4.f(activity);
            fr4.g(this.b);
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void b() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void onDismiss() {
        }
    }

    public void h() {
    }

    public void i() {
    }
}
