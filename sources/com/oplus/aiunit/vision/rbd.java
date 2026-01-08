package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.channel.client.data.Action;
import java.io.File;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.language.Soundex;

/* compiled from: MultiModalAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nMultiModalAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiModalAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/search/multimodal/MultiModalAbilityImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,478:1\n1490#2:479\n1520#2,3:480\n1523#2,3:490\n1855#2,2:494\n766#2:497\n857#2,2:498\n372#3,7:483\n215#4:493\n216#4:496\n*S KotlinDebug\n*F\n+ 1 MultiModalAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/search/multimodal/MultiModalAbilityImpl\n*L\n252#1:479\n252#1:480,3\n252#1:490,3\n259#1:494,2\n296#1:497\n296#1:498,2\n252#1:483,7\n257#1:493\n257#1:496\n*E\n"})
/* loaded from: classes9.dex */
public final class rbd extends fl implements uda {
    public final Context b;
    public m7a d;
    public ura e;
    public boolean g;
    public final rbd c = this;
    public final String f = Thread.currentThread().getId() + Soundex.SILENT_MARKER + Thread.currentThread().getName();

    /* compiled from: MultiModalAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Float $threshold;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Float f) {
            super(0);
            this.$threshold = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getThreshold, threshold = " + this.$threshold;
        }
    }

    /* compiled from: MultiModalAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initSlpSdk, no network";
        }
    }

    /* compiled from: MultiModalAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "searchImage, result is null";
        }
    }

    /* compiled from: MultiModalAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ rbd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(rbd rbd) {
            super(0);
            this.this$0 = rbd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            this.this$0.getClass();
            return "searchImage, threshold = 0.0, result size = 2000";
        }
    }

    /* compiled from: MultiModalAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ skj $result;
        final /* synthetic */ rbd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(rbd rbd, skj skj) {
            super(0);
            this.this$0 = rbd;
            this.$result = skj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("searchImage, threshold = 0.0, result size = ");
            this.this$0.getClass();
            sb.append(this.$result.b.length);
            return sb.toString();
        }
    }

    public rbd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.uda
    public final boolean A() {
        ura ura = this.e;
        boolean z = false;
        if (ura != null) {
            synchronized (ura) {
                System.currentTimeMillis();
                if (!ura.d()) {
                    mzb.a("ImageClipEngine", "hasOldModelData failed: engine is not started");
                    ura.m(-2, "hasOldModelData failed: engine is not started");
                } else if (ura.s == null) {
                    mzb.a("ImageClipEngine", "hasOldModelData failed:modelVersion is null");
                    ura.m(-8, "hasOldModelData failed:modelVersion is null");
                } else {
                    String str = ura.l;
                    if (str == null) {
                        mzb.a("ImageClipEngine", "hasOldModelData failed:dataCachePath is null");
                        ura.m(-4, "hasOldModelData failed:dataCachePath is null");
                    } else {
                        com.ai.slp.data.a aVar = com.ai.slp.data.a.f454a;
                        Intrinsics.checkNotNull(str);
                        String o = ura.o();
                        String str2 = ura.s;
                        Intrinsics.checkNotNull(str2);
                        ArrayList b2 = aVar.b(str, o, str2);
                        if ((!b2.isEmpty()) || ura.q()) {
                            z = true;
                        }
                        mzb.b("ImageClipEngine", "old model data list size:" + b2.size() + ", ret:" + z);
                    }
                }
                System.currentTimeMillis();
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.uda
    public final synchronized boolean B0(long j, Bitmap bitmap, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        long currentTimeMillis = System.currentTimeMillis();
        a1();
        kg8.b("Search.MultiModalAbilityImpl", 3, "processImage, thread = " + this.f + ", clipEngine = " + this.e);
        z2 = false;
        Result.Companion companion = Result.Companion;
        ura ura = this.e;
        if (ura != null) {
            z2 = ura.u(j, bitmap, z);
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
        if (r7 != null) {
            kg8.l("Search.MultiModalAbilityImpl", 3, "processImage, fail", r7);
        }
        if (bi8.V()) {
            kg8.b("Search.MultiModalAbilityImpl", 3, "processImage, costTime = " + (System.currentTimeMillis() - currentTimeMillis));
        }
        return z2;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.d = (m7a) ((AppAbilityBrokerImpl) z1a).c(m7a.class);
    }

    public final synchronized void Y0() {
        ura ura = this.e;
        boolean z = false;
        if (ura != null && ura.d == 1) {
            z = true;
        }
        if (!z) {
            kg8.b("Search.MultiModalAbilityImpl", 3, "start, thread = " + this.f);
            t7();
        }
    }

    @Override // com.oplus.aiunit.vision.vda
    public final void a(zma zma) {
        Intrinsics.checkNotNullParameter(zma, "listener");
        Y0();
        ura ura = this.e;
        if (ura != null) {
            ura.c = zma;
        }
    }

    public final void a1() {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        kg8.b("Search.MultiModalAbilityImpl", 3, "startEngine, clipEngine = " + this.e);
        ura ura = this.e;
        boolean z2 = true;
        if (ura == null || ura.d != 1) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ura ura2 = this.e;
            if (ura2 != null) {
                ura2.j();
            }
            ura ura3 = this.e;
            if (ura3 != null) {
                str = ura3.p();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            Intrinsics.checkNotNullParameter(str, "value");
            m7a m7a = this.d;
            if (m7a != null) {
                m7a.d0("multi_modal_current_version_path", str);
            }
            ura ura4 = this.e;
            if (ura4 != null) {
                m7a m7a2 = this.d;
                if (m7a2 == null || (str2 = m7a2.R6("multi_modal_dict_vulgarisms_path", null)) == null) {
                    str2 = "";
                }
                if (str2.length() != 0) {
                    z2 = false;
                }
                if (z2) {
                    kg8.b("Search.MultiModalAbilityImpl", 3, "setDictVulgarisms, load dict_vulgarisms from asset");
                    str3 = k71.d(this.b, "Dict_Vulgarisms.txt");
                } else {
                    kg8.b("Search.MultiModalAbilityImpl", 3, "setDictVulgarisms, load dict_vulgarisms from component");
                    m7a m7a3 = this.d;
                    if (m7a3 == null || (str4 = m7a3.R6("multi_modal_dict_vulgarisms_path", null)) == null) {
                        str4 = "";
                    }
                    str3 = FilesKt__FileReadWriteKt.readText$default(new File(str4), null, 1, null);
                }
                Intrinsics.checkNotNull(str3);
                synchronized (ura4) {
                    Intrinsics.checkNotNullParameter(str3, "data");
                    if (!ura4.d()) {
                        mzb.a("ImageClipEngine", "loadReject failed: engine is not started");
                        ura4.m(-2, "loadReject failed: engine is not started");
                    } else {
                        ura4.h.c(str3);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vda
    public final void c(s9a s9a) {
        Intrinsics.checkNotNullParameter(s9a, "listener");
        Y0();
        ura ura = this.e;
        if (ura != null) {
            ura.b = s9a;
        }
    }

    @Override // com.oplus.aiunit.vision.uda, com.oplus.aiunit.vision.vda
    public final boolean f() {
        int i;
        Y0();
        kg8.b("Search.MultiModalAbilityImpl", 3, "checkDataValid, clipEngine = " + this.e);
        ura ura = this.e;
        boolean z = false;
        if (ura != null) {
            synchronized (ura) {
                if (!ura.d()) {
                    mzb.a("ImageClipEngine", "checkDataValid failed: engine is not started");
                    ura.m(-2, "checkDataValid failed: engine is not started");
                } else {
                    wan wan = ura.j;
                    if (wan != null) {
                        i = wan.i1();
                    } else {
                        i = 0;
                    }
                    if (i > 0) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.uda
    public final void g(boolean z) {
        this.g = z;
    }

    @Override // com.oplus.aiunit.vision.vda
    public final Float h() {
        Y0();
        ura ura = this.e;
        Float f = null;
        if (ura != null) {
            synchronized (ura) {
                if (!ura.d()) {
                    mzb.a("ImageClipEngine", "getRecommendThreshold failed: engine is not started");
                    ura.m(-2, "getRecommendThreshold failed: engine is not started");
                } else {
                    f = ura.t;
                }
            }
        }
        kg8.c("Search.MultiModalAbilityImpl", 3, new a(f));
        return f;
    }

    @Override // com.oplus.aiunit.vision.uda
    public final boolean isDownloading() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.vda
    public final synchronized skj k(String str) {
        skj skj;
        Y0();
        kg8.b("Search.MultiModalAbilityImpl", 3, "searchImage, thread = " + this.f + ", clipEngine = " + this.e);
        ura ura = this.e;
        if (ura != null) {
            if (str == null) {
                str = "";
            }
            skj = ura.z(str);
        } else {
            skj = null;
        }
        if (skj == null) {
            kg8.c("Search.MultiModalAbilityImpl", 3, c.INSTANCE);
            return null;
        } else if (skj.f9970a > 2000) {
            skj skj2 = new skj(2000, CollectionsKt.toLongArray(ArraysKt___ArraysKt.take(skj.b, 2000)), CollectionsKt.toFloatArray(ArraysKt.take(skj.c, 2000)), skj.d);
            kg8.c("Search.MultiModalAbilityImpl", 3, new d(this));
            return skj2;
        } else {
            kg8.c("Search.MultiModalAbilityImpl", 3, new e(this, skj));
            return skj;
        }
    }

    @Override // com.oplus.aiunit.vision.uda
    public final void l0(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        m7a m7a = this.d;
        if (m7a != null) {
            m7a.d0("multi_modal_dict_vulgarisms_path", str);
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.uda
    public final String o() {
        String R6;
        m7a m7a = this.d;
        if (m7a == null || (R6 = m7a.R6("multi_modal_current_version_path", null)) == null) {
            return "";
        }
        return R6;
    }

    @Override // com.oplus.aiunit.vision.uda, com.oplus.aiunit.vision.vda
    public final synchronized void release() {
        long currentTimeMillis = System.currentTimeMillis();
        kg8.b("Search.MultiModalAbilityImpl", 3, "release, clipEngine = " + this.e);
        ura ura = this.e;
        if (ura != null) {
            ura.l();
        }
        ura ura2 = this.e;
        if (ura2 != null) {
            ura2.h();
        }
        this.e = null;
        if (bi8.V()) {
            kg8.b("Search.MultiModalAbilityImpl", 3, "release costTime = " + (System.currentTimeMillis() - currentTimeMillis));
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        kg8.b("Search.MultiModalAbilityImpl", 3, "onUnload");
        super.s(z1a, a2a);
        m7a m7a = this.d;
        if (m7a != null) {
            m7a.close();
        }
        this.d = null;
        release();
    }

    @Override // com.oplus.aiunit.vision.vda
    public final synchronized void stop() {
        kg8.b("Search.MultiModalAbilityImpl", 3, Action.LIFE_CIRCLE_VALUE_STOP);
        release();
    }

    /* JADX WARNING: Removed duplicated region for block: B:63:0x00cc A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0087 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.uda
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.util.ArrayList t(java.util.List r11) {
        /*
        // Method dump skipped, instructions count: 238
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rbd.t(java.util.List):java.util.ArrayList");
    }

    @Override // com.oplus.aiunit.vision.uda
    public final synchronized boolean t7() {
        boolean z;
        kg8.b("Search.MultiModalAbilityImpl", 3, "initSlpSdk, thread = " + this.f);
        boolean z2 = false;
        if (!tcd.a("use_open_network", false)) {
            kg8.H("Search.MultiModalAbilityImpl", 3, b.INSTANCE);
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Context context = this.b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("image_clip", "detectName");
        if (!AISettings.isDetectAvailable(context, "image_clip", null)) {
            kg8.G(3, "Search.MultiModalAbilityImpl", "initSlpSdk, ImageClipEngine isDetectAvailable: false");
            return false;
        }
        ura ura = this.e;
        if (ura == null || ura.d != 1) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.G(3, "Search.MultiModalAbilityImpl", "initSlpSdk, engine already started!");
            return true;
        }
        ura ura2 = this.e;
        if (ura2 != null) {
            ura2.h();
        }
        Context context2 = this.b;
        ura ura3 = new ura(context2);
        this.e = ura3;
        ura3.b = new r25();
        ate ate = ura.z;
        String absolutePath = context2.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullParameter(ate, "params");
        ura3.e.put(ate, absolutePath);
        a1();
        kg8.b("Search.MultiModalAbilityImpl", 3, "initSlpSdk, thread = " + this.f + ", clipEngine = " + this.e + ", costTime = " + (System.currentTimeMillis() - currentTimeMillis));
        if (this.e != null) {
            z2 = true;
        }
        return z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0026, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5, r0) == false) goto L_0x002a;
     */
    @Override // com.oplus.aiunit.vision.uda
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean v(java.lang.String r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "versionPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)     // Catch: all -> 0x002c
            com.oplus.aiunit.vision.ura r0 = r4.e     // Catch: all -> 0x002c
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.p()     // Catch: all -> 0x002c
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rbd.v(java.lang.String):boolean");
    }

    @Override // com.oplus.aiunit.vision.uda
    public final synchronized boolean w() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        ura ura = this.e;
        if (ura != null) {
            z = ura.n();
        } else {
            z = false;
        }
        if (bi8.V()) {
            StringBuilder sb = new StringBuilder("flushData costTime = ");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.b("Search.MultiModalAbilityImpl", 3, sb.toString());
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.uda
    public final boolean z() {
        ura ura = this.e;
        boolean z = false;
        if (ura != null) {
            synchronized (ura) {
                System.currentTimeMillis();
                if (!ura.d()) {
                    mzb.a("ImageClipEngine", "removeOldModelData failed: engine is not started");
                    ura.m(-2, "removeOldModelData failed: engine is not started");
                } else if (ura.s == null) {
                    mzb.a("ImageClipEngine", "removeOldModelData failed:modelVersion is null");
                    ura.m(-8, "removeOldModelData failed:modelVersion is null");
                } else if (ura.l == null) {
                    mzb.a("ImageClipEngine", "removeOldModelData failed:dataCachePath is null");
                    ura.m(-4, "removeOldModelData failed:dataCachePath is null");
                } else {
                    mzb.b("ImageClipEngine", "removeOldModelData start, now version:" + ura.s);
                    ura.y();
                    com.ai.slp.data.a aVar = com.ai.slp.data.a.f454a;
                    String str = ura.l;
                    Intrinsics.checkNotNull(str);
                    String o = ura.o();
                    String str2 = ura.s;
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

    @Override // com.oplus.aiunit.vision.uda, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.oplus.aiunit.vision.uda
    public final void l() {
    }
}
