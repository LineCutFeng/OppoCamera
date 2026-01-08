package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.kp0;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: OtherCacheAlbumSet.kt */
@SourceDebugExtension({"SMAP\nOtherCacheAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OtherCacheAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/OtherCacheAlbumSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n1855#2,2:271\n1855#2,2:273\n*S KotlinDebug\n*F\n+ 1 OtherCacheAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/OtherCacheAlbumSet\n*L\n87#1:271,2\n203#1:273,2\n*E\n"})
/* loaded from: classes8.dex */
public final class cle extends wke {
    public final boolean u = false;
    public int v = -1;
    public kda w;

    /* compiled from: OtherCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $cacheCount;
        final /* synthetic */ int $countTmp;
        final /* synthetic */ boolean $shouldQuery;
        final /* synthetic */ cle this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, int i, Ref.IntRef intRef, cle cle) {
            super(0);
            this.$shouldQuery = z;
            this.$countTmp = i;
            this.$cacheCount = intRef;
            this.this$0 = cle;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSetCount] shouldQuery=" + this.$shouldQuery + " cacheCount=" + this.$countTmp + "->" + this.$cacheCount.element + " cachedCount=" + this.this$0.v;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cle(Context context, fue fue) {
        super(context, fue);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fue, "path");
        Z(new Uri[]{fa5.a(), j45.f5743a, wq4.a()});
    }

    @Override // com.oplus.aiunit.vision.wke, com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        return (wmc) CollectionsKt.firstOrNull((List<? extends Object>) O(i, 1));
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r10v0 int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r11v0 int)] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c3  */
    @Override // com.oplus.aiunit.vision.wke, com.oplus.aiunit.vision.wmc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.wmc> O(int r10, int r11) {
        /*
            r9 = this;
            java.lang.String r0 = "[getSubMediaSet] start="
            java.lang.String r1 = ", count="
            java.lang.String r0 = com.oplus.aiunit.vision.cfi.a(r0, r10, r1, r11)
            java.lang.String r1 = "OtherCacheAlbumSet"
            r2 = 0
            com.oplus.aiunit.vision.kg8.e(r1, r0, r2)
            if (r10 < 0) goto L_0x00d3
            r0 = 1
            if (r11 >= r0) goto L_0x0015
            goto L_0x00d3
        L_0x0015:
            com.oplus.aiunit.vision.kda r2 = r9.w
            r3 = 3
            if (r2 == 0) goto L_0x001f
            int r2 = r2.d()
            goto L_0x0020
        L_0x001f:
            r2 = r3
        L_0x0020:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: all -> 0x00a6
            com.oplus.aiunit.vision.ebi$a r5 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x00a6
            r5.<init>()     // Catch: all -> 0x00a6
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r6 = r5.e     // Catch: all -> 0x00a6
            r7 = 4
            r5.f6623a = r7     // Catch: all -> 0x00a6
            r5.b = r3     // Catch: all -> 0x00a6
            java.lang.String r7 = "album_set_scene"
            java.lang.String r8 = "2"
            r6.put(r7, r8)     // Catch: all -> 0x00a6
            java.lang.String r7 = "album_set_scene_condition"
            java.lang.String r8 = com.oplus.aiunit.vision.kp0.a.a(r2)     // Catch: all -> 0x00a6
            r6.put(r7, r8)     // Catch: all -> 0x00a6
            java.lang.String r7 = "include_album_flags"
            com.oplus.aiunit.vision.kda r8 = r9.w     // Catch: all -> 0x00a6
            if (r8 == 0) goto L_0x004d
            int r3 = r8.d()     // Catch: all -> 0x00a6
        L_0x004d:
            r3 = r3 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto L_0x0058
            boolean r3 = com.oplus.aiunit.vision.ys2.j()     // Catch: all -> 0x00a6
            if (r3 == 0) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r0 = 0
        L_0x0059:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: all -> 0x00a6
            r6.put(r7, r0)     // Catch: all -> 0x00a6
            java.lang.String r0 = "distinct"
            java.lang.String r3 = "true"
            r6.put(r0, r3)     // Catch: all -> 0x00a6
            com.oplus.aiunit.vision.ys2 r0 = com.oplus.aiunit.vision.ys2.f12691a     // Catch: all -> 0x00a6
            r0.getClass()     // Catch: all -> 0x00a6
            java.lang.String[] r0 = com.oplus.aiunit.vision.ys2.i     // Catch: all -> 0x00a6
            r5.f = r0     // Catch: all -> 0x00a6
            com.oplus.aiunit.vision.qf0 r0 = new com.oplus.aiunit.vision.qf0     // Catch: all -> 0x00a6
            r0.<init>()     // Catch: all -> 0x00a6
            r5.m = r0     // Catch: all -> 0x00a6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x00a6
            r0.<init>()     // Catch: all -> 0x00a6
            r0.append(r10)     // Catch: all -> 0x00a6
            r10 = 44
            r0.append(r10)     // Catch: all -> 0x00a6
            r0.append(r11)     // Catch: all -> 0x00a6
            java.lang.String r10 = r0.toString()     // Catch: all -> 0x00a6
            r5.l = r10     // Catch: all -> 0x00a6
            com.oplus.aiunit.vision.ebi r10 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x00a6
            r10.<init>(r5)     // Catch: all -> 0x00a6
            java.lang.Object r10 = r10.a()     // Catch: all -> 0x00a6
            java.lang.String r11 = "exec(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)     // Catch: all -> 0x00a6
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00a3
            java.lang.Object r11 = kotlin.Result.m99constructorimpl(r11)     // Catch: all -> 0x00a3
            goto L_0x00b3
        L_0x00a3:
            r11 = move-exception
            r4 = r10
            goto L_0x00a8
        L_0x00a6:
            r10 = move-exception
            r11 = r10
        L_0x00a8:
            kotlin.Result$Companion r10 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r11)
            java.lang.Object r11 = kotlin.Result.m99constructorimpl(r10)
            r10 = r4
        L_0x00b3:
            java.lang.Throwable r11 = kotlin.Result.m102exceptionOrNullimpl(r11)
            if (r11 == 0) goto L_0x00c3
            java.lang.String r9 = "[getSubMediaSet] error "
            com.oplus.aiunit.vision.kg8.K(r1, r9, r11)
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            return r9
        L_0x00c3:
            com.oplus.aiunit.vision.ys2 r11 = com.oplus.aiunit.vision.ys2.f12691a
            java.util.List r10 = (java.util.List) r10
            boolean r0 = r9.q
            r11.getClass()
            boolean r9 = r9.u
            java.util.ArrayList r9 = com.oplus.aiunit.vision.ys2.f(r2, r10, r9, r0)
            return r9
        L_0x00d3:
            java.lang.String r9 = "[getSubMediaSet] start < 0 or count < 1"
            com.oplus.aiunit.vision.kg8.K(r1, r9, r2)
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cle.O(int, int):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.wke, com.oplus.aiunit.vision.wmc
    public final int P() {
        int i;
        boolean z;
        Object obj;
        int i2;
        Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this) {
            i = this.v;
        }
        intRef.element = i;
        int i3 = 1;
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                Result.Companion companion = Result.Companion;
                kda kda = this.w;
                int i4 = 3;
                if (kda != null) {
                    i2 = kda.d();
                } else {
                    i2 = 3;
                }
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 4;
                aVar.b = 3;
                aVar.e.put("album_set_scene", "2");
                aVar.e.put("album_set_scene_condition", kp0.a.a(i2));
                kda kda2 = this.w;
                if (kda2 != null) {
                    i4 = kda2.d();
                }
                if ((i4 & 4096) == 0 || !ys2.j()) {
                    i3 = 0;
                }
                aVar.e.put("include_album_flags", String.valueOf(i3));
                aVar.e.put("queryOperation", "2");
                aVar.e.put("distinct", GalleryOpenProvider.STRING_TRUE);
                aVar.m = new gw4();
                Object a2 = new ebi(aVar).a();
                Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
                int intValue = ((Number) a2).intValue();
                intRef.element = intValue;
                synchronized (this) {
                    this.v = intValue;
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.K("OtherCacheAlbumSet", "[getSubMediaSetCount] Exception=", r3);
            }
        }
        kg8.i("OtherCacheAlbumSet", new a(z, i, intRef, this), 2);
        return RangesKt.coerceAtLeast(intRef.element, 0);
    }

    @Override // com.oplus.aiunit.vision.wke, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "OtherCacheAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.w = kda;
    }

    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        synchronized (this) {
            this.v = -1;
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final synchronized List<fue> o() {
        int i;
        if (this.n) {
            this.n = false;
            kda kda = this.w;
            if (kda != null) {
                i = kda.d();
            } else {
                i = 3;
            }
            ys2 ys2 = ys2.f12691a;
            int P = P();
            String a2 = kp0.a.a(i);
            ys2.getClass();
            this.i = ys2.e(i, ys2.d(P, a2, "2", null, null), this.u);
        }
        return new ArrayList(this.i);
    }

    @Override // com.oplus.aiunit.vision.wke, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        ArrayList arrayList = new ArrayList();
        for (wmc wmc : O(0, 4)) {
            List<qlc> s = wmc.s();
            if (!(wmc instanceof cle)) {
                Intrinsics.checkNotNull(s);
                qlc qlc = (qlc) CollectionsKt.firstOrNull((List<? extends Object>) s);
                if (qlc != null) {
                    arrayList.add(qlc);
                }
            }
        }
        return arrayList;
    }
}
