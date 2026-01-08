package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveCoverProXDRInterceptors.kt */
@SourceDebugExtension({"SMAP\nOliveCoverProXDRInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelInstallConfirmInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,950:1\n29#2:951\n81#3:952\n1#4:953\n*S KotlinDebug\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$ModelInstallConfirmInterceptor\n*L\n195#1:951\n195#1:952\n*E\n"})
/* loaded from: classes10.dex */
public final class cxd extends twd {
    public final Context b;
    public boolean c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cxd(Context context, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        String str;
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        boolean b = NetworkMonitor.b();
        Context context = this.b;
        if (b) {
            this.c = true;
            str = context.getResources().getString(R$string.picture3d_editor_olive_cover_hdr_algorithm_install_dialog_desc_normal) + '\n' + context.getResources().getString(R$string.photoeditorpage_text_common_network_download_hint);
        } else {
            this.c = false;
            str = context.getResources().getString(R$string.picture3d_editor_olive_cover_hdr_algorithm_install_dialog_desc_normal);
            Intrinsics.checkNotNull(str);
        }
        return new xf6(null, context.getResources().getString(R$string.photoeditorpage_olive_cover_hdr_algorithm_install_dialog_title), str, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.base_install), Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_cancel), null, null, aVar, 7795);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Context applicationContext = this.b.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(yla.class);
        } else {
            obj = th;
        }
        yla yla = (yla) obj;
        if (yla != null) {
            try {
                yla.m7(this.c);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th2);
                }
            }
        }
    }
}
