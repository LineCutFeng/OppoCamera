package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoParser.kt */
@SourceDebugExtension({"SMAP\nVideoParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoParser.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/VideoParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Uri.kt\nandroidx/core/net/UriKt\n+ 6 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,554:1\n1855#2,2:555\n1855#2,2:557\n1855#2,2:567\n1747#2,3:569\n526#3:559\n511#3,6:560\n526#3:581\n511#3,6:582\n1#4:566\n29#5:572\n45#6,4:573\n45#6,4:577\n125#7:588\n152#7,3:589\n*S KotlinDebug\n*F\n+ 1 VideoParser.kt\ncom/oplus/gallery/videoeditorpage/video/business/input/VideoParser\n*L\n150#1:555,2\n153#1:557,2\n281#1:567,2\n295#1:569,3\n173#1:559\n173#1:560,6\n526#1:581\n526#1:582,6\n381#1:572\n398#1:573,4\n402#1:577,4\n527#1:588\n527#1:589,3\n*E\n"})
/* loaded from: classes11.dex */
public final class tgn {
    public static final a e = new a();
    public static volatile tgn f;

    /* renamed from: a  reason: collision with root package name */
    public ch6 f10348a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final Lazy c = LazyKt.lazy(i.INSTANCE);
    public qom d;

    /* compiled from: VideoParser.kt */
    /* loaded from: classes11.dex */
    public static final class a {
        public final tgn a() {
            tgn tgn = tgn.f;
            if (tgn == null) {
                synchronized (this) {
                    tgn = tgn.f;
                    if (tgn == null) {
                        tgn = new tgn();
                        tgn.f = tgn;
                    }
                }
            }
            return tgn;
        }
    }

    /* compiled from: VideoParser.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkSupportEditVideo] not support software decode";
        }
    }

    /* compiled from: VideoParser.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkSupportEditVideo] not support frame interval";
        }
    }

    /* compiled from: VideoParser.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isHlgEncode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$isHlgEncode = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkSupportEditVideo] isSupportHlgEncode isHlgEncode: " + this.$isHlgEncode;
        }
    }

    /* compiled from: VideoParser.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ String $codecType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.$codecType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkSupportEditVideo] not support hdr edit. codecType: " + this.$codecType;
        }
    }

    /* compiled from: VideoParser.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $is10bitDecode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z) {
            super(0);
            this.$is10bitDecode = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkSupportEditVideo] isSupport10bitDecode is10bitDecode: " + this.$is10bitDecode;
        }
    }

    /* compiled from: VideoParser.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkSupportEditVideo] not support 10Bit video";
        }
    }

    /* compiled from: VideoParser.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $supportType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Ref.IntRef intRef) {
            super(0);
            this.$supportType = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSupportVideoType, supportType: " + this.$supportType.element;
        }
    }

    /* compiled from: VideoParser.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_uhdr_edit", false, 6));
        }
    }

    public final void a(String str) {
        boolean z;
        egn egn;
        MeicamTimeline t;
        List<? extends spa> videoTrackList;
        spa spa;
        List<ipa> s;
        Intrinsics.checkNotNullParameter(str, "filePath");
        ch6 ch6 = this.f10348a;
        Object obj = null;
        if (!(ch6 == null || (t = ch6.t()) == null || (videoTrackList = t.getVideoTrackList()) == null || (spa = (spa) CollectionsKt.firstOrNull((List<? extends Object>) videoTrackList)) == null || (s = spa.s()) == null)) {
            Iterator<T> it = s.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((ipa) next).O0(), str)) {
                    obj = next;
                    break;
                }
            }
            obj = (ipa) obj;
        }
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && (egn = (egn) this.b.get(str)) != null) {
            egn.k = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0077, code lost:
        if (r12.contains(8192) != false) goto L_0x0079;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c2  */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(java.lang.String r10, java.lang.String r11, java.util.List<java.lang.Integer> r12) {
        /*
            r9 = this;
            com.oplus.aiunit.vision.ch6 r0 = r9.f10348a
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x001d
            android.content.Context r4 = com.oplus.aiunit.vision.zt4.f13129a
            if (r4 == 0) goto L_0x000c
            goto L_0x0012
        L_0x000c:
            java.lang.String r4 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r4 = r1
        L_0x0012:
            r4.getApplicationContext()
            boolean r0 = r0.i(r10)
            if (r0 != r2) goto L_0x001d
            r0 = r2
            goto L_0x001e
        L_0x001d:
            r0 = r3
        L_0x001e:
            r4 = 4
            r5 = 3
            java.lang.String r6 = "VideoParser"
            if (r0 != 0) goto L_0x002a
            com.oplus.aiunit.vision.tgn$b r9 = com.oplus.aiunit.vision.tgn.b.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r6, r5, r1, r9, r4)
            return r3
        L_0x002a:
            com.oplus.aiunit.vision.ch6 r9 = r9.f10348a
            if (r9 == 0) goto L_0x0033
            int r9 = r9.G(r10)
            goto L_0x0034
        L_0x0033:
            r9 = r3
        L_0x0034:
            r10 = 300(0x12c, float:4.2E-43)
            if (r9 <= r10) goto L_0x003e
            com.oplus.aiunit.vision.tgn$c r9 = com.oplus.aiunit.vision.tgn.c.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r6, r5, r1, r9, r4)
            return r3
        L_0x003e:
            java.lang.String r9 = "is_support_hlg_encode"
            boolean r9 = com.oplus.aiunit.vision.bq4.e(r9, r3, r4)
            com.oplus.aiunit.vision.tgn$d r10 = new com.oplus.aiunit.vision.tgn$d
            r10.<init>(r9)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r10)
            java.lang.String r10 = "codecType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r10)
            java.lang.String r10 = "video/dolby-vision"
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            r0 = 8192(0x2000, float:1.148E-41)
            r7 = 4096(0x1000, float:5.74E-42)
            java.lang.String r8 = "profile"
            if (r10 != 0) goto L_0x0079
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r8)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            boolean r10 = r12.contains(r10)
            if (r10 != 0) goto L_0x0079
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r8)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            boolean r10 = r12.contains(r10)
            if (r10 == 0) goto L_0x0084
        L_0x0079:
            if (r9 != 0) goto L_0x0084
            com.oplus.aiunit.vision.tgn$e r9 = new com.oplus.aiunit.vision.tgn$e
            r9.<init>(r11)
            com.oplus.aiunit.vision.kg8.s(r6, r5, r1, r9, r4)
            return r3
        L_0x0084:
            java.lang.String r9 = "feature_is_support_10bit_decode"
            boolean r9 = com.oplus.aiunit.vision.bq4.e(r9, r3, r4)
            com.oplus.aiunit.vision.tgn$f r10 = new com.oplus.aiunit.vision.tgn$f
            r10.<init>(r9)
            com.oplus.aiunit.vision.kg8.c(r6, r5, r10)
            if (r9 != 0) goto L_0x00c8
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r8)
            r9 = 2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            boolean r9 = r12.contains(r9)
            if (r9 != 0) goto L_0x00bf
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r8)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            boolean r9 = r12.contains(r9)
            if (r9 != 0) goto L_0x00bf
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r8)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            boolean r9 = r12.contains(r9)
            if (r9 == 0) goto L_0x00bd
            goto L_0x00bf
        L_0x00bd:
            r9 = r3
            goto L_0x00c0
        L_0x00bf:
            r9 = r2
        L_0x00c0:
            if (r9 == 0) goto L_0x00c8
            com.oplus.aiunit.vision.tgn$g r9 = com.oplus.aiunit.vision.tgn.g.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r6, r5, r1, r9, r4)
            return r3
        L_0x00c8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tgn.b(java.lang.String, java.lang.String, java.util.List):boolean");
    }

    public final int c() {
        Ref.IntRef intRef = new Ref.IntRef();
        for (egn egn : this.b.values()) {
            if (egn.k) {
                intRef.element = egn.c | intRef.element;
            }
        }
        kg8.c("VideoParser", 3, new h(intRef));
        return intRef.element;
    }

    public final HashMap<String, String> d() {
        boolean z;
        LinkedHashMap linkedHashMap = this.b;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            boolean z2 = false;
            if (((egn) entry.getValue()).l) {
                if (((egn) entry.getValue()).f3678a.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z2 = true;
                }
            }
            if (z2) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            arrayList.add(TuplesKt.to(entry2.getKey(), ((egn) entry2.getValue()).f3678a));
        }
        return new HashMap<>(MapsKt.toMap(arrayList));
    }

    public final egn e(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        egn egn = (egn) this.b.get(str);
        if (egn == null || !egn.k) {
            return null;
        }
        return egn;
    }

    public final LinkedHashMap f() {
        LinkedHashMap linkedHashMap = this.b;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((egn) entry.getValue()).k) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Type inference failed for: r0v240, types: [T, java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0211  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0351  */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x0511  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x0539  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x0569  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x0574  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x0628  */
    /* JADX WARNING: Removed duplicated region for block: B:319:0x0640  */
    /* JADX WARNING: Removed duplicated region for block: B:320:0x0649  */
    /* JADX WARNING: Removed duplicated region for block: B:328:0x06a7  */
    /* JADX WARNING: Removed duplicated region for block: B:348:0x0778  */
    /* JADX WARNING: Removed duplicated region for block: B:350:0x0793  */
    /* JADX WARNING: Removed duplicated region for block: B:352:0x0796  */
    /* JADX WARNING: Removed duplicated region for block: B:353:0x07b0  */
    /* JADX WARNING: Removed duplicated region for block: B:401:0x08d1  */
    /* JADX WARNING: Removed duplicated region for block: B:404:0x08da  */
    /* JADX WARNING: Removed duplicated region for block: B:405:0x08dc  */
    /* JADX WARNING: Removed duplicated region for block: B:407:0x08ee  */
    /* JADX WARNING: Removed duplicated region for block: B:408:0x090c  */
    /* JADX WARNING: Removed duplicated region for block: B:411:0x0917  */
    /* JADX WARNING: Removed duplicated region for block: B:458:0x0919 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x016f  */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList g(java.util.List r37, com.oplus.aiunit.vision.oom r38, java.lang.String r39) {
        /*
        // Method dump skipped, instructions count: 2339
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tgn.g(java.util.List, com.oplus.aiunit.vision.oom, java.lang.String):java.util.ArrayList");
    }

    public final void h() {
        this.f10348a = null;
        this.b.clear();
        qom qom = this.d;
        if (qom != null) {
            uoa uoa = (uoa) qom.e.getValue();
            if (uoa != null) {
                uoa.cancel();
                uoa.release();
            }
            uoa uoa2 = (uoa) qom.f.getValue();
            if (uoa2 != null) {
                uoa2.cancel();
                uoa2.release();
            }
            uoa uoa3 = (uoa) qom.d.getValue();
            if (uoa3 != null) {
                uoa3.cancel();
                uoa3.release();
            }
        }
        this.d = null;
    }

    public final void i(String str) {
        boolean z;
        egn egn;
        MeicamTimeline t;
        List<? extends spa> videoTrackList;
        spa spa;
        List<ipa> s;
        Intrinsics.checkNotNullParameter(str, "filePath");
        ch6 ch6 = this.f10348a;
        Object obj = null;
        if (!(ch6 == null || (t = ch6.t()) == null || (videoTrackList = t.getVideoTrackList()) == null || (spa = (spa) CollectionsKt.firstOrNull((List<? extends Object>) videoTrackList)) == null || (s = spa.s()) == null)) {
            Iterator<T> it = s.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((ipa) next).O0(), str)) {
                    obj = next;
                    break;
                }
            }
            obj = (ipa) obj;
        }
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (egn = (egn) this.b.get(str)) != null) {
            egn.k = false;
        }
    }

    public final boolean j() {
        Boolean bool;
        ch6 ch6 = this.f10348a;
        if (ch6 != null) {
            bool = Boolean.valueOf(ch6.m());
        } else {
            bool = null;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            kg8.b("VideoParser", 3, "[supportsBrightening], deviceSupportHdrDisplay = " + bool);
            return false;
        }
        int c2 = c();
        if ((c2 & 64) == 64 && !((Boolean) this.c.getValue()).booleanValue()) {
            kg8.b("VideoParser", 3, "[supportsBrightening], The current device does not support uhdr editing");
            return false;
        } else if (!ikn.d(c2)) {
            mq.b("[supportsBrightening], Video does not support HDR editing, videoType = ", c2, "VideoParser", 3);
            return false;
        } else {
            kg8.b("VideoParser", 3, "[supportsBrightening], support brightening");
            return true;
        }
    }
}
