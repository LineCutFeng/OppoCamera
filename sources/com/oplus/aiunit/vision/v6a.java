package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import kotlin.Metadata;

/* compiled from: ICloudSyncDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/v6a;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface v6a {

    /* compiled from: ICloudSyncDM.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    void E(OnCloudSwitchListener onCloudSwitchListener);

    boolean I();

    void J();

    boolean L();

    void L0(boolean z);

    void T0(OnCloudSwitchListener onCloudSwitchListener);

    boolean U0();

    void X(boolean z);

    boolean Z();

    boolean b1();

    boolean e();

    boolean g();

    void h();

    boolean i1();

    boolean m();

    void n(Activity activity, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2);

    void o(Context context, Bundle bundle, boolean z);

    void r(boolean z);

    void r0(boolean z);

    @WorkerThread
    boolean t0();

    boolean u();

    boolean y();

    Boolean z();
}
