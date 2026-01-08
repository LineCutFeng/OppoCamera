package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: XqipCacheScanner.kt */
@SourceDebugExtension({"SMAP\nXqipCacheScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipCacheScanner.kt\ncom/oplus/gallery/framework/abilities/scan/xqip/XqipCacheScanner\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,148:1\n17#2,5:149\n22#2:156\n29#3:154\n81#4:155\n*S KotlinDebug\n*F\n+ 1 XqipCacheScanner.kt\ncom/oplus/gallery/framework/abilities/scan/xqip/XqipCacheScanner\n*L\n76#1:149,5\n76#1:156\n80#1:154\n80#1:155\n*E\n"})
/* loaded from: classes9.dex */
public final class z7o extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12878a;
    public final String b = "XQIP-ALL-DISK";
    public int c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z7o(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12878a = context;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return 16384;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "XqipCacheScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final void onInterrupt(int i) {
        super.onInterrupt(i);
        mq.b("onInterrupt reason = ", i, "GalleryScan.XqipCacheScanner", 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int i, aej aej) {
        GalleryApplication galleryApplication;
        Object obj;
        String str;
        super.onScan(i, aej);
        int i2 = 3;
        kg8.G(3, "GalleryScan.XqipCacheScanner", "onScan, start scan xqipcache, triggerType:" + i);
        kg8.G(3, "GalleryScan.XqipCacheScanner", "scan.");
        long currentTimeMillis = System.currentTimeMillis();
        y45 y45 = y45.f12397a;
        int count = y45.c(new Bundle(), "/Local/AllPicture").getCount();
        boolean z = false;
        this.c = 0;
        Context applicationContext = this.f12878a.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(g5a.class);
        } else {
            obj = th;
        }
        g5a g5a = (g5a) obj;
        if (g5a != null) {
            try {
                g5a.g W0 = g5a.W0();
                if (W0 != null) {
                    W0.resume();
                }
                Bundle bundle = new Bundle();
                bundle.putString("path_str", t1l.k1.toString());
                bundle.putInt(RequestParamConstant.RSP_KEY_MODE, 3);
                bundle.putBoolean("is_positive_order", false);
                a c = y45.c(bundle, "/Local/TimelineAlbum");
                int i3 = 0;
                while (true) {
                    if (!isCancel() && !isInterrupt() && an8.h(this.mContext, true, this.mCanScanWhenGalleryRunOnTop)) {
                        z = true;
                    }
                    kg8.b("GalleryScan.XqipCacheScanner", i2, "isReadyContinue = " + z);
                    str = this.b;
                    if (!z || i3 >= 20000 || this.c >= count) {
                        break;
                    }
                    int i4 = this.c;
                    IntRange intRange = new IntRange(i4, i4 + 1000);
                    kg8.b("GalleryScan.XqipCacheScanner", i2, "scan scanRange=" + intRange + ", totalCount=" + count);
                    g5a.g W02 = g5a.W0();
                    if (W02 != null) {
                        W02.b(str, new av2(new WeakReference(c), intRange, null, StorageType.DISK_ONLY, false, 4));
                    }
                    this.c += 1000;
                    i3 += 1000;
                    z = false;
                    i2 = 3;
                }
                g5a.g W03 = g5a.W0();
                if (W03 != null) {
                    W03.d(str);
                }
                g5a.g W04 = g5a.W0();
                if (W04 != null) {
                    W04.destroy();
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        kg8.G(3, "GalleryScan.XqipCacheScanner", lp6.a("scan end. cost = ", System.currentTimeMillis() - currentTimeMillis, " ms"));
        kg8.G(3, "GalleryScan.XqipCacheScanner", "onScan, scan xqipcache, end");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
