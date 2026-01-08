package com.oplus.gallery.photoeditor.editingvvm.component;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.j2d;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.sja;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ModelInterceptors.kt */
@SourceDebugExtension({"SMAP\nModelInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/ModelDownloadInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1080:1\n1#2:1081\n*E\n"})
/* loaded from: classes10.dex */
public final class g implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final sja f14795a;
    public final a b;
    public final Function1<NotificationAction, Unit> c;
    public boolean d;
    public j2d e;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public g(sja sja, a aVar, Function1<? super NotificationAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(sja, "remoteModelLoader");
        Intrinsics.checkNotNullParameter(aVar, "downloadObserver");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.f14795a = sja;
        this.b = aVar;
        this.c = function1;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Intrinsics.checkNotNullParameter(zfi, "chain");
        h hVar = new h(this, zfi);
        a aVar = this.b;
        aVar.f14789a = hVar;
        b(zfi, true, false);
        this.f14795a.g(aVar);
        return Unit.INSTANCE;
    }

    public final void b(hca.a<Bundle, Unit> aVar, boolean z, boolean z2) {
        c(aVar, z);
        if (z) {
            j2d j2d = new j2d(this, aVar);
            NetworkMonitor.a(j2d);
            this.e = j2d;
            return;
        }
        j2d j2d2 = this.e;
        if (j2d2 != null) {
            NetworkMonitor.f(j2d2);
        }
        this.e = null;
        if (z2) {
            aVar.proceed(aVar.getParam());
        } else {
            aVar.b(aVar.getParam());
        }
    }

    public final void c(hca.a<Bundle, Unit> aVar, boolean z) {
        this.c.invoke(new NotificationAction.g(Integer.valueOf(R$string.picture3d_ai_filter_dialog_download_title), null, z, 0, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_cancel), null, new a(this, aVar), 42));
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
        j2d j2d = this.e;
        if (j2d != null) {
            NetworkMonitor.f(j2d);
        }
        this.e = null;
    }

    /* compiled from: ModelInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f14796a;
        public final /* synthetic */ hca.a<Bundle, Unit> b;

        public a(g gVar, hca.a<Bundle, Unit> aVar) {
            this.f14796a = gVar;
            this.b = aVar;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
            g gVar = this.f14796a;
            gVar.getClass();
            kg8.e("ModelDownloadInterceptor", "[cancelDownload] ", null);
            gVar.d = true;
            j2d j2d = gVar.e;
            if (j2d != null) {
                NetworkMonitor.f(j2d);
            }
            gVar.e = null;
            gVar.f14795a.h();
            hca.a<Bundle, Unit> aVar = this.b;
            aVar.b(aVar.getParam());
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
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
