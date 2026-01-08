package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.webkit.ProxyConfig;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.gfi;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.tblplayer.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CacheAlbumHelper.kt */
@SourceDebugExtension({"SMAP\nCacheAlbumHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheAlbumHelper.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/CacheAlbumHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 Timing.kt\nkotlin/system/TimingKt\n+ 7 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,970:1\n1#2:971\n1855#3:972\n1856#3:975\n1620#3,3:976\n350#3,7:979\n1864#3,3:986\n1864#3,3:989\n1855#3,2:992\n1855#3,2:994\n1855#3:996\n1855#3,2:997\n1856#3:999\n1855#3,2:1001\n13309#4,2:973\n215#5:1000\n216#5:1003\n17#6,5:1004\n22#6:1011\n37#7,2:1009\n*S KotlinDebug\n*F\n+ 1 CacheAlbumHelper.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/CacheAlbumHelper\n*L\n436#1:972\n436#1:975\n569#1:976,3\n571#1:979,7\n595#1:986,3\n624#1:989,3\n708#1:992,2\n864#1:994,2\n898#1:996\n900#1:997,2\n898#1:999\n925#1:1001,2\n437#1:973,2\n924#1:1000\n924#1:1003\n941#1:1004,5\n941#1:1011\n960#1:1009,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ys2 {

    /* renamed from: a  reason: collision with root package name */
    public static final ys2 f12691a = new ys2();
    public static final Lazy b = LazyKt.lazy(e.INSTANCE);
    public static final Lazy c = LazyKt.lazy(c.INSTANCE);
    public static final Lazy d = LazyKt.lazy(g.INSTANCE);
    public static final Lazy e = LazyKt.lazy(b.INSTANCE);
    public static final Lazy f = LazyKt.lazy(f.INSTANCE);
    public static final Lazy g = LazyKt.lazy(a.INSTANCE);
    public static final Lazy h = LazyKt.lazy(d.INSTANCE);
    public static final String[] i = kt1.f6458a;

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Map<Integer, ? extends fue>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, com.oplus.aiunit.vision.fue>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends fue> invoke() {
            return MapsKt.mapOf(TuplesKt.to(3, t1l.T0), TuplesKt.to(1, t1l.U0), TuplesKt.to(2, t1l.V0), TuplesKt.to(256, t1l.W0), TuplesKt.to(1024, t1l.X0));
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Map<Integer, ? extends fue>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, com.oplus.aiunit.vision.fue>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends fue> invoke() {
            return MapsKt.mapOf(TuplesKt.to(3, t1l.I0), TuplesKt.to(1, t1l.J0), TuplesKt.to(2, t1l.K0), TuplesKt.to(256, t1l.m0), TuplesKt.to(1024, t1l.o0));
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Map<Integer, ? extends fue>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, com.oplus.aiunit.vision.fue>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends fue> invoke() {
            return MapsKt.mapOf(TuplesKt.to(3, t1l.i0), TuplesKt.to(1, t1l.j0), TuplesKt.to(2, t1l.k0), TuplesKt.to(256, t1l.l0), TuplesKt.to(1024, t1l.n0));
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Map<Integer, ? extends Map<Integer, ? extends fue>>> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, java.util.Map<java.lang.Integer, com.oplus.aiunit.vision.fue>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends Map<Integer, ? extends fue>> invoke() {
            Pair pair = TuplesKt.to(Integer.valueOf(pr4.s()), MapsKt.mapOf(TuplesKt.to(3, z1l.f12809a)));
            Integer valueOf = Integer.valueOf(pr4.h());
            fue fue = t1l.D0;
            Pair pair2 = TuplesKt.to(valueOf, MapsKt.mapOf(TuplesKt.to(3, fue), TuplesKt.to(2, fue), TuplesKt.to(1024, fue), TuplesKt.to(256, fue)));
            Integer valueOf2 = Integer.valueOf(pr4.o());
            fue fue2 = t1l.B0;
            Pair pair3 = TuplesKt.to(valueOf2, MapsKt.mapOf(TuplesKt.to(3, fue2), TuplesKt.to(1, fue2), TuplesKt.to(1024, fue2), TuplesKt.to(256, fue2)));
            Integer valueOf3 = Integer.valueOf(pr4.l());
            fue fue3 = t1l.C0;
            Pair pair4 = TuplesKt.to(valueOf3, MapsKt.mapOf(TuplesKt.to(3, fue3), TuplesKt.to(1, fue3), TuplesKt.to(1024, fue3), TuplesKt.to(256, fue3)));
            Integer valueOf4 = Integer.valueOf(pr4.q());
            fue fue4 = t1l.M0;
            Pair pair5 = TuplesKt.to(valueOf4, MapsKt.mapOf(TuplesKt.to(1, fue4), TuplesKt.to(3, fue4), TuplesKt.to(1024, fue4), TuplesKt.to(256, fue4)));
            Integer valueOf5 = Integer.valueOf(pr4.r());
            fue fue5 = t1l.F0;
            Pair pair6 = TuplesKt.to(valueOf5, MapsKt.mapOf(TuplesKt.to(1, fue5), TuplesKt.to(3, fue5), TuplesKt.to(1024, fue5), TuplesKt.to(256, fue5)));
            Integer valueOf6 = Integer.valueOf(pr4.g());
            fue fue6 = t1l.y0;
            Pair pair7 = TuplesKt.to(valueOf6, MapsKt.mapOf(TuplesKt.to(3, fue6), TuplesKt.to(1, fue6), TuplesKt.to(1024, fue6), TuplesKt.to(256, fue6)));
            Integer valueOf7 = Integer.valueOf(pr4.p());
            fue fue7 = t1l.E0;
            Pair pair8 = TuplesKt.to(valueOf7, MapsKt.mapOf(TuplesKt.to(3, fue7), TuplesKt.to(1, fue7), TuplesKt.to(1024, fue7), TuplesKt.to(256, fue7)));
            Integer valueOf8 = Integer.valueOf(pr4.j());
            fue fue8 = t1l.A0;
            Pair pair9 = TuplesKt.to(valueOf8, MapsKt.mapOf(TuplesKt.to(3, fue8), TuplesKt.to(2, fue8), TuplesKt.to(1024, fue8), TuplesKt.to(256, fue8)));
            Integer valueOf9 = Integer.valueOf(pr4.x());
            fue fue9 = t1l.G0;
            Pair pair10 = TuplesKt.to(valueOf9, MapsKt.mapOf(TuplesKt.to(3, fue9), TuplesKt.to(2, fue9), TuplesKt.to(1024, fue9), TuplesKt.to(256, fue9)));
            Integer valueOf10 = Integer.valueOf(pr4.m());
            fue fue10 = t1l.H0;
            return MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, TuplesKt.to(valueOf10, MapsKt.mapOf(TuplesKt.to(3, fue10), TuplesKt.to(2, fue10), TuplesKt.to(1024, fue10), TuplesKt.to(256, fue10))), TuplesKt.to(Integer.valueOf(pr4.n()), MapsKt.mapOf(TuplesKt.to(3, t1l.g1.e(ProxyConfig.MATCH_ALL_SCHEMES)))));
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Map<Integer, ? extends fue>> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, com.oplus.aiunit.vision.fue>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends fue> invoke() {
            return MapsKt.mapOf(TuplesKt.to(3, t1l.l1), TuplesKt.to(1, t1l.m1), TuplesKt.to(2, t1l.n1));
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Map<Integer, ? extends fue>> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, com.oplus.aiunit.vision.fue>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends fue> invoke() {
            return MapsKt.mapOf(TuplesKt.to(3, t1l.A1), TuplesKt.to(1, t1l.B1), TuplesKt.to(2, t1l.C1));
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Map<Integer, ? extends fue>> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.Integer, com.oplus.aiunit.vision.fue>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<Integer, ? extends fue> invoke() {
            return MapsKt.mapOf(TuplesKt.to(3, t1l.x1), TuplesKt.to(1, t1l.y1), TuplesKt.to(2, t1l.z1));
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ long $costTime;
        final /* synthetic */ Ref.ObjectRef<List<qlc>> $list;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Ref.ObjectRef<List<qlc>> objectRef, long j) {
            super(0);
            this.$list = objectRef;
            this.$costTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("queryCoverMediaItems list size=");
            List<qlc> list = this.$list.element;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            sb.append(" costTime=");
            sb.append(this.$costTime);
            return sb.toString();
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function1<String, CharSequence> {
        public static final i INSTANCE = new i();

        public i() {
            super(1);
        }

        public final CharSequence invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            return Constants.STRING_VALUE_UNSET;
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ int $fromAlbumId;
        final /* synthetic */ int $toAlbumId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i, int i2) {
            super(0);
            this.$fromAlbumId = i;
            this.$toAlbumId = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateOrderByToAlbumId] fromAlbumId or toAlbumId equal -1, return, fromAlbumId = " + this.$fromAlbumId + ", toAlbumId = " + this.$toAlbumId;
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $fromAlbumId;
        final /* synthetic */ boolean $insertBefore;
        final /* synthetic */ int $toAlbumId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i, int i2, boolean z) {
            super(0);
            this.$fromAlbumId = i;
            this.$toAlbumId = i2;
            this.$insertBefore = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateOrderByToAlbumId] fromAlbumId=" + this.$fromAlbumId + " toAlbumId=" + this.$toAlbumId + " insertBefore=" + this.$insertBefore;
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updatePositionOrder targetAlbumEntryList is empty";
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function1<com.oplus.gallery.foundation.database.album.entry.a, Boolean> {
        final /* synthetic */ Set<Integer> $infoIds;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Set<Integer> set) {
            super(1);
            this.$infoIds = set;
        }

        public final Boolean invoke(com.oplus.gallery.foundation.database.album.entry.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            return Boolean.valueOf(this.$infoIds.contains(Integer.valueOf(aVar.f13970a)));
        }
    }

    /* compiled from: CacheAlbumHelper.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ int $anchorAlbumId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i) {
            super(0);
            this.$anchorAlbumId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("updatePositionOrder albumId="), this.$anchorAlbumId, " same ordered not exist");
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v12, types: [T, java.lang.StringBuilder] */
    public static void a(LinkedHashMap linkedHashMap) {
        shc shc;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            for (wmc wmc : (List) entry.getValue()) {
                if (wmc instanceof shc) {
                    shc = (shc) wmc;
                } else {
                    shc = null;
                }
                if (shc != null) {
                    shc.e.clear();
                    ((StringBuilder) objectRef.element).append("[count=" + shc.l0() + FileHighlighter.PARAMS_DIVIDER + shc.b + FileHighlighter.PARAMS_DIVIDER + hma.l(str) + "];");
                    if (((StringBuilder) objectRef.element).length() >= 800) {
                        kg8.c("CacheAlbumHelper", 3, new zs2(objectRef));
                        objectRef.element = new StringBuilder();
                    }
                }
            }
        }
        kg8.c("CacheAlbumHelper", 3, new at2(objectRef));
    }

    public static wmc b(fue fue, com.oplus.gallery.foundation.database.album.entry.a aVar, boolean z, StringBuilder sb) {
        wmc wmc;
        boolean z2;
        Uri uri = j45.f5743a;
        Intrinsics.checkNotNullParameter(fue, "path");
        MediaObject f2 = fue.f();
        shc shc = null;
        if (f2 instanceof wmc) {
            wmc = (wmc) f2;
        } else {
            wmc = null;
        }
        if (wmc != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (wmc == null) {
            wmc = j45.h(fue);
        }
        if (wmc instanceof shc) {
            shc = (shc) wmc;
        }
        int i2 = aVar.f13970a;
        if (shc != null) {
            shc.a0();
            kda B = shc.B();
            if (B instanceof r.a) {
                r.a aVar2 = (r.a) B;
                aVar2.k(i2);
                aVar2.f = aVar.p;
                aVar2.c = shc.u(z);
                aVar2.h = aVar.n;
            }
            f12691a.getClass();
            k(z2, shc, aVar, sb);
        }
        if (wmc instanceof kji) {
            ((kji) wmc).B0(i2);
        }
        return wmc;
    }

    public static r c(Map map, int i2, com.oplus.gallery.foundation.database.album.entry.a aVar, boolean z, StringBuilder sb) {
        r rVar;
        boolean z2;
        String filePath;
        Pair h2 = h(map, i2, aVar);
        CoverItem coverItem = null;
        if (h2 == null) {
            return null;
        }
        ys2 ys2 = f12691a;
        fue fue = (fue) h2.getFirst();
        String str = (String) h2.getSecond();
        ys2.getClass();
        Uri uri = j45.f5743a;
        Intrinsics.checkNotNullParameter(fue, "path");
        MediaObject f2 = fue.f();
        if (f2 instanceof r) {
            rVar = (r) f2;
        } else {
            rVar = null;
        }
        boolean z3 = false;
        if (rVar != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (rVar == null) {
            wmc h3 = j45.h(fue);
            if (h3 instanceof r) {
                rVar = (r) h3;
            } else {
                rVar = null;
            }
        }
        if (rVar == null) {
            kg8.l("CacheAlbumHelper", 3, "createOrUpdateLocalAlbum localAlbum is null !", null);
            return null;
        }
        String str2 = aVar.b;
        if (str2 == null || str2.length() == 0) {
            z3 = true;
        }
        if (!z3) {
            rVar.m = aVar.b;
        }
        ArrayList arrayList = new ArrayList(aVar.e);
        r.a aVar2 = rVar.C;
        if (aVar2 instanceof r.a) {
            aVar2.b = i2;
            synchronized (aVar2) {
                aVar2.f13586a.clear();
                aVar2.f13586a.addAll(arrayList);
            }
            aVar2.e = str;
            aVar2.f = aVar.p;
            aVar2.c = rVar.u(z);
            aVar2.k(aVar.f13970a);
            CoverItem coverItem2 = aVar.n;
            if (!(coverItem2 == null || (filePath = coverItem2.getFilePath()) == null)) {
                boolean contains = CollectionsKt.contains(aVar.e, com.oplus.gallery.standard_lib.file.utils.a.d(filePath));
                if (!contains) {
                    kg8.c("CacheAlbumHelper", 3, new bt2(filePath, aVar));
                }
                if (!contains) {
                    filePath = null;
                }
                if (filePath != null) {
                    coverItem = aVar.n;
                }
            }
            aVar2.h = coverItem;
        }
        rVar.d0(aVar2);
        rVar.a0();
        k(z2, rVar, aVar, sb);
        return rVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v11, types: [T, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List d(int r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "conditionKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "groupKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "0 , "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.element = r1
            r1 = 3
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x008d
            com.oplus.aiunit.vision.ebi$a r2 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x008d
            r2.<init>()     // Catch: all -> 0x008d
            r3 = 4
            r2.f6623a = r3     // Catch: all -> 0x008d
            r2.b = r1     // Catch: all -> 0x008d
            java.lang.String r3 = "album_set_scene"
            r2.a(r3, r7)     // Catch: all -> 0x008d
            java.lang.String r7 = "album_set_scene_condition"
            r2.a(r7, r6)     // Catch: all -> 0x008d
            r6 = 0
            r7 = 1
            r3 = 0
            if (r8 == 0) goto L_0x0054
            int r4 = r8.length()     // Catch: all -> 0x008d
            if (r4 <= 0) goto L_0x0048
            r4 = r7
            goto L_0x0049
        L_0x0048:
            r4 = r3
        L_0x0049:
            if (r4 == 0) goto L_0x004c
            goto L_0x004d
        L_0x004c:
            r8 = r6
        L_0x004d:
            if (r8 == 0) goto L_0x0054
            java.lang.String r4 = "include_album_flags"
            r2.a(r4, r8)     // Catch: all -> 0x008d
        L_0x0054:
            if (r9 == 0) goto L_0x0069
            int r8 = r9.length()     // Catch: all -> 0x008d
            if (r8 <= 0) goto L_0x005d
            goto L_0x005e
        L_0x005d:
            r7 = r3
        L_0x005e:
            if (r7 == 0) goto L_0x0061
            goto L_0x0062
        L_0x0061:
            r9 = r6
        L_0x0062:
            if (r9 == 0) goto L_0x0069
            java.lang.String r6 = "exclude_album_flags"
            r2.a(r6, r9)     // Catch: all -> 0x008d
        L_0x0069:
            java.lang.String[] r6 = com.oplus.aiunit.vision.ys2.i     // Catch: all -> 0x008d
            r2.f = r6     // Catch: all -> 0x008d
            com.oplus.aiunit.vision.qf0 r6 = new com.oplus.aiunit.vision.qf0     // Catch: all -> 0x008d
            r6.<init>()     // Catch: all -> 0x008d
            r2.m = r6     // Catch: all -> 0x008d
            r2.l = r5     // Catch: all -> 0x008d
            com.oplus.aiunit.vision.ebi r5 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x008d
            r5.<init>(r2)     // Catch: all -> 0x008d
            java.lang.Object r5 = r5.a()     // Catch: all -> 0x008d
            java.lang.String r6 = "exec(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: all -> 0x008d
            r0.element = r5     // Catch: all -> 0x008d
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008d
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x008d
            goto L_0x0098
        L_0x008d:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x0098:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x00aa
            java.lang.String r6 = "CacheAlbumHelper"
            java.lang.String r7 = "getAlbumList error "
            com.oplus.aiunit.vision.kg8.l(r6, r1, r7, r5)
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            return r5
        L_0x00aa:
            T r5 = r0.element
            java.util.List r5 = (java.util.List) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ys2.d(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    public static ArrayList e(int i2, List list, boolean z) {
        fue fue;
        fue g2;
        ArrayList a2 = k90.a(list, "albumList");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.foundation.database.album.entry.a aVar = (com.oplus.gallery.foundation.database.album.entry.a) it.next();
            f12691a.getClass();
            Map map = (Map) c.getValue();
            Map map2 = (Map) e.getValue();
            Map map3 = (Map) g.getValue();
            fue fue2 = t1l.G1;
            fue fue3 = t1l.H1;
            fue fue4 = t1l.E1;
            fue fue5 = t1l.L0;
            if (z) {
                map = (Map) b.getValue();
                map2 = (Map) d.getValue();
                map3 = (Map) f.getValue();
                fue2 = t1l.I1;
                fue3 = t1l.J1;
                fue4 = t1l.F1;
                fue5 = t1l.v1;
            }
            int i3 = aVar.f13970a;
            if (i3 == pr4.a()) {
                fue = g(i2, map);
            } else if (i3 == pr4.k()) {
                fue = g(i2, map2);
            } else if (i3 == pr4.c()) {
                fue = g(i2, map3);
            } else if (i3 == pr4.e()) {
                if (!j()) {
                    Pair h2 = h(map, i2, aVar);
                    if (h2 != null) {
                        fue = (fue) h2.getFirst();
                    }
                    fue = null;
                } else if ((i2 & 2) == 2) {
                    fue = z1n.a(i2, fue2);
                } else {
                    fue = z1n.a(i2, fue3);
                }
            } else if (i3 == pr4.b()) {
                fue = z1n.a(i2, fue4);
            } else if (i3 == pr4.i()) {
                fue = z1n.a(i2, fue5);
            } else if (i3 == pr4.w()) {
                fue = z1n.a(i2, a2l.f1766a);
            } else {
                Map map4 = (Map) ((Map) h.getValue()).get(Integer.valueOf(aVar.f13970a));
                if (map4 == null || (g2 = g(i2, map4)) == null) {
                    Pair h3 = h(map, i2, aVar);
                    if (h3 != null) {
                        fue = (fue) h3.getFirst();
                    }
                    fue = null;
                } else {
                    fue = g2;
                }
            }
            if (fue != null) {
                a2.add(fue);
            }
        }
        return a2;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v12, types: [T, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v22, types: [T, java.lang.StringBuilder] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01c2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList f(int r18, java.util.List r19, boolean r20, boolean r21) {
        /*
        // Method dump skipped, instructions count: 656
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ys2.f(int, java.util.List, boolean, boolean):java.util.ArrayList");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006a A[ORIG_RETURN, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.fue g(int r6, java.util.Map r7) {
        /*
            r0 = r6 & 3
            r1 = 3
            r2 = 1024(0x400, float:1.435E-42)
            r3 = 2
            r4 = 1
            r5 = 256(0x100, float:3.59E-43)
            if (r0 != r1) goto L_0x000c
            goto L_0x0024
        L_0x000c:
            r0 = r6 & 256(0x100, float:3.59E-43)
            if (r0 != r5) goto L_0x0012
            r0 = r5
            goto L_0x0025
        L_0x0012:
            r0 = r6 & 1
            if (r0 != r4) goto L_0x0018
            r0 = r4
            goto L_0x0025
        L_0x0018:
            r0 = r6 & 2
            if (r0 != r3) goto L_0x001e
            r0 = r3
            goto L_0x0025
        L_0x001e:
            r0 = r6 & 1024(0x400, float:1.435E-42)
            if (r0 != r2) goto L_0x0024
            r0 = r2
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            if (r0 == r4) goto L_0x0059
            if (r0 == r3) goto L_0x004e
            if (r0 == r5) goto L_0x0043
            if (r0 == r2) goto L_0x0038
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object r7 = r7.get(r0)
            com.oplus.aiunit.vision.fue r7 = (com.oplus.aiunit.vision.fue) r7
            goto L_0x0063
        L_0x0038:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r7 = r7.get(r0)
            com.oplus.aiunit.vision.fue r7 = (com.oplus.aiunit.vision.fue) r7
            goto L_0x0063
        L_0x0043:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Object r7 = r7.get(r0)
            com.oplus.aiunit.vision.fue r7 = (com.oplus.aiunit.vision.fue) r7
            goto L_0x0063
        L_0x004e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r7 = r7.get(r0)
            com.oplus.aiunit.vision.fue r7 = (com.oplus.aiunit.vision.fue) r7
            goto L_0x0063
        L_0x0059:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r7 = r7.get(r0)
            com.oplus.aiunit.vision.fue r7 = (com.oplus.aiunit.vision.fue) r7
        L_0x0063:
            if (r7 == 0) goto L_0x006a
            com.oplus.aiunit.vision.fue r6 = com.oplus.aiunit.vision.z1n.a(r6, r7)
            goto L_0x006b
        L_0x006a:
            r6 = 0
        L_0x006b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ys2.g(int, java.util.Map):com.oplus.aiunit.vision.fue");
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.Pair h(java.util.Map r20, int r21, com.oplus.gallery.foundation.database.album.entry.a r22) {
        /*
        // Method dump skipped, instructions count: 354
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ys2.h(java.util.Map, int, com.oplus.gallery.foundation.database.album.entry.a):kotlin.Pair");
    }

    /* JADX WARN: Type inference failed for: r11v13, types: [T, java.lang.Object] */
    public static List i(List list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "coverItemPaths");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        long currentTimeMillis = System.currentTimeMillis();
        if (list.isEmpty()) {
            return null;
        }
        String d2 = w07.d(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, i.INSTANCE, 31, null));
        t8j t8j = new t8j();
        String e2 = dg2.e(qwb.h0(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(e2, "buildProjection(...)");
        t8j.i(e2);
        t8j.b("local_media");
        t8j.k("(is_trashed  =  0  AND  _data  IN  " + d2 + ')');
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new wlc();
            aVar.f = t8j.toString();
            aVar.g = (String[]) list.toArray(new String[0]);
            objectRef.element = new gfi(aVar).a();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            kg8.l("CacheAlbumHelper", 3, "queryMediaItemList error ", r11);
            return null;
        }
        kg8.c("CacheAlbumHelper", 3, new h(objectRef, System.currentTimeMillis() - currentTimeMillis));
        return (List) objectRef.element;
    }

    @JvmStatic
    public static final boolean j() {
        if (ps7.j()) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (hh2.e(context)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x003e: INVOKE  (r1v0 int A[REMOVE]) = (r7v0 com.oplus.aiunit.vision.shc) type: VIRTUAL call: com.oplus.aiunit.vision.shc.l0():int), (wrap: char : ?: SGET   com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR char), (wrap: int : 0x004a: IGET  (r1v2 int A[REMOVE]) = (r8v0 com.oplus.gallery.foundation.database.album.entry.a) com.oplus.gallery.foundation.database.album.entry.a.i int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char)] */
    public static void k(boolean z, shc shc, com.oplus.gallery.foundation.database.album.entry.a aVar, StringBuilder sb) {
        boolean isEmpty;
        if (!z) {
            if (!shc.V()) {
                synchronized (shc.f) {
                    isEmpty = shc.g.isEmpty();
                }
                if (!isEmpty) {
                }
            }
            if (!shc.r && shc.s <= -1) {
                long currentTimeMillis = System.currentTimeMillis();
                shc.r = true;
                BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(currentTimeMillis) { // from class: com.oplus.aiunit.vision.qhc
                    public final /* synthetic */ long b;

                    {
                        this.b = r2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        CoroutineScope coroutineScope = (CoroutineScope) obj;
                        Continuation continuation = (Continuation) obj2;
                        shc shc2 = shc.this;
                        shc2.r = false;
                        int i2 = shc2.s;
                        if (i2 != shc2.u0()) {
                            shc2.W(null);
                        }
                        kg8.f(shc2.Q(), null, 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0020: INVOKE  
                              (wrap: java.lang.String : 0x0015: INVOKE  (r0v1 java.lang.String A[REMOVE]) = (r7v2 'shc2' com.oplus.aiunit.vision.shc) type: VIRTUAL call: com.oplus.aiunit.vision.wmc.Q():java.lang.String)
                              (null java.lang.Throwable)
                              (wrap: com.oplus.aiunit.vision.rhc : 0x001d: CONSTRUCTOR  (r2v0 com.oplus.aiunit.vision.rhc A[REMOVE]) = 
                              (r7v2 'shc2' com.oplus.aiunit.vision.shc)
                              (wrap: long : 0x001b: IGET  (r3v0 long A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.vision.qhc A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.qhc.b long)
                              (r6v3 'i2' int)
                             call: com.oplus.aiunit.vision.rhc.<init>(com.oplus.aiunit.vision.shc, long, int):void type: CONSTRUCTOR)
                             type: STATIC call: com.oplus.aiunit.vision.kg8.f(java.lang.String, java.lang.Throwable, kotlin.jvm.functions.Function0):void in method: com.oplus.aiunit.vision.qhc.invoke(java.lang.Object, java.lang.Object):java.lang.Object, file: classes8.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.rhc, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                            	... 15 more
                            */
                        /*
                            this = this;
                            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                            r6 = 0
                            com.oplus.aiunit.vision.shc r7 = com.oplus.aiunit.vision.shc.this
                            r7.r = r6
                            int r6 = r7.s
                            int r0 = r7.u0()
                            r1 = 0
                            if (r6 == r0) goto L_0x0015
                            r7.W(r1)
                        L_0x0015:
                            java.lang.String r0 = r7.Q()
                            com.oplus.aiunit.vision.rhc r2 = new com.oplus.aiunit.vision.rhc
                            long r3 = r5.b
                            r2.<init>(r7, r3, r6)
                            com.oplus.aiunit.vision.kg8.f(r0, r1, r2)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qhc.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                });
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(shc.l0());
        sb2.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
        sb2.append(aVar.i);
        sb2.append(FileHighlighter.PARAMS_DIVIDER);
        sb.append(sb2.toString());
        int l0 = shc.l0();
        int i2 = aVar.i;
        if (l0 <= 0 || l0 == i2) {
            l0 = i2;
        }
        shc.E0(l0, -1, -1);
    }

    public static void l(int i2, int i3, boolean z, boolean z2) {
        if (i2 == -1 || i3 == -1) {
            kg8.H("CacheAlbumHelper", 3, new j(i2, i3));
            return;
        }
        kg8.c("CacheAlbumHelper", 3, new k(i2, i3, z));
        m(i3, CollectionsKt.listOf(new com.oplus.gallery.foundation.database.album.entry.a(i2, 0, null, "")), z, z2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void m(int r16, java.util.List r17, boolean r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 534
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ys2.m(int, java.util.List, boolean, boolean):void");
    }
}
