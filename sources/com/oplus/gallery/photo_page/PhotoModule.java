package com.oplus.gallery.photo_page;

import android.app.Activity;
import android.app.Application;
import com.oplus.aiunit.vision.a21;
import com.oplus.aiunit.vision.gfg;
import com.oplus.aiunit.vision.hfg;
import com.oplus.aiunit.vision.iq2;
import com.oplus.aiunit.vision.mi8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.ski;
import com.oplus.aiunit.vision.sye;
import com.oplus.aiunit.vision.wsl;
import com.oplus.gallery.router_lib.center.BaseAppInit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoModule.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/PhotoModule;", "Lcom/oplus/gallery/router_lib/center/BaseAppInit;", "Lcom/oplus/aiunit/vision/mi8;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoModule.kt\ncom/oplus/gallery/photo_page/PhotoModule\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n29#2:201\n29#2:204\n29#2:206\n29#2:208\n81#3:202\n81#3:205\n81#3:207\n81#3:209\n1#4:203\n*S KotlinDebug\n*F\n+ 1 PhotoModule.kt\ncom/oplus/gallery/photo_page/PhotoModule\n*L\n194#1:201\n106#1:204\n126#1:206\n134#1:208\n194#1:202\n106#1:205\n126#1:207\n134#1:209\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoModule extends BaseAppInit implements mi8 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoModule(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "app");
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void a(wsl wsl) {
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        wsl.a.a(wsl, "PhotoModule.featureInit", null, null, null, new gfg(0), 14);
        wsl.a.a(wsl, "PhotoModule.fastCShot", null, null, null, new hfg(), 14);
        wsl.a.a(wsl.a.a(wsl, "PhotoModule.AIUnitConfigInit", null, null, null, new sye(this, 5), 14), "registerLifecycleListener", null, null, null, new iq2(this, 1), 14);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void b(Activity activity, wsl wsl, int i) {
        mi8.a.a(activity, wsl);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void c(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
        wsl.a.a(bVar, "PhotoModule", null, null, null, new ski(this, 3), 14);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void d(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
        wsl.a.a(bVar, "PhotoModule.authInit", null, null, null, new a21(this, 6), 14);
    }
}
