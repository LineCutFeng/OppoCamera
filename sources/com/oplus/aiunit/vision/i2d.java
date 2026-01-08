package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.ofi;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class i2d extends he1 {
    public final Context e;
    public final c10 f;
    public final mt5 g;
    public final String h;
    public boolean i;
    public final a j = new a(this);

    /* compiled from: AiFilterDialogHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a implements NetworkMonitor.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ i2d f5326a;

        public a(i2d i2d) {
            this.f5326a = i2d;
        }

        @Override // com.oplus.gallery.standard_lib.util.network.NetworkMonitor.b
        public final void l(NetworkMonitor.ConnectType connectType, boolean z) {
            Intrinsics.checkNotNullParameter(connectType, "connectType");
            if (connectType == NetworkMonitor.ConnectType.MOBILE && z && !vid.c()) {
                kg8.e("AiFilterDialogHelper", "[onStateChange]:mobile available", null);
                i2d i2d = this.f5326a;
                i2d.d();
                StringBuilder sb = new StringBuilder("[recheckDialogForNetWifiToMobile]:isDestroyed->");
                c10 c10 = i2d.f;
                k3c.a(sb, c10.d, "AiFilterDialogHelper", null);
                vn0<Bundle> vn0 = c10.b;
                vn0.c = null;
                c10.d = false;
                ofi.a aVar = new ofi.a();
                Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
                wn0 wn0 = new wn0(aVar);
                int i = R$string.picture3d_ai_filter_mobile_dialog_title;
                int i2 = R$string.picture3d_ai_filter_mobile_dialog_negative;
                int i3 = R$string.picture3d_ai_filter_mobile_dialog_positive;
                Context context = c10.f2615a;
                wn0.a(new j1d(context, i, i2, i3));
                mt5 mt5 = c10.e;
                wn0.a(new i2d(context, c10, mt5));
                wn0.a(new t2d(context, c10, mt5));
                wn0.c(c10.f);
                wn0.b(vn0);
            }
        }
    }

    public i2d(Context context, c10 c10, mt5 mt5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c10, "aiFilterDialogHelper");
        Intrinsics.checkNotNullParameter(mt5, "downloadObserver");
        this.e = context;
        this.f = c10;
        this.g = mt5;
        String string = context.getResources().getString(R$string.picture3d_ai_filter_dialog_download_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.h = string;
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void a(ofi ofi, y2a y2a, z2a z2a, vn0 vn0) {
        l6i l6i;
        Integer num;
        Intrinsics.checkNotNullParameter(ofi, "next");
        Intrinsics.checkNotNullParameter(y2a, "alert");
        super.a(ofi, y2a, z2a, vn0);
        if (y2a instanceof l6i) {
            l6i = (l6i) y2a;
        } else {
            l6i = null;
        }
        StringBuilder sb = new StringBuilder("[startDownlaodModel]: AlertType->");
        if (l6i != null) {
            num = Integer.valueOf(l6i.c);
        } else {
            num = null;
        }
        yn.c(sb, num, "AiFilterDialogHelper", null);
        NetworkMonitor.a(this.j);
        f10 f10 = f10.f3918a;
        Context context = this.e;
        mt5 mt5 = this.g;
        synchronized (f10) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mt5, "listener");
            tpi.b(context, new h10(mt5), true, "AiFilterHelper");
        }
        this.g.f7323a = new h2d(l6i, this);
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        Integer num;
        boolean z;
        boolean z2;
        StringBuilder sb = new StringBuilder("ModelDownloadDialogInterceptor.shouldIntercept, alertChainDataDeliverer?.currentAlertType = ");
        if (vn0 != null) {
            num = Integer.valueOf(vn0.b);
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", AiFilterHelper.isSourceReady = ");
        f10 f10 = f10.f3918a;
        sb.append(f10.c());
        kg8.e("AiFilterDialogHelper", sb.toString(), null);
        if (vn0 == null || vn0.b != 5) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        if (vn0 == null || vn0.b != 3) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 || !f10.c()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.h;
        String string = this.e.getString(com.oplus.gallery.basebiz.R$string.common_cancel);
        f2d f2d = new f2d(this);
        g2d g2d = new g2d(this);
        l6i l6i = new l6i(context, str, 6, true, 100);
        l6i.g = string;
        l6i.h = null;
        l6i.i = f2d;
        l6i.j = null;
        l6i.k = g2d;
        return l6i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable] */
    public final void d() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        this.i = true;
        f10 f10 = f10.f3918a;
        mt5 mt5 = this.g;
        Intrinsics.checkNotNullParameter(mt5, "listener");
        Integer num = mt5.c;
        if (num != null) {
            int intValue = num.intValue();
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(IDownloadAbility.class);
            } else {
                autoCloseable = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
            if (iDownloadAbility != null) {
                try {
                    iDownloadAbility.Q5(intValue);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th);
                    }
                }
            }
        }
        f10.f(mt5);
        NetworkMonitor.f(this.j);
        y2a y2a = this.c;
        if (y2a != null) {
            y2a.dismiss();
        }
    }
}
