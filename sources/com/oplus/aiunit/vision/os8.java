package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.oplus.gallery.framework.abilities.scan.manager.CollectorScanType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GalleryScanProgressCollector.kt */
@SourceDebugExtension({"SMAP\nGalleryScanProgressCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryScanProgressCollector.kt\ncom/oplus/gallery/framework/abilities/scan/manager/GalleryScanProgressCollector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,228:1\n1855#2,2:229\n288#2,2:231\n1726#2,3:235\n215#3,2:233\n*S KotlinDebug\n*F\n+ 1 GalleryScanProgressCollector.kt\ncom/oplus/gallery/framework/abilities/scan/manager/GalleryScanProgressCollector\n*L\n50#1:229,2\n133#1:231,2\n168#1:235,3\n142#1:233,2\n*E\n"})
/* loaded from: classes9.dex */
public final class os8 {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f8202a = new LinkedHashMap();
    public final Lazy b;

    /* compiled from: GalleryScanProgressCollector.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<IScanDM> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final IScanDM invoke() {
            return e01.i();
        }
    }

    public os8(Set<? extends CollectorScanType> set) {
        Intrinsics.checkNotNullParameter(set, "targetCollectorScanTypes");
        for (CollectorScanType collectorScanType : set) {
            this.f8202a.put(collectorScanType, new qej(collectorScanType.getWeight(), 7));
        }
        this.b = LazyKt.lazy(a.INSTANCE);
    }

    public static CollectorScanType a(int i) {
        Object obj;
        boolean z;
        Iterator<E> it = CollectorScanType.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((CollectorScanType) obj).getId() == i) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        return (CollectorScanType) obj;
    }

    public final void b(int i, Context context, Integer num) {
        if (num != null) {
            num.intValue();
            kg8.c("GalleryScan.GalleryScanProgressCollector", 3, new ns8(i, a(num.intValue())));
        }
        int c = an8.c();
        if (i == -1) {
            if (!qz1.b()) {
                i = 1;
            } else if (!uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_START_TOP_LEVEL_LEVEL)) {
                i = 4;
            } else if (!an8.j(context)) {
                i = 2;
            } else if (!an8.l()) {
                i = 11;
            } else {
                i = 0;
                if (!an8.m(0, c)) {
                    i = 5;
                }
            }
        }
        ((IScanDM) this.b.getValue()).S(-1);
        Context context2 = null;
        if (i == 0) {
            kg8.c("GalleryScan.GalleryScanProgressCollector", 3, ls8.INSTANCE);
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context2 = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            context2.sendBroadcast(new Intent("com.oplus.gallery.photoeditor.background_scan_success_action"));
            return;
        }
        Intent intent = new Intent("com.oplus.gallery.photoeditor.background_scan_pending_action");
        intent.putExtra("reason_type", i);
        Context context4 = zt4.f13129a;
        if (context4 != null) {
            context2 = context4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        context2.sendBroadcast(intent);
    }
}
