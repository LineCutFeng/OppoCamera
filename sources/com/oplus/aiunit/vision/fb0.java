package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AihdUserAgreementInterceptor.kt */
@SourceDebugExtension({"SMAP\nAihdUserAgreementInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AihdUserAgreementInterceptor.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/aihd/AihdUserAgreementInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,56:1\n29#2:57\n81#3:58\n*S KotlinDebug\n*F\n+ 1 AihdUserAgreementInterceptor.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/aihd/AihdUserAgreementInterceptor\n*L\n52#1:57\n52#1:58\n*E\n"})
/* loaded from: classes10.dex */
public final class fb0 extends u8n {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public fb0(android.app.Application r2, kotlin.jvm.functions.Function1 r3, boolean r4) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "updateUI"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.oplus.aiunit.vision.u8n$a$b r0 = new com.oplus.aiunit.vision.u8n$a$b
            if (r4 == 0) goto L_0x0012
            int r4 = com.oplus.gallery.framework.abilities.authorizing.R$string.base_ai_face_hd_dialog_message_with_agreement_and_privacy
            goto L_0x0014
        L_0x0012:
            int r4 = com.oplus.gallery.framework.abilities.authorizing.R$string.base_aihd_dialog_message_with_agreement_and_privacy
        L_0x0014:
            r0.<init>(r4)
            r1.<init>(r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fb0.<init>(android.app.Application, kotlin.jvm.functions.Function1, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        if (bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_aihd", false, 4)) {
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
                yla.C0();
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
