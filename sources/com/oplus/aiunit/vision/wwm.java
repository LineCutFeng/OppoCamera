package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.travelalbum.client.TravelAlbumClient;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.uwm;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelCoverScanner.kt */
@SourceDebugExtension({"SMAP\nTravelCoverScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelCoverScanner.kt\ncom/oplus/gallery/framework/abilities/scan/travel/TravelCoverScanner\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,244:1\n81#2:245\n81#2:250\n81#2:251\n1549#3:246\n1620#3,3:247\n*S KotlinDebug\n*F\n+ 1 TravelCoverScanner.kt\ncom/oplus/gallery/framework/abilities/scan/travel/TravelCoverScanner\n*L\n102#1:245\n197#1:250\n211#1:251\n128#1:246\n128#1:247,3\n*E\n"})
/* loaded from: classes9.dex */
public final class wwm extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11890a;
    public int b;
    public int c;
    public List<uwm> d = new ArrayList();

    /* compiled from: TravelCoverScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<uwm> $oneScanList;
        final /* synthetic */ List<Boolean> $result;
        final /* synthetic */ List<uwm> $scanList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<uwm> list, List<uwm> list2, List<Boolean> list3) {
            super(0);
            this.$oneScanList = list;
            this.$scanList = list2;
            this.$result = list3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("doScan, oneScanList size:");
            nd5.a(this.$oneScanList, sb, ", scanList:");
            nd5.a(this.$scanList, sb, ", success size:");
            return dic.a(this.$result, sb);
        }
    }

    /* compiled from: TravelCoverScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doScan, not allow cover scan";
        }
    }

    /* compiled from: TravelCoverScanner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ wwm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(wwm wwm) {
            super(0);
            this.this$0 = wwm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.this$0.d, new StringBuilder("isNeedCoverScan, need coverScanList:"));
        }
    }

    /* compiled from: TravelCoverScanner.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$triggerType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, start scan travel cover triggerType:" + this.$triggerType;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wwm(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11890a = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0125  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.axm r29) {
        /*
        // Method dump skipped, instructions count: 704
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wwm.a(com.oplus.aiunit.vision.axm):void");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.util.ArrayList] */
    public final boolean b(String str) {
        Object obj;
        mxm.f7372a.getClass();
        Intrinsics.checkNotNullParameter(str, "version");
        long currentTimeMillis = System.currentTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        String a2 = if3.a(" SELECT local_media._id,local_media._data,local_media.media_type,local_media.media_id,scan_travel._id AS travel_table_id,scan_face.rect_left,scan_face.rect_top,scan_face.rect_right,scan_face.rect_bottom,scan_face.eye_open_width,scan_face.yaw,scan_face.pitch,scan_face.roll FROM local_media INNER JOIN scan_travel ON local_media._data = scan_travel._data INNER JOIN scan_face ON local_media._data = scan_face._data WHERE local_media.invalid = 0  AND local_media.is_trashed = 0  AND scan_travel.model_version != '", str, "' LIMIT 500;");
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = a2;
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            Unit unit = null;
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                objectRef.element = uwm.a.a(cursor2);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.c("TravelDBTableHelper", 3, new wxm(r1));
        }
        kg8.c("TravelDBTableHelper", 3, new xxm(objectRef, 500, str, currentTimeMillis));
        this.d = (List) objectRef.element;
        kg8.H("GalleryScan.TravelCoverScanner", 3, new c(this));
        return !this.d.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return CastModeFlagInfo.MODE_SINGLE_APP_CAST;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "TravelCoverScanner";
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int i, aej aej) {
        boolean z;
        Object obj;
        kg8.H("GalleryScan.TravelCoverScanner", 3, new d(i));
        super.onScan(i, aej);
        Context context = this.f11890a;
        boolean z2 = true;
        int i2 = 0;
        if (an8.i(context, true, false) && !isInterrupt()) {
            axm axm = new axm(context);
            String versionName = ((TravelAlbumClient) axm.b.getValue()).getVersionName();
            if (versionName == null) {
                versionName = "";
            }
            axm.c = versionName;
            kg8.c("TravelCoverSelectApi", 3, new dxm(axm));
            if (!Intrinsics.areEqual(axm.c, "")) {
                z = true;
            } else {
                z = false;
            }
            th = null;
            if (!z) {
                kg8.s("GalleryScan.TravelCoverScanner", 3, th, xwm.INSTANCE, 4);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            markConditionsOnStartScan();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
            m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
            if (m7a != null) {
                try {
                    Boolean l6 = m7a.l6("travel_cover_first_scan", true);
                    if (l6 != null) {
                        z2 = l6.booleanValue();
                    }
                    this.mIsFirstScan = z2;
                    if (z2) {
                        m7a.w2("travel_cover_first_scan", false);
                    }
                    Integer d4 = m7a.d4(0, "travel_cover_scan_count_24h");
                    if (d4 != null) {
                        i2 = d4.intValue();
                    }
                    this.b = i2;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(m7a, th);
                    }
                }
            }
            try {
                Result.Companion companion = Result.Companion;
                if (b(axm.c)) {
                    a(axm);
                }
                kg8.H("GalleryScan.TravelCoverScanner", 3, new ywm(currentTimeMillis, this));
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r10 = Result.m102exceptionOrNullimpl(obj);
            if (r10 != null) {
                kg8.s("GalleryScan.TravelCoverScanner", 3, th, new zwm(r10), 4);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
