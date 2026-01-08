package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveCoverProXDRInterceptors.kt */
@SourceDebugExtension({"SMAP\nOliveCoverProXDRInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$PrivacyInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,950:1\n29#2:951\n29#2:953\n81#3:952\n81#3:954\n*S KotlinDebug\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$PrivacyInterceptor\n*L\n239#1:951\n247#1:953\n239#1:952\n247#1:954\n*E\n"})
/* loaded from: classes10.dex */
public final class gxd extends twd {
    public final Context b;
    public final String c = "authorize_request_server_update_and_download";
    public final int d = R$string.authorizing_request_server_update_and_download_statement;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gxd(Context context, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(bundle, "param");
        Context applicationContext = this.b.getApplicationContext();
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
        boolean z = true;
        if (bja == null) {
            return true;
        }
        try {
            Boolean A1 = bja.A1(this.c);
            if (A1 != null) {
                z = A1.booleanValue();
            }
            return z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new vwh(this.d, aVar);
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
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja != null) {
            try {
                bja.r8(this.c);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        vid.h(true);
    }
}
