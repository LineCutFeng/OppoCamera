package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.tpi;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiFilterHelper.kt */
@SourceDebugExtension({"SMAP\nAiFilterHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiFilterHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/common/AiFilterHelper$downloadModel$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,267:1\n29#2:268\n81#3:269\n*S KotlinDebug\n*F\n+ 1 AiFilterHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/aifilter/common/AiFilterHelper$downloadModel$1\n*L\n160#1:268\n160#1:269\n*E\n"})
/* loaded from: classes10.dex */
public final class h10 implements tpi.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mt5 f4883a;

    public h10(mt5 mt5) {
        this.f4883a = mt5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.tpi.b
    public final void a(HashMap<String, qpi> hashMap) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(hashMap, "modelInfoMap");
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        t30 t30 = f10.b;
        w30 w30 = new w30(context, t30);
        t30.e = hashMap.get(t30.f12360a);
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = th;
        }
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(IDownloadAbility.class);
        } else {
            autoCloseable = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
        if (iDownloadAbility != null) {
            mt5 mt5 = this.f4883a;
            try {
                mt5.c = iDownloadAbility.j4(IDownloadAbility.Priority.FOREGROUND_MAX, mt5, w30, true);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(iDownloadAbility, th);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void onFailure(int i) {
        t3c.a().postDelayed(new bm2(this.f4883a, 4), 500);
        kg8.K("AiFilterHelper", "downloadModel, fetch remote model failed, error code = " + i, null);
    }
}
