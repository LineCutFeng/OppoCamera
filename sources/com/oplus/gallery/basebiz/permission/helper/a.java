package com.oplus.gallery.basebiz.permission.helper;

import android.content.DialogInterface;
import android.os.Handler;
import com.oplus.aiunit.vision.txh;
import com.oplus.aiunit.vision.yt4;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;

/* compiled from: CTAHelper.kt */
/* loaded from: classes8.dex */
public final class a implements txh {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseActivity f13467a;
    public final /* synthetic */ CTAHelper.a b;

    public a(BaseActivity baseActivity, CTAHelper.a aVar) {
        this.f13467a = baseActivity;
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void b() {
        CTAHelper.a aVar = this.b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void c() {
        CTAHelper.d = true;
        Handler handler = CTAHelper.f13463a;
        CTAHelper.d();
        BaseActivity baseActivity = this.f13467a;
        if (yt4.c(baseActivity)) {
            CTAHelper.a(baseActivity);
        }
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void d(DialogInterface dialogInterface) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        this.f13467a.finish();
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void e() {
        CTAHelper.d = false;
        Handler handler = CTAHelper.f13463a;
        CTAHelper.d();
        CTAHelper.m(this.f13467a);
        CTAHelper.CTARegion cTARegion = CTAHelper.CTARegion.REGION_OTHER;
        CTAHelper.b(cTARegion, true);
        CTAHelper.a aVar = this.b;
        if (aVar != null) {
            aVar.f(CTAHelper.CTAUserOp.OP_PERMITTED, cTARegion, 0);
        }
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void onCanceled() {
        CTAHelper.d = false;
        Handler handler = CTAHelper.f13463a;
        CTAHelper.d();
        CTAHelper.m(this.f13467a);
        CTAHelper.CTARegion cTARegion = CTAHelper.CTARegion.REGION_OTHER;
        CTAHelper.b(cTARegion, false);
        CTAHelper.a aVar = this.b;
        if (aVar != null) {
            aVar.f(CTAHelper.CTAUserOp.OP_CANCELED, cTARegion, 0);
        }
    }
}
