package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.u8n;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorNotificationActions.kt */
@SourceDebugExtension({"SMAP\nEditorNotificationActions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorNotificationActions.kt\ncom/oplus/gallery/photoeditor/editingvvm/notification/AIFuncExportPrivacyInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,408:1\n29#2:409\n81#3:410\n*S KotlinDebug\n*F\n+ 1 EditorNotificationActions.kt\ncom/oplus/gallery/photoeditor/editingvvm/notification/AIFuncExportPrivacyInterceptor\n*L\n110#1:409\n110#1:410\n*E\n"})
/* loaded from: classes10.dex */
public final class wb extends u8n {
    public final String d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wb(Context context, String str, int i, Function1<? super NotificationAction, Unit> function1) {
        super(context, new u8n.a.C0478a(i, R$string.authorizing_check_details_msg_1, R$string.authorizing_check_details_msg_2), function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "configId");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.d = str;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        if (bq4.e("is_region_cn", false, 6) || bq4.e(this.d, false, 4)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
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
                yla.g0(this.d);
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
