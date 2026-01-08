package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: ICloudSyncDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/s6a;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface s6a {
    void B(WeakReference<? extends Activity> weakReference, String str, ArrayList<String> arrayList);

    void G(Activity activity, DialogInterface.OnDismissListener onDismissListener);

    void V0(Activity activity, boolean z, Function0<Boolean> function0, Function0<Boolean> function02);

    void e1(String str, boolean z);

    boolean f();

    boolean g1(Activity activity);

    boolean k();

    void n0();
}
