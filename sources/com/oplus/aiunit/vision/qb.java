package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.u8n;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIEliminateInterceptors.kt */
@SourceDebugExtension({"SMAP\nAIEliminateInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/ai/AIEliminateUserAgreementInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,186:1\n29#2:187\n81#3:188\n*S KotlinDebug\n*F\n+ 1 AIEliminateInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/ai/AIEliminateUserAgreementInterceptor\n*L\n168#1:187\n168#1:188\n*E\n"})
/* loaded from: classes10.dex */
public final class qb extends u8n {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qb(Application application, Function1 function1) {
        super(application, new u8n.a.C0478a(R$string.authorizing_eliminate_statement, R$string.authorizing_check_details_msg_1, R$string.authorizing_check_details_msg_2), function1);
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        if (bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_ai_eliminate", false, 4)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v8 */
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
                yla.T();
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
