package com.oplus.gallery.timelinepage;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.util.Size;
import com.oplus.aiunit.vision.dr4;
import com.oplus.aiunit.vision.e31;
import com.oplus.aiunit.vision.f31;
import com.oplus.aiunit.vision.g31;
import com.oplus.aiunit.vision.gcm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lcm;
import com.oplus.aiunit.vision.mi8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.ro1;
import com.oplus.aiunit.vision.wsl;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yol;
import com.oplus.aiunit.vision.zj3;
import com.oplus.gallery.business_lib.timeline.draw.BaseDecorationDrawer;
import com.oplus.gallery.router_lib.center.BaseAppInit;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: TimelineModule.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/timelinepage/TimelineModule;", "Lcom/oplus/gallery/router_lib/center/BaseAppInit;", "Lcom/oplus/aiunit/vision/mi8;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TimelineModule extends BaseAppInit implements mi8 {
    public yol b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineModule(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "app");
        this.b = new yol(application.getResources().getConfiguration().fontScale, dr4.a(application.getResources().getConfiguration()), dr4.b(application.getResources().getConfiguration()));
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void a(wsl wsl) {
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        wsl.a.a(wsl, "TimelineModule.PickedDayTypesettingSelector", null, null, null, new f31(1), 14);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new lcm(null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void b(Activity activity, wsl wsl, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        if (i == 1 && Intrinsics.areEqual(activity.getIntent().getAction(), "android.intent.action.MAIN")) {
            wsl.a.a(wsl, "preloadBlockSlidingWindow", null, null, null, new g31(this, 9), 14);
        }
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void c(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
        wsl.a.a(bVar, "TimelinePreLoader.preload", null, null, null, new e31(this, 8), 14);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void d(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
        wsl.a.a(bVar, "TimelineModule.supportFeature", null, null, null, new zj3(1), 14);
    }

    @Override // com.oplus.gallery.router_lib.center.BaseAppInit
    public final void f(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        yol yol = this.b;
        yol yol2 = new yol(configuration.fontScale, dr4.a(configuration), dr4.b(configuration));
        this.b = yol2;
        if (!Intrinsics.areEqual(yol, yol2)) {
            kg8.c("TimelineModule", 3, new gcm(yol2, yol));
            Lazy<ConcurrentHashMap<String, Size>> lazy = BaseDecorationDrawer.j;
            kg8.c("BaseDecorationDrawer", 3, ro1.INSTANCE);
            BaseDecorationDrawer.j.getValue().clear();
        }
    }
}
