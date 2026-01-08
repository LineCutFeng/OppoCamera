package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveCoverProXDRInterceptors.kt */
@SourceDebugExtension({"SMAP\nOliveCoverProXDRInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelForegroundDownloadInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,950:1\n1#2:951\n*E\n"})
/* loaded from: classes10.dex */
public final class axd implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<NotificationAction, Unit> f2132a;
    public boolean b;
    public int c;
    public xwd d;

    /* compiled from: OliveCoverProXDRInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ hca.a<Bundle, Unit> $chain;
        final /* synthetic */ axd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(axd axd, hca.a<Bundle, Unit> aVar) {
            super(1);
            this.this$0 = axd;
            this.$chain = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.this$0.f2132a.invoke(new NotificationAction.g(null, null, false, 0, null, null, null, 123));
            if (!z) {
                kg8.b("ModelDownloadInterceptor", 3, "[downloadFail] network err");
                fxd fxd = new fxd(this.this$0.f2132a);
                hca.a<Bundle, Unit> aVar = this.$chain;
                Intrinsics.checkNotNullParameter(aVar, "chain");
                if (fxd.b(aVar.getParam())) {
                    fxd.d(aVar);
                } else {
                    fxd.c(aVar);
                }
            } else {
                this.this$0.f2132a.invoke(new v4j(R$string.photoeditorpage_olive_cover_hdr_algorithm_download_err_hint, R$string.photoeditorpage_text_common_cancel_bt, new C0100a(this.this$0, this.$chain)));
            }
        }

        /* compiled from: OliveCoverProXDRInterceptors.kt */
        /* renamed from: com.oplus.aiunit.vision.axd$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0100a implements NotificationAction.e {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ axd f2133a;
            public final /* synthetic */ hca.a<Bundle, Unit> b;

            public C0100a(axd axd, hca.a<Bundle, Unit> aVar) {
                this.f2133a = axd;
                this.b = aVar;
            }

            @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
            public final void a() {
                hca.a<Bundle, Unit> aVar = this.b;
                aVar.b(aVar.getParam());
            }

            @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
            public final void d(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                axd axd = this.f2133a;
                axd.b = true;
                kg8.b("ModelDownloadInterceptor", 3, "[downloadRetry]");
                jxd.e = null;
                axd.b();
                Integer num = jxd.f6083a;
                jxd.b();
                hca.a<Bundle, Unit> aVar = this.b;
                aVar.getParam().putBoolean("key_try_again", true);
                aVar.b(aVar.getParam());
            }

            @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
            public final void b() {
            }

            @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
            public final void c() {
            }

            @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
            public final void onDismiss() {
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public axd(Function1<? super NotificationAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.f2132a = function1;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        boolean z;
        Intrinsics.checkNotNullParameter(zfi, "chain");
        if (NetworkMonitor.b()) {
            z = bq4.e("olive_cover_proxdr_plugins_network_install_agreed", false, 6);
        } else {
            z = bq4.e("olive_cover_proxdr_plugins_normal_install_agreed", false, 6);
        }
        if (!z) {
            c(zfi);
        } else {
            this.b = false;
            jxd.e = new zwd(this, zfi);
            xwd xwd = new xwd(this, zfi);
            NetworkMonitor.a(xwd);
            this.d = xwd;
            this.f2132a.invoke(new NotificationAction.g(Integer.valueOf(R$string.photoeditorpage_olive_cover_hdr_algorithm_downloading_hint), null, true, this.c, Integer.valueOf(R$string.photoeditorpage_text_common_cancel_bt), Integer.valueOf(R$string.photoeditorpage_text_common_background_download_bt), new bxd(this, zfi), 2));
            Integer num = jxd.f6083a;
            jxd.c(true);
        }
        return Unit.INSTANCE;
    }

    public final void b() {
        xwd xwd = this.d;
        if (xwd != null) {
            NetworkMonitor.f(xwd);
        }
        this.d = null;
    }

    public final void c(hca.a<Bundle, Unit> aVar) {
        if (!this.b) {
            kg8.b("ModelDownloadInterceptor", 3, "[downloadFail]");
            jxd.e = null;
            b();
            Integer num = jxd.f6083a;
            jxd.b();
            a aVar2 = new a(this, aVar);
            NetworkMonitor.e();
            if (NetworkMonitor.d) {
                t3c.a().postDelayed(new kkl(aVar2, 6), 500);
            } else {
                aVar2.invoke((a) Boolean.FALSE);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
        b();
    }
}
