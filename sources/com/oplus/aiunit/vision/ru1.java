package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.hm4;
import com.oplus.aiunit.vision.tpi;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.component.a;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseRemoteModelLoader.kt */
@SourceDebugExtension({"SMAP\nBaseRemoteModelLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseRemoteModelLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/BaseRemoteModelLoader$download$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,174:1\n29#2:175\n81#3:176\n*S KotlinDebug\n*F\n+ 1 BaseRemoteModelLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/BaseRemoteModelLoader$download$1\n*L\n123#1:175\n123#1:176\n*E\n"})
/* loaded from: classes10.dex */
public final class ru1 implements tpi.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qu1 f9625a;
    public final /* synthetic */ hm4.a b;

    public ru1(qu1 qu1, a aVar) {
        this.f9625a = qu1;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r6v10 */
    @Override // com.oplus.aiunit.vision.tpi.b
    public final void a(HashMap<String, qpi> hashMap) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(hashMap, "modelInfoMap");
        qu1 qu1 = this.f9625a;
        qu1.m().e = hashMap.get(qu1.m().f12360a);
        Context applicationContext = qu1.f9166a.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(IDownloadAbility.class);
        } else {
            obj = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) obj;
        if (iDownloadAbility != null) {
            hm4.a aVar = this.b;
            try {
                qu1.c = iDownloadAbility.j4(IDownloadAbility.Priority.FOREGROUND_MAX, aVar, qu1.n(), true);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(iDownloadAbility, th2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void onFailure(int i) {
        t3c.a().postDelayed(new fz2(this.b, 5), 500);
        gf2.a(new StringBuilder("downloadModel, fetch remote model failed, error code = "), i, "BaseRemoteModelLoader", null);
    }
}
