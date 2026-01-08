package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CaptionScanner.kt */
@SourceDebugExtension({"SMAP\nCaptionScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionScanner.kt\ncom/oplus/gallery/framework/abilities/scan/caption/CaptionScanner\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,766:1\n29#2:767\n29#2:771\n81#3:768\n81#3:769\n81#3:770\n81#3:772\n81#3:777\n81#3:778\n1855#4,2:773\n1855#4,2:775\n*S KotlinDebug\n*F\n+ 1 CaptionScanner.kt\ncom/oplus/gallery/framework/abilities/scan/caption/CaptionScanner\n*L\n139#1:767\n244#1:771\n139#1:768\n221#1:769\n234#1:770\n244#1:772\n610#1:777\n624#1:778\n384#1:773,2\n523#1:775,2\n*E\n"})
/* loaded from: classes9.dex */
public final class z33 extends vm8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12826a;
    public int b;
    public int c;
    public long e;
    public List<d13> d = new ArrayList();
    public ArrayList f = new ArrayList();

    /* compiled from: CaptionScanner.kt */
    @SourceDebugExtension({"SMAP\nCaptionScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionScanner.kt\ncom/oplus/gallery/framework/abilities/scan/caption/CaptionScanner$doScan$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,766:1\n1549#2:767\n1620#2,3:768\n*S KotlinDebug\n*F\n+ 1 CaptionScanner.kt\ncom/oplus/gallery/framework/abilities/scan/caption/CaptionScanner$doScan$1\n*L\n323#1:767\n323#1:768,3\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<d13> $convertResultList;
        final /* synthetic */ boolean $flushResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, List<d13> list) {
            super(0);
            this.$flushResult = z;
            this.$convertResultList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("doScan, flushResult = ");
            sb.append(this.$flushResult);
            sb.append(", convertResultList = ");
            List<d13> list = this.$convertResultList;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (d13 d13 : list) {
                arrayList.add(Integer.valueOf(d13.m));
            }
            sb.append(arrayList);
            return sb.toString();
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $batchTotalCount;
        final /* synthetic */ long $batchTotalTime;
        final /* synthetic */ z33 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, int i, z33 z33) {
            super(0);
            this.$batchTotalTime = j;
            this.$batchTotalCount = i;
            this.this$0 = z33;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doScan, captionScan batchTotalTime:" + this.$batchTotalTime + ", batchTotalCount:" + this.$batchTotalCount + ", scannedTotalCount:" + this.this$0.c + ", perItemTime:" + (((float) this.$batchTotalTime) / ((float) this.$batchTotalCount)) + "ms";
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<d13> $needDeleteList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ArrayList<d13> arrayList) {
            super(0);
            this.$needDeleteList = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return z53.b(this.$needDeleteList, new StringBuilder("getNeedDeleteList, needDeleteList.size = "));
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ List<Long> $successDeleteList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<Long> list) {
            super(0);
            this.$successDeleteList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$successDeleteList, new StringBuilder("handleDelete, successDeleteList.size = "));
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initEmbeddingAbilityImpl, embeddingAbility is null, return";
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initEmbeddingAbilityImpl, embeddingAbility is downloading, return";
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initEmbeddingAbilityImpl, init embedding engine fail, return";
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $majorVersion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$majorVersion = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("initEmbeddingAbilityImpl, embedding version:"), this.$majorVersion, " is not match, return");
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ z33 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(z33 z33) {
            super(0);
            this.this$0 = z33;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("isNeedCaptionScan, needScanList = ");
            nd5.a(this.this$0.d, sb, ",  needEmbeddingList = ");
            return z53.b(this.this$0.f, sb);
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ int $triggerType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i) {
            super(0);
            this.$triggerType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, start scan caption triggerType:" + this.$triggerType;
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, caption scan end";
        }
    }

    /* compiled from: CaptionScanner.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<Integer, Integer> $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Pair<Integer, Integer> pair) {
            super(0);
            this.$size = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("scanned = ");
            x63.a(this.$size.getFirst(), sb, " unScan = ");
            sb.append(this.$size.getSecond().intValue());
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z33(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12826a = context;
    }

    public static void b(d13 d13) {
        String str;
        String str2;
        for (int i2 = 0; i2 < 4; i2++) {
            String a2 = d13.a(i2);
            Intrinsics.checkNotNullParameter(a2, "text");
            if (!StringsKt.isBlank(d13.a(i2))) {
                if (!(StringsKt__StringsJVMKt.endsWith$default(a2, "。", false, 2, null))) {
                    a2 = a2 + (char) 12290;
                }
                if (i2 == 0) {
                    d13.s = a2;
                } else if (i2 == 1) {
                    d13.t = a2;
                } else if (i2 == 2) {
                    d13.u = a2;
                } else if (i2 == 3) {
                    d13.v = a2;
                }
            }
        }
        if (!Intrinsics.areEqual(d13.w, "")) {
            d13.b("拍摄时间：" + d13.w);
        }
        if (!Intrinsics.areEqual(d13.y, "")) {
            if (!StringsKt.isBlank(d13.w)) {
                str2 = "/拍摄地点：" + d13.y;
            } else {
                str2 = "拍摄地点：" + d13.y;
            }
            d13.b(str2);
        }
        if (Intrinsics.areEqual(d13.z, "")) {
            return;
        }
        if (!StringsKt.isBlank(d13.y)) {
            d13.b("/" + d13.z);
            return;
        }
        if (!StringsKt.isBlank(d13.w)) {
            str = "/拍摄地点：" + d13.z;
        } else {
            str = "拍摄地点：" + d13.z;
        }
        d13.b(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:0x0254  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x0284 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x0229 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x0241 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.l5a r25, java.util.List<com.oplus.aiunit.vision.d13> r26, boolean r27) {
        /*
        // Method dump skipped, instructions count: 1129
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z33.a(com.oplus.aiunit.vision.l5a, java.util.List, boolean):void");
    }

    public final List<d13> c() {
        Object obj;
        Boolean bool;
        Cursor cursor;
        y23.f12368a.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        if (bi8.T()) {
            kg8.c("CaptionScanProviderHelper", 3, new m23(" SELECT scan_caption.local_media_table_id,scan_caption.embedding_version FROM scan_caption LEFT JOIN local_media ON scan_caption.local_media_table_id = local_media._id WHERE local_media._id IS NULL;"));
        }
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = " SELECT scan_caption.local_media_table_id,scan_caption.embedding_version FROM scan_caption LEFT JOIN local_media ON scan_caption.local_media_table_id = local_media._id WHERE local_media._id IS NULL;";
            bool = null;
            aVar.g = null;
            aVar.h = new e93();
            cursor = (Cursor) new gfi(aVar).a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (cursor != null) {
            Intrinsics.checkNotNull(cursor);
            Cursor cursor2 = cursor;
            Cursor cursor3 = cursor2;
            if (cursor3.getCount() == 0) {
                CloseableKt.closeFinally(cursor2, null);
                kg8.c("GalleryScan..CaptionScanner", 3, new c(arrayList));
                return CollectionsKt.toMutableList((Collection) arrayList);
            }
            Boolean valueOf = Boolean.valueOf(arrayList.addAll(y23.a(cursor3)));
            CloseableKt.closeFinally(cursor2, null);
            bool = valueOf;
        }
        obj = Result.m99constructorimpl(bool);
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.m("CaptionScanProviderHelper", 3, r2, new n23(r2));
        }
        kg8.c("CaptionScanProviderHelper", 3, new o23(arrayList, currentTimeMillis));
        kg8.c("GalleryScan..CaptionScanner", 3, new c(arrayList));
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final void d(l5a l5a, List<d13> list) {
        Object obj;
        if (!list.isEmpty()) {
            List<Long> h0 = l5a.h0(list);
            kg8.c("GalleryScan..CaptionScanner", 3, new d(h0));
            y23.f12368a.getClass();
            Intrinsics.checkNotNullParameter(h0, "list");
            if (h0.isEmpty()) {
                kg8.c("CaptionScanProviderHelper", 3, f23.INSTANCE);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    Result.Companion companion = Result.Companion;
                    ld5.a aVar = new ld5.a();
                    aVar.f6623a = 0;
                    aVar.b = 52;
                    aVar.f = m65.E("local_media_table_id", h0);
                    obj = Result.m99constructorimpl(new ld5(aVar).a());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r8 = Result.m102exceptionOrNullimpl(obj);
                if (r8 != null) {
                    kg8.s("CaptionScanProviderHelper", 3, null, new g23(r8), 4);
                }
                kg8.c("CaptionScanProviderHelper", 3, new h23(h0, currentTimeMillis));
            }
            bindSmallCore();
        }
    }

    public final boolean e(l5a l5a) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean z;
        boolean z2;
        int i2;
        String str;
        Context applicationContext = this.f12826a.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(n5a.class);
        } else {
            autoCloseable = null;
        }
        l5a.r5((n5a) autoCloseable);
        if (l5a.G1() == null) {
            kg8.s("GalleryScan..CaptionScanner", 3, null, e.INSTANCE, 4);
            return false;
        }
        n5a G1 = l5a.G1();
        if (G1 == null || !G1.isDownloading()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.s("GalleryScan..CaptionScanner", 3, null, f.INSTANCE, 4);
            return false;
        }
        n5a G12 = l5a.G1();
        if (G12 == null || G12.init()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            kg8.s("GalleryScan..CaptionScanner", 3, null, g.INSTANCE, 4);
            return false;
        }
        n5a G13 = l5a.G1();
        if (G13 != null) {
            i2 = G13.g2();
        } else {
            i2 = 0;
        }
        if (i2 < 103) {
            kg8.s("GalleryScan..CaptionScanner", 3, null, new h(i2), 4);
            return false;
        }
        n5a G14 = l5a.G1();
        if (G14 == null || (str = G14.o()) == null) {
            str = "";
        }
        l5a.T5(str);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r0v45, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r0v70, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v95, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v108, types: [java.util.List, T] */
    /* JADX WARN: Type inference failed for: r3v15, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v121, types: [T, java.util.Map] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x01ff  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x02aa  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0362  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f(com.oplus.aiunit.vision.l5a r18) {
        /*
        // Method dump skipped, instructions count: 983
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z33.f(com.oplus.aiunit.vision.l5a):boolean");
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable, java.lang.String[]] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0078  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(com.oplus.aiunit.vision.v3d r12, boolean r13) {
        /*
        // Method dump skipped, instructions count: 267
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z33.g(com.oplus.aiunit.vision.v3d, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final int getScanType() {
        return AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final String getSceneName() {
        return "CaptionScanner";
    }

    public final void h(boolean z) {
        Context context = this.f12826a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
        if (m7a != null) {
            try {
                m7a.w2("ability_is_support_caption_embedding", z);
                Unit unit = Unit.INSTANCE;
                th = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(m7a, th);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public final void onMonitorRecord(v3d v3d, boolean z) {
        Intrinsics.checkNotNullParameter(v3d, NotificationCompat.CATEGORY_EVENT);
        super.onMonitorRecord(v3d, z);
        g(v3d, true);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:118:0x02c7
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:86)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // com.oplus.aiunit.vision.vm8
    public final void onScan(int r26, com.oplus.aiunit.vision.aej r27) {
        /*
        // Method dump skipped, instructions count: 1261
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z33.onScan(int, com.oplus.aiunit.vision.aej):void");
    }

    @Override // com.oplus.aiunit.vision.vm8
    public final boolean runTaskIsNeedCharging() {
        return true;
    }
}
