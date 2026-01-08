package com.oplus.gallery.widgetpage;

import android.app.Activity;
import android.app.Application;
import com.oplus.aiunit.vision.mi8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.wsl;
import com.oplus.aiunit.vision.y2o;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.router_lib.center.BaseAppInit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: WidgetModule.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/widgetpage/WidgetModule;", "Lcom/oplus/gallery/router_lib/center/BaseAppInit;", "Lcom/oplus/aiunit/vision/mi8;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class WidgetModule extends BaseAppInit implements mi8 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetModule(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "app");
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void a(wsl wsl) {
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new y2o(this, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void b(Activity activity, wsl wsl, int i) {
        mi8.a.a(activity, wsl);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void c(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void d(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
    }
}
