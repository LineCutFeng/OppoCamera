package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.authorizing.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkInterceptor.kt */
@SourceDebugExtension({"SMAP\nWatermarkInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkInterceptor.kt\ncom/oplus/gallery/basebiz/helper/function/restrict/PrivacyPermissionInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,297:1\n29#2:298\n81#3:299\n*S KotlinDebug\n*F\n+ 1 WatermarkInterceptor.kt\ncom/oplus/gallery/basebiz/helper/function/restrict/PrivacyPermissionInterceptor\n*L\n93#1:298\n93#1:299\n*E\n"})
/* loaded from: classes8.dex */
public final class gxh extends fr4 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gxh(Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(function1, "updateUI");
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return new ghd().a();
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new NotificationAction.b(null, null, Integer.valueOf(R$string.authorizing_agree_use_of_privacy_title), Integer.valueOf(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_server_update_and_download_statement), false, Integer.valueOf(R$string.authorizing_option_agree_and_use), Integer.valueOf(R$string.authorizing_option_disagree), null, aVar, 147);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Context applicationContext = activity.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja != null) {
            try {
                bja.r8("authorize_request_server_update_and_download");
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.e(activity);
    }
}
