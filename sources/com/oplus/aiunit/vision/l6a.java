package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.WorkerThread;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType;
import kotlin.Metadata;

/* compiled from: ICloudSyncDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/l6a;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface l6a {
    void A(FragmentActivity fragmentActivity, CloudUpgradeDialogFromType cloudUpgradeDialogFromType);

    String B0();

    long N();

    void P0();

    void Q();

    void S0(Activity activity);

    void U(Activity activity);

    void W();

    boolean Y0();

    @WorkerThread
    void a1(AppCompatActivity appCompatActivity);

    String c0();

    void s0(Context context);

    void v0(Context context);
}
