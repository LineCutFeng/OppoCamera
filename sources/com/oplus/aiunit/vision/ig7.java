package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExplorerTabFragment.kt */
@SourceDebugExtension({"SMAP\nExplorerTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExplorerTabFragment.kt\ncom/oplus/gallery/explorepage/ExplorerTabFragment$showGalleryMapAuthorizingDialog$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,953:1\n29#2:954\n81#3:955\n*S KotlinDebug\n*F\n+ 1 ExplorerTabFragment.kt\ncom/oplus/gallery/explorepage/ExplorerTabFragment$showGalleryMapAuthorizingDialog$1\n*L\n528#1:954\n528#1:955\n*E\n"})
/* loaded from: classes8.dex */
public final class ig7 implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f5479a;
    public final /* synthetic */ Bundle b;

    public ig7(FragmentActivity fragmentActivity, Bundle bundle) {
        this.f5479a = fragmentActivity;
        this.b = bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        GalleryApplication galleryApplication;
        Object obj;
        Activity activity = this.f5479a;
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
            new a7l.a((Object) this.f5479a, this.b, new pkh("router://map/map_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }
    }
}
