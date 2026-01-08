package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.cloudkit.libsync.push.CloudPushMessage;
import com.oplus.aiunit.vision.gn3;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkUiBeanId;
import com.oplus.log.Logger;
import com.oplus.tbl.exoplayer2.source.dash.DashMediaSource;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class dl3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3317a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dl3(Object obj, int i) {
        this.f3317a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3317a;
        Object obj = this.b;
        switch (i) {
            case 0:
                String str = "push_report_from_" + ((Context) obj).getPackageName();
                if (!TextUtils.isEmpty(str)) {
                    gn3 gn3 = gn3.a.f4663a;
                    Logger logger = gn3.f4662a;
                    if (logger == null) {
                        Log.e("CloudNearLog", "reportUpload logger = null");
                        return;
                    }
                    if (logger != null) {
                        logger.flush(true);
                    }
                    Log.i("CloudNearLog", "reportUpload reportReason:" + str + ", hour604800000, useWifi:false, businessType:cloudkit");
                    gn3.f4662a.setReporterListener(new fn3());
                    long currentTimeMillis = System.currentTimeMillis();
                    gn3.f4662a.reportUpload(CloudPushMessage.VALUE_MESSAGE_CHANNEL, "", currentTimeMillis - 604800000, currentTimeMillis, false, "", "1777", str, "n0t34G6hsikggdUegKjZMDUf58TJmd8f");
                    return;
                }
                throw new NullPointerException("reportUpload failed, reportReason is empty ");
            case 1:
                WatermarkSection watermarkSection = (WatermarkSection) obj;
                doj doj = WatermarkSection.X;
                Intrinsics.checkNotNullParameter(watermarkSection, "this$0");
                gmd<Unit> gmd = watermarkSection.T;
                if (gmd != null) {
                    gmd.a(new w0o(WatermarkUiBeanId.ON_EDITOR_CONFIG_CHANGE, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217726));
                    return;
                }
                return;
            default:
                ((DashMediaSource) obj).lambda$new$0();
                return;
        }
    }
}
