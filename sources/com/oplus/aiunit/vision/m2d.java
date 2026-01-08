package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ModelDownloadScanner.kt */
@SourceDebugExtension({"SMAP\nModelDownloadScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelDownloadScanner.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/ModelDownloadScanner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1855#2,2:176\n1855#2,2:183\n1855#2,2:187\n29#3:178\n29#3:181\n29#3:185\n81#4:179\n81#4:182\n81#4:186\n1#5:180\n*S KotlinDebug\n*F\n+ 1 ModelDownloadScanner.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/ModelDownloadScanner\n*L\n98#1:176,2\n148#1:183,2\n164#1:187,2\n109#1:178\n113#1:181\n163#1:185\n109#1:179\n113#1:182\n163#1:186\n*E\n"})
/* loaded from: classes9.dex */
public final class m2d extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7021a;
    public final a b = new a(this);

    /* compiled from: ModelDownloadScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ m2d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(m2d m2d) {
            super(0);
            this.this$0 = m2d;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (!this.this$0.isCancel() && !this.this$0.isInterrupt()) {
                m2d m2d = this.this$0;
                if (an8.h(m2d.f7021a, false, m2d.mCanScanWhenGalleryRunOnTop)) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m2d(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7021a = context;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: com.oplus.gallery.framework.abilities.download.IDownloadAbility */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.rn$a] */
    public static final void a(m2d m2d, ArrayList arrayList) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        m2d.getClass();
        th = 0;
        if (arrayList.isEmpty()) {
            kg8.l("GalleryScan.ModelDownloadScanner", 3, "downloadParallel, templates is empty, return", th);
            return;
        }
        boolean z = m2d.mCanScanWhenGalleryRunOnTop;
        Context context = m2d.f7021a;
        if (!an8.h(context, false, z)) {
            kg8.l("GalleryScan.ModelDownloadScanner", 3, "downloadParallel, not allow scan, return", th);
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(IDownloadAbility.class);
        } else {
            autoCloseable = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
        if (iDownloadAbility != 0) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    b3d b3d = (b3d) it.next();
                    Integer j4 = iDownloadAbility.j4(IDownloadAbility.Priority.BACKGROUND, th, b3d, false);
                    kg8.b("GalleryScan.ModelDownloadScanner", 3, "downloadParallel, download start, modelTemplate=" + b3d + ", id=" + j4);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(iDownloadAbility, th);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 256;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "ModelDownloadScanner";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v41, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARNING: Can't wrap try/catch for region: R(15:5|(2:105|6)|(2:(1:12)(1:11)|(4:14|15|111|45))|16|(1:18)(1:19)|(1:21)(1:22)|23|(3:95|25|26)|34|35|91|36|44|110|45) */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0162, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x016a, code lost:
        com.oplus.aiunit.vision.kg8.l(r2.d(), 3, r13 + r0.getMessage(), r0);
        r2.e(false);
     */
    @Override // com.oplus.aiunit.vision.vm8
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScan(int r23, com.oplus.aiunit.vision.aej r24) {
        /*
        // Method dump skipped, instructions count: 562
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m2d.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return false;
    }
}
