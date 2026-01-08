package com.oplus.aiunit.vision;

import android.content.Context;
import com.ai.slp.data.CompareParam;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.FilenameUtils;

/* compiled from: BaseEmbeddingAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nBaseEmbeddingAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseEmbeddingAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/search/embedding/BaseEmbeddingAbilityImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,519:1\n766#2:520\n857#2,2:521\n1490#2:523\n1520#2,3:524\n1523#2,3:534\n1855#2,2:538\n1549#2:541\n1620#2,3:542\n372#3,7:527\n215#4:537\n216#4:540\n1#5:545\n*S KotlinDebug\n*F\n+ 1 BaseEmbeddingAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/search/embedding/BaseEmbeddingAbilityImpl\n*L\n187#1:520\n187#1:521,2\n252#1:523\n252#1:524,3\n252#1:534,3\n270#1:538,2\n375#1:541\n375#1:542,3\n252#1:527,7\n267#1:537\n267#1:540\n*E\n"})
/* loaded from: classes9.dex */
public abstract class fp1 extends fl implements p9a {
    public final Context b;
    public m7a c;
    public uvl d;
    public final String e = Thread.currentThread().getId() + Soundex.SILENT_MARKER + Thread.currentThread().getName();
    public boolean f;

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ fp1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fp1 fp1) {
            super(0);
            this.this$0 = fp1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkDataValid, clipEngine = " + this.this$0.d;
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Float $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Float f) {
            super(0);
            this.$it = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getThreshold. " + this.$it;
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ fp1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(fp1 fp1) {
            super(0);
            this.this$0 = fp1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initSlpSdk, thread = " + this.this$0.e + ", clipEngine = " + this.this$0.d + ", this: " + this.this$0;
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initSlpSdk, no network";
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ fp1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(fp1 fp1, long j) {
            super(0);
            this.this$0 = fp1;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("initSlpSdk, thread = ");
            sb.append(this.this$0.e);
            sb.append(", clipEngine = ");
            sb.append(this.this$0.d);
            sb.append(", costTime = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $length;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i) {
            super(0);
            this.$length = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("isAllowEmbedding, text length = "), this.$length, " is not allowed");
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ double $halfLength;
        final /* synthetic */ Ref.BooleanRef $hasContinuousCn;
        final /* synthetic */ Ref.IntRef $invalidCharCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref.BooleanRef booleanRef, Ref.IntRef intRef, double d) {
            super(0);
            this.$hasContinuousCn = booleanRef;
            this.$invalidCharCount = intRef;
            this.$halfLength = d;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isAllowEmbedding, hasContinuousCn:" + this.$hasContinuousCn.element + ", invalidCharCount:" + this.$invalidCharCount.element + ", halfLength:" + this.$halfLength;
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processImageText, startEngine fail, return";
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ fp1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(fp1 fp1) {
            super(0);
            this.this$0 = fp1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processImage thread = " + this.this$0.e + ", clipEngine = " + this.this$0.d;
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ String $text;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j, String str) {
            super(0);
            this.$startTime = j;
            this.$text = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("processImage, costTime = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ", text = ");
            sb.append(this.$text);
            return sb.toString();
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("release costTime = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ String $query;
        final /* synthetic */ skj $result;
        final /* synthetic */ fp1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, fp1 fp1, skj skj) {
            super(0);
            this.$query = str;
            this.this$0 = fp1;
            this.$result = skj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            long[] jArr;
            StringBuilder sb = new StringBuilder("searchImage, query = ");
            sb.append(this.$query);
            sb.append(", threshold = 0.0,thread = ");
            this.this$0.getClass();
            sb.append(this.this$0.e);
            sb.append(", clipEngine = ");
            sb.append(this.this$0.d);
            sb.append(", result = ");
            skj skj = this.$result;
            sb.append((skj == null || (jArr = skj.b) == null) ? null : Integer.valueOf(jArr.length));
            return sb.toString();
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ fp1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(fp1 fp1) {
            super(0);
            this.this$0 = fp1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startEngine, error, clipEngine = " + this.this$0.d;
        }
    }

    /* compiled from: BaseEmbeddingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $result;
        final /* synthetic */ fp1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(fp1 fp1, Ref.BooleanRef booleanRef) {
            super(0);
            this.this$0 = fp1;
            this.$result = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startEngine, clipEngine = " + this.this$0.d + ", result = " + this.$result.element;
        }
    }

    public fp1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final boolean A() {
        uvl uvl = this.d;
        boolean z = false;
        if (uvl != null) {
            synchronized (uvl) {
                System.currentTimeMillis();
                if (!uvl.d()) {
                    mzb.a(uvl.p(), "hasOldModelData failed: engine is not started");
                    uvl.m(-2, "hasOldModelData failed: engine is not started");
                } else if (uvl.s == null) {
                    mzb.a(uvl.p(), "hasOldModelData failed: modelVersion is null");
                    uvl.m(-8, "hasOldModelData failed:modelVersion is null");
                } else {
                    String str = uvl.n;
                    if (str == null) {
                        mzb.a(uvl.p(), "hasOldModelData failed: dataCachePath is null");
                        uvl.m(-4, "hasOldModelData failed: dataCachePath is null");
                    } else {
                        com.ai.slp.data.a aVar = com.ai.slp.data.a.f454a;
                        Intrinsics.checkNotNull(str);
                        String o = uvl.o();
                        String str2 = uvl.s;
                        Intrinsics.checkNotNull(str2);
                        ArrayList b2 = aVar.b(str, o, str2);
                        if ((!b2.isEmpty()) || uvl.r()) {
                            z = true;
                        }
                        mzb.b(uvl.p(), "old model data list size:" + b2.size() + ", ret:" + z);
                    }
                }
                System.currentTimeMillis();
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.c = (m7a) ((AppAbilityBrokerImpl) z1a).c(m7a.class);
    }

    public final boolean L1() {
        String str = null;
        boolean z = false;
        if (this.d == null) {
            kg8.s(getTag(), 3, null, new m(this), 4);
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z2 = true;
        booleanRef.element = true;
        uvl uvl = this.d;
        if (uvl == null || uvl.d != 1) {
            z2 = false;
        }
        if (!z2) {
            uvl uvl2 = this.d;
            if (uvl2 != null) {
                z = uvl2.j();
            }
            booleanRef.element = z;
            uvl uvl3 = this.d;
            if (uvl3 != null) {
                str = uvl3.q();
            }
            if (str == null) {
                str = "";
            }
            Intrinsics.checkNotNullParameter(str, "value");
            m7a m7a = this.c;
            if (m7a != null) {
                m7a.d0("ocr_embedding_current_version_path", str);
            }
        }
        kg8.c(getTag(), 3, new n(this, booleanRef));
        return booleanRef.element;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00a9 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.p9a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean O2(java.lang.String r15) {
        /*
        // Method dump skipped, instructions count: 201
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fp1.O2(java.lang.String):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006a, code lost:
        if (r3 == true) goto L_0x0071;
     */
    @Override // com.oplus.aiunit.vision.p9a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList O4(java.util.LinkedHashMap r11) {
        /*
            r10 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L_0x0012:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x0090
            java.lang.Object r1 = r11.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            r10.q1()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x0032:
            boolean r3 = r1.hasNext()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x007b
            java.lang.Object r3 = r1.next()
            java.lang.Number r3 = (java.lang.Number) r3
            long r6 = r3.longValue()
            com.oplus.aiunit.vision.uvl r3 = r10.d
            if (r3 == 0) goto L_0x0070
            monitor-enter(r3)
            boolean r8 = r3.d()     // Catch: all -> 0x006d
            if (r8 != 0) goto L_0x0061
            java.lang.String r8 = r3.p()     // Catch: all -> 0x006d
            java.lang.String r9 = "deleteTextVectorDataById failed: engine is not started"
            com.oplus.aiunit.vision.mzb.a(r8, r9)     // Catch: all -> 0x006d
            java.lang.String r8 = "deleteTextVectorDataById failed: engine is not started"
            r9 = -2
            r3.m(r9, r8)     // Catch: all -> 0x006d
            monitor-exit(r3)
            r3 = r5
            goto L_0x006a
        L_0x0061:
            com.oplus.aiunit.vision.wan r8 = r3.l     // Catch: all -> 0x006d
            if (r8 == 0) goto L_0x0068
            r8.d(r6)     // Catch: all -> 0x006d
        L_0x0068:
            monitor-exit(r3)
            r3 = r4
        L_0x006a:
            if (r3 != r4) goto L_0x0070
            goto L_0x0071
        L_0x006d:
            r10 = move-exception
            monitor-exit(r3)
            throw r10
        L_0x0070:
            r4 = r5
        L_0x0071:
            if (r4 == 0) goto L_0x0032
            java.lang.Long r3 = java.lang.Long.valueOf(r6)
            r2.add(r3)
            goto L_0x0032
        L_0x007b:
            com.oplus.aiunit.vision.uvl r1 = r10.d
            if (r1 == 0) goto L_0x0086
            boolean r1 = r1.n()
            if (r1 != r4) goto L_0x0086
            goto L_0x0087
        L_0x0086:
            r4 = r5
        L_0x0087:
            if (r4 == 0) goto L_0x008c
            r0.addAll(r2)
        L_0x008c:
            r10.release()
            goto L_0x0012
        L_0x0090:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fp1.O4(java.util.LinkedHashMap):java.util.ArrayList");
    }

    public abstract int Y0();

    @Override // com.oplus.aiunit.vision.aga
    public final void a(zma zma) {
        Intrinsics.checkNotNullParameter(zma, "listener");
        a1();
        uvl uvl = this.d;
        if (uvl != null) {
            uvl.c = zma;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0021, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, getType()) == false) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a1() {
        /*
            r4 = this;
            java.lang.String r0 = "launchEngine, type = "
            monitor-enter(r4)
            com.oplus.aiunit.vision.uvl r1 = r4.d     // Catch: all -> 0x0058
            r2 = 0
            if (r1 == 0) goto L_0x000e
            int r1 = r1.d     // Catch: all -> 0x0058
            r3 = 1
            if (r1 != r3) goto L_0x000e
            r2 = r3
        L_0x000e:
            r1 = 0
            if (r2 == 0) goto L_0x0023
            com.oplus.aiunit.vision.uvl r2 = r4.d     // Catch: all -> 0x0058
            if (r2 == 0) goto L_0x0018
            java.lang.String r2 = r2.f     // Catch: all -> 0x0058
            goto L_0x0019
        L_0x0018:
            r2 = r1
        L_0x0019:
            java.lang.String r3 = r4.getType()     // Catch: all -> 0x0058
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)     // Catch: all -> 0x0058
            if (r2 != 0) goto L_0x0056
        L_0x0023:
            java.lang.String r2 = r4.getTag()     // Catch: all -> 0x0058
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x0058
            r3.<init>(r0)     // Catch: all -> 0x0058
            java.lang.String r0 = r4.getType()     // Catch: all -> 0x0058
            r3.append(r0)     // Catch: all -> 0x0058
            java.lang.String r0 = ", clipEngine tag = "
            r3.append(r0)     // Catch: all -> 0x0058
            com.oplus.aiunit.vision.uvl r0 = r4.d     // Catch: all -> 0x0058
            if (r0 == 0) goto L_0x003e
            java.lang.String r1 = r0.f     // Catch: all -> 0x0058
        L_0x003e:
            r3.append(r1)     // Catch: all -> 0x0058
            java.lang.String r0 = ", thread = "
            r3.append(r0)     // Catch: all -> 0x0058
            java.lang.String r0 = r4.e     // Catch: all -> 0x0058
            r3.append(r0)     // Catch: all -> 0x0058
            java.lang.String r0 = r3.toString()     // Catch: all -> 0x0058
            r1 = 3
            com.oplus.aiunit.vision.kg8.b(r2, r1, r0)     // Catch: all -> 0x0058
            r4.init()     // Catch: all -> 0x0058
        L_0x0056:
            monitor-exit(r4)
            return
        L_0x0058:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fp1.a1():void");
    }

    @Override // com.oplus.aiunit.vision.aga
    public final void c(s9a s9a) {
        Intrinsics.checkNotNullParameter(s9a, "listener");
        a1();
        uvl uvl = this.d;
        if (uvl != null) {
            uvl.b = s9a;
        }
    }

    @Override // com.oplus.aiunit.vision.p9a, com.oplus.aiunit.vision.aga
    public final boolean f() {
        int i2;
        a1();
        kg8.c(getTag(), 3, new a(this));
        uvl uvl = this.d;
        boolean z = false;
        if (uvl != null) {
            synchronized (uvl) {
                if (!uvl.d()) {
                    mzb.a(uvl.p(), "checkDataValid failed: engine is not started");
                    uvl.m(-2, "checkDataValid failed: engine is not started");
                } else {
                    wan wan = uvl.l;
                    if (wan != null) {
                        i2 = wan.i1();
                    } else {
                        i2 = 0;
                    }
                    if (i2 > 0) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final void g(boolean z) {
        this.f = z;
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final int g2() {
        List<String> list = StringsKt__StringsKt.split$default(o(), new char[]{FilenameUtils.EXTENSION_SEPARATOR}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            arrayList.add(Integer.valueOf(Integer.parseInt(str)));
        }
        return ((Number) arrayList.get(0)).intValue();
    }

    @Override // com.oplus.aiunit.vision.p9a, com.oplus.aiunit.vision.aga
    public final Float h() {
        a1();
        uvl uvl = this.d;
        Float f2 = null;
        if (uvl != null) {
            synchronized (uvl) {
                if (!uvl.d()) {
                    mzb.a(uvl.p(), "getRecommendThreshold failed: engine is not started");
                    uvl.m(-2, "getRecommendThreshold failed: engine is not started");
                } else {
                    CompareParam compareParam = uvl.u;
                    if (compareParam != null) {
                        f2 = Float.valueOf(compareParam.threshold);
                    } else {
                        f2 = uvl.p;
                    }
                }
            }
        }
        kg8.c(getTag(), 3, new b(f2));
        return f2;
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final synchronized boolean init() {
        boolean z;
        kg8.c(getTag(), 3, new c(this));
        boolean z2 = false;
        if (!tcd.a("use_open_network", false)) {
            kg8.H(getTag(), 3, d.INSTANCE);
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Context context = this.b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("clip_text_embedding", "detectName");
        if (!AISettings.isDetectAvailable(context, "clip_text_embedding", null)) {
            kg8.G(3, getTag(), "initSlpSdk, TextEmbeddingEngine isDetectAvailable: false");
            return false;
        }
        uvl uvl = this.d;
        if (uvl == null || uvl.d != 1) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.G(3, getTag(), "initSlpSdk, engine already started!");
            return true;
        }
        q1();
        kg8.c(getTag(), 3, new e(this, currentTimeMillis));
        if (this.d != null) {
            z2 = true;
        }
        return z2;
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final boolean isDownloading() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.aga
    public final synchronized skj k(String str) {
        skj skj;
        uvl uvl;
        a1();
        if (str == null || (uvl = this.d) == null) {
            skj = null;
        } else {
            skj = uvl.y(str);
        }
        kg8.c(getTag(), 3, new l(str, this, skj));
        return skj;
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final String o() {
        String R6;
        m7a m7a = this.c;
        if (m7a == null || (R6 = m7a.R6("ocr_embedding_current_version_path", null)) == null) {
            return "";
        }
        return R6;
    }

    public final void q1() {
        uvl uvl = this.d;
        if (uvl != null) {
            uvl.h();
        }
        String type = getType();
        int Y0 = Y0();
        Context context = this.b;
        uvl uvl2 = new uvl(context, type, Y0);
        this.d = uvl2;
        uvl2.b = new gp1(this);
        ate ate = uvl.A;
        String absolutePath = context.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullParameter(ate, "params");
        uvl2.e.put(ate, absolutePath);
        kg8.c(getTag(), 3, new hp1(this));
        L1();
    }

    @Override // com.oplus.aiunit.vision.p9a, com.oplus.aiunit.vision.aga
    public final synchronized void release() {
        long currentTimeMillis = System.currentTimeMillis();
        String tag = getTag();
        kg8.b(tag, 3, "release, clipEngine = " + this.d);
        uvl uvl = this.d;
        if (uvl != null) {
            uvl.l();
        }
        uvl uvl2 = this.d;
        if (uvl2 != null) {
            uvl2.h();
        }
        this.d = null;
        if (bi8.V()) {
            kg8.c(getTag(), 3, new k(currentTimeMillis));
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.close();
        }
        this.c = null;
        release();
    }

    @Override // com.oplus.aiunit.vision.aga
    public final synchronized void stop() {
        release();
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final synchronized ArrayList t(List list) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(list, "needDeleteList");
        linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String str = ((jtd) obj).o;
            Object obj2 = linkedHashMap.get(str);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(str, obj2);
            }
            ((List) obj2).add(Long.valueOf(((jtd) obj).f2950a));
        }
        return O4(linkedHashMap);
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final synchronized boolean u1(long j2, String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (!L1()) {
            kg8.s(getTag(), 3, null, h.INSTANCE, 4);
            return false;
        }
        kg8.c(getTag(), 3, new i(this));
        Result.Companion companion = Result.Companion;
        uvl uvl = this.d;
        if (uvl != null) {
            z = uvl.t(uvl, j2, str);
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
        if (r7 != null) {
            kg8.l(getTag(), 3, "processImage, fail", r7);
        }
        if (bi8.V()) {
            kg8.c(getTag(), 3, new j(currentTimeMillis, str));
        }
        return z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0026, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5, r0) == false) goto L_0x002a;
     */
    @Override // com.oplus.aiunit.vision.p9a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean v(java.lang.String r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "versionPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)     // Catch: all -> 0x002c
            com.oplus.aiunit.vision.uvl r0 = r4.d     // Catch: all -> 0x002c
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.q()     // Catch: all -> 0x002c
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            if (r0 != 0) goto L_0x0015
            java.lang.String r0 = ""
        L_0x0015:
            int r1 = r0.length()     // Catch: all -> 0x002c
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x001f
            r1 = r2
            goto L_0x0020
        L_0x001f:
            r1 = r3
        L_0x0020:
            if (r1 != 0) goto L_0x0029
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)     // Catch: all -> 0x002c
            if (r5 != 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r2 = r3
        L_0x002a:
            monitor-exit(r4)
            return r2
        L_0x002c:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fp1.v(java.lang.String):boolean");
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final synchronized boolean w() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        uvl uvl = this.d;
        if (uvl != null) {
            z = uvl.n();
        } else {
            z = false;
        }
        if (bi8.V()) {
            String tag = getTag();
            StringBuilder sb = new StringBuilder("flushData costTime = ");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.b(tag, 3, sb.toString());
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final boolean z() {
        uvl uvl = this.d;
        boolean z = false;
        if (uvl != null) {
            synchronized (uvl) {
                System.currentTimeMillis();
                if (!uvl.d()) {
                    mzb.a(uvl.p(), "removeOldModelData failed: engine is not started");
                    uvl.m(-2, "removeOldModelData failed: engine is not started");
                } else if (uvl.s == null) {
                    mzb.a(uvl.p(), "removeOldModelData failed:modelVersion is null");
                    uvl.m(-8, "removeOldModelData failed:modelVersion is null");
                } else if (uvl.n == null) {
                    mzb.a(uvl.p(), "removeOldModelData failed:dataCachePath is null");
                    uvl.m(-4, "removeOldModelData failed:dataCachePath is null");
                } else {
                    mzb.b(uvl.p(), "removeOldModelData start, now version:" + uvl.s);
                    uvl.x();
                    com.ai.slp.data.a aVar = com.ai.slp.data.a.f454a;
                    String str = uvl.n;
                    Intrinsics.checkNotNull(str);
                    String o = uvl.o();
                    String str2 = uvl.s;
                    Intrinsics.checkNotNull(str2);
                    ArrayList b2 = aVar.b(str, o, str2);
                    if (!b2.isEmpty()) {
                        aVar.c(b2);
                    }
                    z = true;
                }
                System.currentTimeMillis();
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.p9a, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.oplus.aiunit.vision.p9a
    public final void l() {
    }
}
