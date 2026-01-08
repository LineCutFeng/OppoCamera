package com.oplus.gallery.photoeditor.editingvvm.component;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.t3c;
import com.oplus.aiunit.vision.wdj;
import com.oplus.aiunit.vision.wn4;
import com.oplus.aiunit.vision.xdj;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ModelInterceptors.kt */
@SourceDebugExtension({"SMAP\nModelInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/ScanBackgroundInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1080:1\n1#2:1081\n*E\n"})
/* loaded from: classes10.dex */
public final class ScanBackgroundInterceptor implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14787a;
    public boolean b;
    public wdj c;
    public int d;
    public hca.a<Bundle, Unit> e;
    public final ScanBackgroundInterceptor$pendingActionReceiver$1 f = new ScanBackgroundInterceptor$pendingActionReceiver$1(this);

    public ScanBackgroundInterceptor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14787a = context;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Intrinsics.checkNotNullParameter(zfi, "chain");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.oplus.gallery.photoeditor.background_scan_pending_action");
        intentFilter.addAction("com.oplus.gallery.photoeditor.background_scan_manual_pending_action");
        intentFilter.addAction("com.oplus.gallery.photoeditor.background_scan_success_action");
        intentFilter.addAction("com.oplus.gallery.photoeditor.background_scan_loading_action");
        kg8.b("ScanBackgroundInterceptor", 3, "[registerBroadcastReceiver]");
        nf2.f7573a.getClass();
        nf2.f(this.f14787a, this.f, intentFilter, "com.oppo.gallery3d.self.component.safe.permission");
        wdj wdj = new wdj(this, zfi);
        NetworkMonitor.a(wdj);
        this.c = wdj;
        this.e = zfi;
        kg8.b("ScanBackgroundInterceptor", 3, "[ScanBackgroundInterceptor] intercept");
        return Unit.INSTANCE;
    }

    public final void b() {
        kg8.e("ScanBackgroundInterceptor", "[cancelScan]", null);
        this.b = true;
        wdj wdj = this.c;
        if (wdj != null) {
            NetworkMonitor.f(wdj);
        }
        this.c = null;
        e();
    }

    public final void c(hca.a<Bundle, Unit> aVar, Integer num, Integer num2) {
        if (num != null) {
            t3c.a().postDelayed(new wn4(new xdj(num.intValue(), this, num2), 4), 2000);
        }
        e();
        aVar.b(aVar.getParam());
    }

    public final void d() {
        kg8.b("ScanBackgroundInterceptor", 3, "[onScanFailForManualCancel] isCanceled: " + this.b);
        IScanDM i = e01.i();
        i.i();
        i.S(-1);
        b();
        hca.a<Bundle, Unit> aVar = this.e;
        if (aVar != null) {
            kg8.b("ScanBackgroundInterceptor", 3, "[onScanFailForManualCancel] fail");
            c(aVar, Integer.valueOf(R$string.photoeditorpage_best_take_background_scanning_stop), null);
        }
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
        d();
        wdj wdj = this.c;
        if (wdj != null) {
            NetworkMonitor.f(wdj);
        }
        this.c = null;
        kg8.b("ScanBackgroundInterceptor", 3, "[ScanBackgroundInterceptor] destroy");
    }

    public final void e() {
        kg8.b("ScanBackgroundInterceptor", 3, "[unregisterBroadcastReceiver]");
        nf2.f7573a.getClass();
        nf2.i(this.f14787a, this.f);
    }
}
