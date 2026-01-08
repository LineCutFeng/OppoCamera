package com.oplus.aiunit.vision;

import android.widget.Toast;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.photoeditor.R$string;

/* compiled from: EliminateModelInstallDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class r17 implements u2d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y2a f9235a;
    public final /* synthetic */ s17 b;

    public r17(y2a y2a, s17 s17) {
        this.f9235a = y2a;
        this.b = s17;
    }

    @Override // com.oplus.aiunit.vision.u2d
    public final void a() {
        StringBuilder sb = new StringBuilder("[onInstallSuccess]: AlertType->");
        y2a y2a = this.f9235a;
        sb.append(y2a.type());
        kg8.e("EliminateModelInstallDialogInterceptor", sb.toString(), null);
        s17 s17 = this.b;
        if (s17.i) {
            kg8.e("EliminateModelInstallDialogInterceptor", "[onInstallSuccess]:isDestoryed", null);
        } else if (s17.f.a(false).getFirst().booleanValue()) {
            t3c.a().post(new aqi(4, s17, y2a));
        } else {
            t3c.a().post(new fmk(this, 5));
        }
    }

    public final void b() {
        StringBuilder sb = new StringBuilder("[installModelFailed]:AlertType->");
        y2a y2a = this.f9235a;
        sb.append(y2a.type());
        kg8.e("EliminateModelInstallDialogInterceptor", sb.toString(), null);
        y2a.dismiss();
        s17 s17 = this.b;
        a3a.a<D> aVar = s17.f10877a;
        if (aVar != 0) {
            aVar.a(s17.b, s17.d);
        }
        Toast.makeText(s17.e, R$string.picture3d_ai_filter_toast_install_fail, 0).show();
    }

    @Override // com.oplus.aiunit.vision.u2d
    public final void c(int i) {
        StringBuilder a2 = be8.a("[onInstallFail]: code->", i, " AlertType->");
        a2.append(this.f9235a.type());
        kg8.e("EliminateModelInstallDialogInterceptor", a2.toString(), null);
        if (this.b.i) {
            kg8.e("EliminateModelInstallDialogInterceptor", "[onInstallFail]:isDestoryed", null);
        } else {
            b();
        }
    }
}
