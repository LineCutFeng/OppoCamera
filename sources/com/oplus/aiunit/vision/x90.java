package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AihdFunctionalExperienceInterceptor.kt */
@SourceDebugExtension({"SMAP\nAihdFunctionalExperienceInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AihdFunctionalExperienceInterceptor.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/aihd/AihdFunctionalExperienceInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,69:1\n29#2:70\n81#3:71\n*S KotlinDebug\n*F\n+ 1 AihdFunctionalExperienceInterceptor.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/aihd/AihdFunctionalExperienceInterceptor\n*L\n65#1:70\n65#1:71\n*E\n"})
/* loaded from: classes10.dex */
public final class x90 extends fr4 {
    public final Context b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x90(Application application, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = application;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        if (!bq4.e("is_region_cn", false, 6) || bq4.e("use_ai_hd_functional_experience", false, 4)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        int i = R$string.base_aihd_dialog_title_functional_experience_description;
        int i2 = com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_aihd;
        Context context = this.b;
        return new xf6(null, context.getString(i, context.getString(i2)), context.getString(R$string.base_aihd_dialog_message_functional_experience_description, context.getString(i2)), null, null, false, Integer.valueOf(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use), Integer.valueOf(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree), null, null, aVar, 7795);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v8 */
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
                yla.e1();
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
