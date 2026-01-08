package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateModelDownloadDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class q17 extends he1 {
    public final Context e;
    public final o9a f;
    public final lt5 g;
    public final Function0<Unit> h;
    public boolean i;
    public final String j;
    public boolean k;
    public final m17 l = new m17(this);

    public q17(Context context, o9a o9a, lt5 lt5, kld kld) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(o9a, "sourceDownloader");
        Intrinsics.checkNotNullParameter(lt5, "downloadObserver");
        Intrinsics.checkNotNullParameter(kld, "onNetworkRefuse");
        this.e = context;
        this.f = o9a;
        this.g = lt5;
        this.h = kld;
        String string = context.getResources().getString(R$string.picture3d_ai_filter_dialog_download_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.j = string;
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
        yn.c(sb, num, "EliminateModelDownloadDialogInterceptor", null);
        NetworkMonitor.a(this.l);
        p17 p17 = new p17(l6i, this);
        lt5 lt5 = this.g;
        lt5.f6910a = p17;
        Context applicationContext = this.e.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.f.f(applicationContext, lt5);
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        Integer num;
        boolean z;
        boolean z2;
        StringBuilder sb = new StringBuilder("EliminateModelDownloadDialogInterceptor.shouldIntercept, alertChainDataDeliverer?.currentAlertType = ");
        if (vn0 != null) {
            num = Integer.valueOf(vn0.b);
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", EliminatePenHelper.isSourceReady = ");
        o9a o9a = this.f;
        sb.append(o9a.c());
        kg8.e("EliminateModelDownloadDialogInterceptor", sb.toString(), null);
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
        if (z2 || !o9a.c()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.j;
        String string = this.e.getString(com.oplus.gallery.basebiz.R$string.common_cancel);
        n17 n17 = new n17(this);
        o17 o17 = new o17(this);
        l6i l6i = new l6i(context, str, 6, true, 100);
        l6i.g = string;
        l6i.h = null;
        l6i.i = n17;
        l6i.j = null;
        l6i.k = o17;
        return l6i;
    }

    public final void d() {
        this.k = true;
        lt5 lt5 = this.g;
        Integer num = lt5.c;
        o9a o9a = this.f;
        o9a.e(num);
        lt5.f6910a = null;
        o9a.g(lt5);
        NetworkMonitor.f(this.l);
        y2a y2a = this.c;
        if (y2a != null) {
            y2a.dismiss();
        }
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void destroy() {
        this.i = true;
    }
}
