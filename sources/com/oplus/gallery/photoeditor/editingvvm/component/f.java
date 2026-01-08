package com.oplus.gallery.photoeditor.editingvvm.component;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.a2d;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.sja;
import com.oplus.aiunit.vision.z1d;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ModelInterceptors.kt */
@SourceDebugExtension({"SMAP\nModelInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/ModelDownloadAndInstallInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1080:1\n1#2:1081\n*E\n"})
/* loaded from: classes10.dex */
public final class f implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14794a;
    public final String b;
    public final long c = 20971520;
    public final sja d;
    public final a e;
    public final Function1<NotificationAction, Unit> f;
    public boolean g;
    public boolean h;
    public boolean i;
    public z1d j;
    public int k;

    public f(Context context, String str, sja sja, a aVar, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sja, "remoteModelLoader");
        Intrinsics.checkNotNullParameter(aVar, "downloadObserver");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.f14794a = context;
        this.b = str;
        this.d = sja;
        this.e = aVar;
        this.f = function1;
    }

    public static final void b(f fVar, hca.a aVar) {
        fVar.getClass();
        fVar.f.invoke(new NotificationAction.g(null, null, false, 0, null, null, null, 123));
        Object param = aVar.getParam();
        ((Bundle) param).putBoolean("foreground_download", true);
        aVar.a(param);
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        boolean z;
        Integer num;
        Intrinsics.checkNotNullParameter(zfi, "chain");
        d dVar = new d(this, zfi);
        a aVar = this.e;
        aVar.f14789a = dVar;
        aVar.e(new e(this, zfi));
        if (this.c >= 20971520) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            num = Integer.valueOf(R$string.base_background_download);
        } else {
            num = null;
        }
        this.f.invoke(new NotificationAction.g(null, this.f14794a.getString(R$string.base_plugin_downloading, this.b, ""), true, 0, Integer.valueOf(R$string.common_cancel), num, new a2d(this, zfi), 9));
        z1d z1d = new z1d(this, zfi);
        NetworkMonitor.a(z1d);
        this.j = z1d;
        this.d.g(aVar);
        return Unit.INSTANCE;
    }

    public final void c(hca.a<Bundle, Unit> aVar, Integer num) {
        Function1<NotificationAction, Unit> function1 = this.f;
        if (num != null) {
            String string = this.f14794a.getResources().getString(num.intValue(), this.b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            function1.invoke(new NotificationAction.d(string));
        } else {
            function1.invoke(new NotificationAction.g(null, null, false, 0, null, null, null, 123));
        }
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
        z1d z1d = this.j;
        if (z1d != null) {
            NetworkMonitor.f(z1d);
        }
        this.j = null;
    }
}
