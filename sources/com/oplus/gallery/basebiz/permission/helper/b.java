package com.oplus.gallery.basebiz.permission.helper;

import android.content.DialogInterface;
import android.os.Handler;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.txh;
import com.oplus.aiunit.vision.yt4;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CTAHelper.kt */
/* loaded from: classes8.dex */
public final class b implements txh {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseActivity f13468a;
    public final /* synthetic */ CTAHelper.a b;

    /* compiled from: CTAHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkIntegratePermission onDialogShow] isIntegratePermissionDialogShowing is true";
        }
    }

    public b(BaseActivity baseActivity, CTAHelper.a aVar) {
        this.f13468a = baseActivity;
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
        kg8.i("CTAHelper", a.INSTANCE, 2);
        CTAHelper.c = true;
        Handler handler = CTAHelper.f13463a;
        CTAHelper.d();
        BaseActivity baseActivity = this.f13468a;
        if (yt4.c(baseActivity)) {
            CTAHelper.a(baseActivity);
        }
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void d(DialogInterface dialogInterface) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        this.f13468a.finish();
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void e() {
        CTAHelper.c = false;
        Handler handler = CTAHelper.f13463a;
        CTAHelper.d();
        CTAHelper.m(this.f13468a);
        CTAHelper.CTARegion cTARegion = CTAHelper.CTARegion.REGION_CHINA;
        CTAHelper.b(cTARegion, true);
        CTAHelper.a aVar = this.b;
        if (aVar != null) {
            aVar.f(CTAHelper.CTAUserOp.OP_PERMITTED, cTARegion, 0);
        }
    }

    @Override // com.oplus.aiunit.vision.txh
    public final void onCanceled() {
        CTAHelper.c = false;
        Handler handler = CTAHelper.f13463a;
        CTAHelper.d();
        CTAHelper.m(this.f13468a);
        CTAHelper.CTARegion cTARegion = CTAHelper.CTARegion.REGION_CHINA;
        CTAHelper.b(cTARegion, false);
        CTAHelper.a aVar = this.b;
        if (aVar != null) {
            aVar.f(CTAHelper.CTAUserOp.OP_CANCELED, cTARegion, 0);
        }
    }
}
