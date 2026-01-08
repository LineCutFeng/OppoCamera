package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;

/* compiled from: EliminateModelDownloadDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class p17 implements k2d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l6i f8308a;
    public final /* synthetic */ q17 b;

    public p17(l6i l6i, q17 q17) {
        this.f8308a = l6i;
        this.b = q17;
    }

    @Override // com.oplus.aiunit.vision.k2d
    public final void b(int i) {
        boolean z;
        Bundle bundle;
        q17 q17 = this.b;
        NetworkMonitor.f(q17.l);
        kg8.e("EliminateModelDownloadDialogInterceptor", "[onDownloadSuccess]", null);
        if (q17.k || q17.i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            k3c.a(new StringBuilder("[onDownloadSuccess]:isCancelDownload->"), q17.k, "EliminateModelDownloadDialogInterceptor", null);
            return;
        }
        vn0<D> vn0 = q17.d;
        if (!(vn0 == 0 || (bundle = (Bundle) vn0.f11335a) == null)) {
            bundle.putInt("eliminate_pen_model_download_version", i);
        }
        t3c.a().post(new np(2, q17, this.f8308a));
    }

    @Override // com.oplus.aiunit.vision.k2d
    public final void d(long j, long j2) {
        h6i h6i;
        int i;
        int i2 = (int) ((j * ((long) 100)) / 100);
        boolean z = false;
        l6i l6i = this.f8308a;
        if (l6i != null) {
            h6i h6i2 = l6i.l;
            if (h6i2 != null) {
                i = h6i2.m();
            } else {
                i = 0;
            }
            if (i == i2) {
                z = true;
            }
        }
        if (!z && l6i != null && (h6i = l6i.l) != null) {
            h6i.o(i2);
        }
    }

    @Override // com.oplus.aiunit.vision.k2d
    public final void e(int i) {
        Integer num;
        boolean z;
        q17 q17 = this.b;
        NetworkMonitor.f(q17.l);
        StringBuilder sb = new StringBuilder("[onDownloadFail]: code->");
        sb.append(i);
        sb.append(" AlertType->");
        l6i l6i = this.f8308a;
        if (l6i != null) {
            num = Integer.valueOf(l6i.c);
        } else {
            num = null;
        }
        yn.c(sb, num, "EliminateModelDownloadDialogInterceptor", null);
        if (q17.k || q17.i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            k3c.a(new StringBuilder("[onDownloadFail]:isCancelDownload->"), q17.k, "EliminateModelDownloadDialogInterceptor", null);
        } else {
            t3c.a().post(new t1c(4, l6i, q17));
        }
    }
}
