package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MapPageJumper.kt */
@SourceDebugExtension({"SMAP\nMapPageJumper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapPageJumper.kt\ncom/oplus/gallery/business_lib/helper/MapPageJumper$showGalleryMapAuthorizingDialog$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,278:1\n29#2:279\n81#3:280\n*S KotlinDebug\n*F\n+ 1 MapPageJumper.kt\ncom/oplus/gallery/business_lib/helper/MapPageJumper$showGalleryMapAuthorizingDialog$1\n*L\n215#1:279\n215#1:280\n*E\n"})
/* loaded from: classes8.dex */
public final class y7c implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f12443a;
    public final /* synthetic */ BaseFragment b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ int[] d;

    public y7c(Activity activity, Bundle bundle, BaseFragment baseFragment, int[] iArr) {
        this.f12443a = activity;
        this.b = baseFragment;
        this.c = bundle;
        this.d = iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v11 */
    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        GalleryApplication galleryApplication;
        Object obj;
        boolean z;
        Activity activity = this.f12443a;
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
                bja.r8("authorize_gallery_map");
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(bja, th2);
                }
            }
        }
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.e(activity);
        if (!bi8.r()) {
            BaseFragment baseFragment = this.b;
            if (baseFragment == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                new a7l.a((Object) this.f12443a, this.c, new pkh("router://map/map_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                return;
            }
            int d = e65.d(activity);
            if (baseFragment != null) {
                TemplateFragment templateFragment = (TemplateFragment) BaseFragment.D2(baseFragment, null, d, new pkh("router://maptravel/maptravel_fragment"), null, null, this.c, this.d, 25);
            }
        }
    }
}
