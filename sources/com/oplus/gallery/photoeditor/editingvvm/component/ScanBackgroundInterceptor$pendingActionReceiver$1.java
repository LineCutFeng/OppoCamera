package com.oplus.gallery.photoeditor.editingvvm.component;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.bk3;
import com.oplus.aiunit.vision.cmd;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m6;
import com.oplus.aiunit.vision.n6;
import com.oplus.aiunit.vision.t3c;
import com.oplus.aiunit.vision.wn4;
import com.oplus.aiunit.vision.xdj;
import com.oplus.aiunit.vision.ydj;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelInterceptors.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/component/ScanBackgroundInterceptor$pendingActionReceiver$1", "Landroid/content/BroadcastReceiver;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ScanBackgroundInterceptor$pendingActionReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ScanBackgroundInterceptor f14788a;

    /* compiled from: ModelInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $action;
        final /* synthetic */ ScanBackgroundInterceptor this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, ScanBackgroundInterceptor scanBackgroundInterceptor) {
            super(0);
            this.$action = str;
            this.this$0 = scanBackgroundInterceptor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onReceive action:" + this.$action + " isCanceled: " + this.this$0.b;
        }
    }

    public ScanBackgroundInterceptor$pendingActionReceiver$1(ScanBackgroundInterceptor scanBackgroundInterceptor) {
        this.f14788a = scanBackgroundInterceptor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        hca.a<Bundle, Unit> aVar;
        int intExtra;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        ScanBackgroundInterceptor scanBackgroundInterceptor = this.f14788a;
        kg8.c("ScanBackgroundInterceptor", 3, new a(str, scanBackgroundInterceptor));
        if (str != null) {
            switch (str.hashCode()) {
                case -1349799808:
                    if (str.equals("com.oplus.gallery.photoeditor.background_scan_success_action")) {
                        al2.b(new StringBuilder("[onScanSuccess] isCanceled: "), scanBackgroundInterceptor.b, "ScanBackgroundInterceptor", 3);
                        if (!scanBackgroundInterceptor.b && (aVar = scanBackgroundInterceptor.e) != null) {
                            t3c.a().postDelayed(new wn4(new xdj(R$string.photoeditorpage_best_take_background_scanning_finish, scanBackgroundInterceptor, null), 4), 2000);
                            scanBackgroundInterceptor.e();
                            Bundle param = aVar.getParam();
                            param.putBoolean("background_scan", true);
                            aVar.a(param);
                            return;
                        }
                        return;
                    }
                    return;
                case 6668585:
                    if (str.equals("com.oplus.gallery.photoeditor.background_scan_manual_pending_action")) {
                        scanBackgroundInterceptor.d();
                        return;
                    }
                    return;
                case 411711596:
                    if (str.equals("com.oplus.gallery.photoeditor.background_scan_pending_action")) {
                        int i = -1;
                        if (intent != null) {
                            scanBackgroundInterceptor.getClass();
                            i = intent.getIntExtra("reason_type", -1);
                        }
                        scanBackgroundInterceptor.b();
                        kg8.b("ScanBackgroundInterceptor", 3, "[postCancelNotification]");
                        t3c.a().postDelayed(new bk3(scanBackgroundInterceptor, 7), 1000);
                        m6 m6Var = n6.f7447a;
                        n6.a(CollectionsKt.listOf(Integer.valueOf(i)));
                        n6.b(2);
                        hca.a<Bundle, Unit> aVar2 = scanBackgroundInterceptor.e;
                        if (aVar2 != null) {
                            kg8.b("ScanBackgroundInterceptor", 3, "[onScanFailForReason] fail");
                            if (i == 1) {
                                scanBackgroundInterceptor.c(aVar2, Integer.valueOf(R$string.photoeditorpage_best_take_background_scanning_stop), Integer.valueOf(R$string.photoeditorpage_best_take_background_scanning_stop_low_battery));
                                return;
                            } else if (i != 4) {
                                scanBackgroundInterceptor.c(aVar2, Integer.valueOf(R$string.photoeditorpage_best_take_scanning_stop_error), null);
                                return;
                            } else {
                                scanBackgroundInterceptor.c(aVar2, Integer.valueOf(R$string.photoeditorpage_best_take_background_scanning_stop), Integer.valueOf(R$string.photoeditorpage_best_take_background_scanning_stop_high_temp));
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                case 2116807975:
                    if (str.equals("com.oplus.gallery.photoeditor.background_scan_loading_action")) {
                        al2.b(new StringBuilder("[onScanning] isCanceled: "), scanBackgroundInterceptor.b, "ScanBackgroundInterceptor", 3);
                        if (!scanBackgroundInterceptor.b && scanBackgroundInterceptor.d != (intExtra = intent.getIntExtra("scan_progress", 0)) && intExtra > 4) {
                            scanBackgroundInterceptor.d = intExtra;
                            int i2 = R$string.photoeditorpage_best_take_background_scanning_in_progress;
                            if (scanBackgroundInterceptor.b) {
                                kg8.G(3, "ScanBackgroundInterceptor", "[postProgressNotification] failed, isCancel = true.");
                                return;
                            }
                            Context context2 = scanBackgroundInterceptor.f14787a;
                            String string = context2.getString(i2, Integer.valueOf(intExtra));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            cmd.b(context2, "scan", 1001, "scan_notification_tag", new ydj(scanBackgroundInterceptor, string, intExtra));
                            return;
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }
}
