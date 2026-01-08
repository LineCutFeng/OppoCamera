package com.oplus.gallery.business_lib.api;

import android.app.Activity;
import androidx.annotation.WorkerThread;
import com.coloros.gallery3d.app.MainActivity;
import com.oplus.aiunit.vision.IntentSenderNotifier;
import com.oplus.aiunit.vision.fb2;
import com.oplus.aiunit.vision.gb2;
import com.oplus.aiunit.vision.hb2;
import com.oplus.aiunit.vision.ya2;
import com.oplus.gallery.business_lib.cloudsync.EntryPoint;
import com.oplus.gallery.business_lib.helper.g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: ICloudSyncPageDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/api/ICloudSyncPageDM;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface ICloudSyncPageDM {
    void a(IntentSenderNotifier intentSenderNotifier, List list, ya2.a aVar, ya2.b bVar);

    void b(IntentSenderNotifier intentSenderNotifier, gb2 gb2, fb2 fb2, g0 g0Var);

    void c(Activity activity, EntryPoint entryPoint);

    void d(IntentSenderNotifier intentSenderNotifier, List list, gb2 gb2, fb2 fb2, g0 g0Var, hb2 hb2);

    Integer e();

    @WorkerThread
    void f(MainActivity mainActivity, IntentSenderNotifier intentSenderNotifier, Function1 function1);

    Boolean g();

    Boolean h();
}
