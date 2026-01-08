package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.widget.Toast;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.photoeditor.R$string;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class s2d implements y2b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y2a f9736a;
    public final /* synthetic */ t2d b;

    public s2d(y2a y2a, t2d t2d) {
        this.f9736a = y2a;
        this.b = t2d;
    }

    @Override // com.oplus.aiunit.vision.y2b
    public final void a() {
        Bundle bundle;
        StringBuilder sb = new StringBuilder("[onInstallSuccess]: AlertType->");
        y2a y2a = this.f9736a;
        sb.append(y2a.type());
        Integer num = null;
        kg8.e("AiFilterDialogHelper", sb.toString(), null);
        t2d t2d = this.b;
        if (t2d.f.d) {
            kg8.e("AiFilterDialogHelper", "[onInstallSuccess]:isDestoryed", null);
            return;
        }
        f10 f10 = f10.f3918a;
        if (f10.e()) {
            t3c.a().post(new cl2(5, t2d, y2a));
            HashMap hashMap = new HashMap();
            hashMap.put("model_download", "1");
            vn0<D> vn0 = t2d.d;
            if (!(vn0 == 0 || (bundle = (Bundle) vn0.f11335a) == null)) {
                num = Integer.valueOf(bundle.getInt("model_download_version"));
            }
            if (num != null) {
                hashMap.put("model_version", num.toString());
            }
            kge<Integer> kge = c9h.f2690a;
            c9h.a("2006007025", hashMap);
            return;
        }
        t3c.a().post(new to4(this, 5));
    }

    @Override // com.oplus.aiunit.vision.y2b
    public final void b(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "code");
        kg8.e("AiFilterDialogHelper", "[onInstallFail]: code->" + c5i + " AlertType->" + this.f9736a.type(), null);
        if (this.b.f.d) {
            kg8.e("AiFilterDialogHelper", "[onInstallFail]:isDestoryed", null);
        } else {
            c(c5i);
        }
    }

    public final void c(c5i c5i) {
        StringBuilder sb = new StringBuilder("[installModelFailed]:AlertType->");
        y2a y2a = this.f9736a;
        sb.append(y2a.type());
        kg8.e("AiFilterDialogHelper", sb.toString(), null);
        y2a.dismiss();
        t2d t2d = this.b;
        a3a.a<D> aVar = t2d.f10877a;
        if (aVar != 0) {
            aVar.a(t2d.b, t2d.d);
        }
        Toast.makeText(t2d.e, R$string.picture3d_ai_filter_toast_install_fail, 0).show();
        HashMap hashMap = new HashMap();
        hashMap.put("model_download", "0");
        hashMap.put("download_fail_reason", c5i.toString());
        kge<Integer> kge = c9h.f2690a;
        c9h.a("2006007025", hashMap);
    }
}
