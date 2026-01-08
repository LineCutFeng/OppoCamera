package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class h2d implements et5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l6i f4892a;
    public final /* synthetic */ i2d b;

    public h2d(l6i l6i, i2d i2d) {
        this.f4892a = l6i;
        this.b = i2d;
    }

    @Override // com.oplus.aiunit.vision.et5
    public final void a(int i) {
        h6i h6i;
        int i2;
        boolean z = false;
        l6i l6i = this.f4892a;
        if (l6i != null) {
            h6i h6i2 = l6i.l;
            if (h6i2 != null) {
                i2 = h6i2.m();
            } else {
                i2 = 0;
            }
            if (i2 == i) {
                z = true;
            }
        }
        if (!z && l6i != null && (h6i = l6i.l) != null) {
            h6i.o(i);
        }
    }

    @Override // com.oplus.aiunit.vision.et5
    public final void b(int i) {
        boolean z;
        Bundle bundle;
        i2d i2d = this.b;
        NetworkMonitor.f(i2d.j);
        kg8.e("AiFilterDialogHelper", "[onDownloadSuccess]", null);
        if (i2d.i || i2d.f.d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            k3c.a(new StringBuilder("[onDownloadSuccess]:isCancelDownload->"), i2d.i, "AiFilterDialogHelper", null);
            return;
        }
        vn0<D> vn0 = i2d.d;
        if (!(vn0 == 0 || (bundle = (Bundle) vn0.f11335a) == null)) {
            bundle.putInt("model_download_version", i);
        }
        t3c.a().post(new xmk(3, i2d, this.f4892a));
    }

    @Override // com.oplus.aiunit.vision.et5
    public final void c(c5i c5i) {
        Integer num;
        boolean z;
        Intrinsics.checkNotNullParameter(c5i, "code");
        i2d i2d = this.b;
        NetworkMonitor.f(i2d.j);
        StringBuilder sb = new StringBuilder("[onDownloadFail]: code->");
        sb.append(c5i);
        sb.append(" AlertType->");
        l6i l6i = this.f4892a;
        if (l6i != null) {
            num = Integer.valueOf(l6i.c);
        } else {
            num = null;
        }
        sb.append(num);
        sb.append("  this = ");
        sb.append(this);
        kg8.e("AiFilterDialogHelper", sb.toString(), null);
        if (i2d.i || i2d.f.d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            k3c.a(new StringBuilder("[onDownloadFail]:isCancelDownload->"), i2d.i, "AiFilterDialogHelper", null);
            return;
        }
        t3c.a().post(new yok(3, l6i, i2d));
        HashMap hashMap = new HashMap();
        hashMap.put("model_download", "0");
        hashMap.put("download_fail_reason", c5i.toString());
        kge<Integer> kge = c9h.f2690a;
        c9h.a("2006007025", hashMap);
    }
}
