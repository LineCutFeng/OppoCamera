package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.proxdr.plugins.checker;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cmd;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.jxd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.uwd;
import com.oplus.aiunit.vision.wwd;
import com.oplus.aiunit.vision.zfi;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveCoverProXDRInterceptors.kt */
@SourceDebugExtension({"SMAP\nOliveCoverProXDRInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,950:1\n1#2:951\n*E\n"})
/* loaded from: classes10.dex */
public final class OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f14877a;
    public int b;
    public uwd c;
    public final OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor$notificationActionReceiver$1 d = new OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor$notificationActionReceiver$1(this);
    public hca.a<Bundle, Unit> e;

    /* compiled from: OliveCoverProXDRInterceptors.kt */
    /* loaded from: classes10.dex */
    public static abstract class a {

        /* compiled from: OliveCoverProXDRInterceptors.kt */
        /* loaded from: classes10.dex */
        public static final class b extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final b f14879a = new b();
        }

        /* compiled from: OliveCoverProXDRInterceptors.kt */
        /* loaded from: classes10.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final c f14880a = new c();
        }

        /* compiled from: OliveCoverProXDRInterceptors.kt */
        /* loaded from: classes10.dex */
        public static final class d extends a {

            /* renamed from: a  reason: collision with root package name */
            public final int f14881a;

            public d(int i) {
                this.f14881a = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof d) && this.f14881a == ((d) obj).f14881a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f14881a);
            }

            public final String toString() {
                return kj1.a(new StringBuilder("Downloading(progress="), this.f14881a, ')');
            }
        }

        /* compiled from: OliveCoverProXDRInterceptors.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.proxdr.plugins.checker.OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0947a extends a {

            /* renamed from: a  reason: collision with root package name */
            public final boolean f14878a;

            public C0947a(boolean z) {
                this.f14878a = z;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0947a) && this.f14878a == ((C0947a) obj).f14878a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.f14878a);
            }

            public final String toString() {
                return lg2.c(new StringBuilder("DownloadCancel(isFromUser="), this.f14878a, ')');
            }

            public C0947a() {
                this(true);
            }
        }
    }

    /* compiled from: OliveCoverProXDRInterceptors.kt */
    @SourceDebugExtension({"SMAP\nOliveCoverProXDRInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor$updateNotificationByAction$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,950:1\n1#2:951\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Notification.Builder, Unit> {
        final /* synthetic */ a $action;
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, a aVar) {
            super(1);
            this.$context = context;
            this.$action = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Notification.Builder builder) {
            invoke(builder);
            return Unit.INSTANCE;
        }

        public final void invoke(Notification.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Context context = this.$context;
            a.d dVar = (a.d) this.$action;
            builder.setContentTitle(context.getString(R$string.photoeditorpage_olive_cover_hdr_algorithm_downloading_progress_hint, String.valueOf(dVar.f14881a)));
            builder.setProgress(100, dVar.f14881a, false);
            Context context2 = this.$context;
            String string = context2.getString(R$string.photoeditorpage_text_common_cancel_bt);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            builder.addAction(new Notification.Action.Builder((Icon) null, string, PendingIntent.getBroadcast(context2, -1073056534, new Intent("com.oplus.gallery.photoeditor.cancel_background_download_proxdr_plugin_action"), 201326592)).build());
        }
    }

    /* compiled from: OliveCoverProXDRInterceptors.kt */
    @SourceDebugExtension({"SMAP\nOliveCoverProXDRInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor$updateNotificationByAction$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,950:1\n1#2:951\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Notification.Builder, Unit> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(1);
            this.$context = context;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Notification.Builder builder) {
            invoke(builder);
            return Unit.INSTANCE;
        }

        public final void invoke(Notification.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "it");
            builder.setContentTitle(this.$context.getString(R$string.photoeditorpage_olive_cover_hdr_algorithm_download_finish_hint));
        }
    }

    /* compiled from: OliveCoverProXDRInterceptors.kt */
    @SourceDebugExtension({"SMAP\nOliveCoverProXDRInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelBackgroundDownloadInterceptor$updateNotificationByAction$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,950:1\n1#2:951\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Notification.Builder, Unit> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(1);
            this.$context = context;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Notification.Builder builder) {
            invoke(builder);
            return Unit.INSTANCE;
        }

        public final void invoke(Notification.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "it");
            builder.setContentTitle(this.$context.getString(R$string.photoeditorpage_olive_cover_hdr_algorithm_download_err_hint));
        }
    }

    public static void d(a aVar) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (aVar instanceof a.d) {
            cmd.b(applicationContext, "download", 999, "OliveCoverEditProXDRSource", new b(applicationContext, aVar));
        } else if (aVar instanceof a.c) {
            cmd.a(applicationContext, 999, "OliveCoverEditProXDRSource");
            cmd.b(applicationContext, "download", 999, "OliveCoverEditProXDRSource", new c(applicationContext));
        } else if (aVar instanceof a.b) {
            cmd.a(applicationContext, 999, "OliveCoverEditProXDRSource");
            cmd.b(applicationContext, "download", 999, "OliveCoverEditProXDRSource", new d(applicationContext));
        } else if (aVar instanceof a.C0947a) {
            cmd.a(applicationContext, 999, "OliveCoverEditProXDRSource");
        }
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        boolean z;
        Intrinsics.checkNotNullParameter(zfi, "chain");
        this.e = zfi;
        Integer num = jxd.f6083a;
        jxd.f = this;
        if (NetworkMonitor.b()) {
            z = bq4.e("olive_cover_proxdr_plugins_network_install_agreed", false, 6);
        } else {
            z = bq4.e("olive_cover_proxdr_plugins_normal_install_agreed", false, 6);
        }
        if (!z) {
            b();
        } else {
            this.f14877a = false;
            jxd.e = new wwd(this);
            uwd uwd = new uwd(this);
            NetworkMonitor.a(uwd);
            this.c = uwd;
            kg8.b("ModelBackgroundDownloadInterceptor", 3, "[registerNotificationBroadcastReceiver]");
            nf2 nf2 = nf2.f7573a;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            IntentFilter intentFilter = new IntentFilter("com.oplus.gallery.photoeditor.cancel_background_download_proxdr_plugin_action");
            nf2.getClass();
            nf2.f(applicationContext, this.d, intentFilter, "com.oppo.gallery3d.self.component.safe.permission");
            boolean z2 = this.f14877a;
            jxd.c(true);
        }
        return Unit.INSTANCE;
    }

    public final void b() {
        if (!this.f14877a) {
            kg8.b("ModelBackgroundDownloadInterceptor", 3, "[downloadFail]");
            jxd.e = null;
            d(a.b.f14879a);
            uwd uwd = this.c;
            if (uwd != null) {
                NetworkMonitor.f(uwd);
            }
            this.c = null;
            c();
            hca.a<Bundle, Unit> aVar = this.e;
            if (aVar != null) {
                aVar.b(aVar.getParam());
            }
        }
    }

    public final void c() {
        kg8.b("ModelBackgroundDownloadInterceptor", 3, "[unregisterNotificationBroadcastReceiver]");
        nf2 nf2 = nf2.f7573a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        nf2.getClass();
        nf2.i(applicationContext, this.d);
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
        uwd uwd = this.c;
        if (uwd != null) {
            NetworkMonitor.f(uwd);
        }
        this.c = null;
        this.e = null;
    }
}
