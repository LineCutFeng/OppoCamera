package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.rn;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInterceptor.kt */
/* loaded from: classes8.dex */
public final class nqn implements rn.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hca.a<Bundle, Unit> f7726a;
    public final /* synthetic */ oqn b;

    /* compiled from: WatermarkInterceptor.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7727a;

        static {
            int[] iArr = new int[ProcessResultCode.values().length];
            try {
                iArr[ProcessResultCode.FAIL_DOWNLOAD_WIFI_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProcessResultCode.FAIL_DOWNLOAD_RESULT_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7727a = iArr;
        }
    }

    public nqn(zfi zfi, oqn oqn) {
        this.f7726a = zfi;
        this.b = oqn;
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void c(c5i c5i) {
        int i;
        Intrinsics.checkNotNullParameter(c5i, "result");
        kg8.l("WatermarkDownloadInterceptor", 3, "[onFailure] RestrictWatermark.json: FAILURE, result: " + c5i, null);
        oqn oqn = this.b;
        if (!oqn.f8172a) {
            int i2 = a.f7727a[c5i.f2652a.ordinal()];
            if (i2 == 1 || i2 == 2) {
                i = R$string.picture_editor_toast_download_fail_and_check_network;
            } else {
                i = R$string.picture_editor_toast_download_fail;
            }
            oqn.c.invoke(new NotificationAction.ToastAction(Integer.valueOf(i), null, null, 6));
        }
        hca.a<Bundle, Unit> aVar = this.f7726a;
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onCancel() {
        kg8.G(3, "WatermarkDownloadInterceptor", "[onCancel] RestrictWatermark.json: CANCEL");
        hca.a<Bundle, Unit> aVar = this.f7726a;
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onProgress(int i) {
        if (bi8.H()) {
            mq.b("[onProgress] RestrictWatermark.json: PROGRESS, progress: ", i, "WatermarkDownloadInterceptor", 3);
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onStart() {
        kg8.b("WatermarkDownloadInterceptor", 3, "[onStart] RestrictWatermark.json: START");
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onSuccess() {
        kg8.b("WatermarkDownloadInterceptor", 3, "[onSuccess] RestrictWatermark.json: SUCCESS");
        hca.a<Bundle, Unit> aVar = this.f7726a;
        aVar.proceed(aVar.getParam());
    }
}
