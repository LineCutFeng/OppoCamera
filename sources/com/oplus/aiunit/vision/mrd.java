package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OPOldHiddenCollectionHelper.kt */
@SourceDebugExtension({"SMAP\nOPOldHiddenCollectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OPOldHiddenCollectionHelper.kt\ncom/oplus/gallery/business_lib/model/data/oldhidden/OPOldHiddenCollectionHelper$cloudSyncAuthorizingDialog$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,953:1\n29#2:954\n81#3:955\n*S KotlinDebug\n*F\n+ 1 OPOldHiddenCollectionHelper.kt\ncom/oplus/gallery/business_lib/model/data/oldhidden/OPOldHiddenCollectionHelper$cloudSyncAuthorizingDialog$1\n*L\n878#1:954\n878#1:955\n*E\n"})
/* loaded from: classes8.dex */
public final class mrd implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zrd f7300a;

    public mrd(zrd zrd) {
        this.f7300a = zrd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        GalleryApplication galleryApplication;
        Object obj;
        zrd zrd = this.f7300a;
        Context applicationContext = zrd.f13110a.getApplicationContext();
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
                bja.r8("authorize_cloud_sync");
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        zrd.b(zrd);
    }
}
