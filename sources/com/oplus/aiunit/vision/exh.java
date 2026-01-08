package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UiFlowInterceptors.kt */
@SourceDebugExtension({"SMAP\nUiFlowInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiFlowInterceptors.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/PrivacyInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,428:1\n29#2:429\n29#2:433\n81#3:430\n81#3:434\n1855#4,2:431\n1855#4,2:435\n*S KotlinDebug\n*F\n+ 1 UiFlowInterceptors.kt\ncom/oplus/gallery/basebiz/uiflowinterceptor/PrivacyInterceptor\n*L\n153#1:429\n168#1:433\n153#1:430\n168#1:434\n155#1:431,2\n170#1:435,2\n*E\n"})
/* loaded from: classes8.dex */
public final class exh extends fr4 {
    public final Context b;
    public final List<String> c;
    public final int d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public exh(Context context, List<String> list, int i, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "privacyList");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = context;
        this.c = list;
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r4v4. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        GalleryApplication galleryApplication;
        Object obj;
        boolean z;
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
        if (bja == null) {
            return true;
        }
        try {
            for (String str : this.c) {
                Boolean A1 = bja.A1(str);
                if (A1 != null) {
                    z = A1.booleanValue();
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (!z) {
                    return false;
                }
            }
            return true;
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
    /* JADX DEBUG: Type inference failed for r2v4. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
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
                for (String str : this.c) {
                    bja.r8(str);
                }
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
