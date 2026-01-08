package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ICloudSyncDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/q6a;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface q6a {
    boolean C0(int i);

    void H(boolean z, String str);

    @WorkerThread
    void Q0(List<String> list);

    void R(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener);

    Boolean T();

    void V(wmc wmc);

    void W0();

    @WorkerThread
    boolean a0(String str);

    SyncStateInfo k0(Context context, int i);

    void p0(String str);

    @WorkerThread
    void q(List<String> list);

    void t(String str, String str2);

    void w0(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener);

    void x0(String str, boolean z);
}
