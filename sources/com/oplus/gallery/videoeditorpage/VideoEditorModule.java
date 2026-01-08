package com.oplus.gallery.videoeditorpage;

import android.app.Activity;
import android.app.Application;
import com.oplus.aiunit.vision.d73;
import com.oplus.aiunit.vision.mi8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.wsl;
import com.oplus.gallery.router_lib.center.BaseAppInit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEditorModule.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/VideoEditorModule;", "Lcom/oplus/gallery/router_lib/center/BaseAppInit;", "Lcom/oplus/aiunit/vision/mi8;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class VideoEditorModule extends BaseAppInit implements mi8 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditorModule(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "app");
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void a(wsl wsl) {
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        wsl.a.a(wsl, "VideoEditorModule", null, null, null, new d73(this, 7), 14);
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
