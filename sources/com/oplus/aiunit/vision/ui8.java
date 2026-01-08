package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bad;
import com.oplus.aiunit.vision.yvh;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GainmapDecodeHelper.kt */
@SourceDebugExtension({"SMAP\nGainmapDecodeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GainmapDecodeHelper.kt\ncom/oplus/gallery/standard_lib/codec/utils/GainmapDecodeHelper$findGainmapOffset$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,167:1\n1864#2,3:168\n288#2,2:171\n*S KotlinDebug\n*F\n+ 1 GainmapDecodeHelper.kt\ncom/oplus/gallery/standard_lib/codec/utils/GainmapDecodeHelper$findGainmapOffset$1\n*L\n77#1:168,3\n88#1:171,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ui8 extends Lambda implements Function0<Long> {
    final /* synthetic */ String $filePath;

    /* compiled from: GainmapDecodeHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $filePath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$filePath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q62.a(que.b, this.$filePath, new StringBuilder("findGainmapOffset. Failed. invalid gain offset. path="));
        }
    }

    /* compiled from: GainmapDecodeHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $filePath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$filePath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q62.a(que.b, this.$filePath, new StringBuilder("findGainmapOffset. Failed. no jpegSections. path="));
        }
    }

    /* compiled from: GainmapDecodeHelper.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $filePath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$filePath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q62.a(que.b, this.$filePath, new StringBuilder("findGainmapOffset. Failed. no mpfInfo. path="));
        }
    }

    /* compiled from: GainmapDecodeHelper.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $filePath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$filePath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q62.a(que.b, this.$filePath, new StringBuilder("findGainmapOffset. Failed. no primaryXmpInfo. path="));
        }
    }

    /* compiled from: GainmapDecodeHelper.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "findGainmapOffset. Failed.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ui8(String str) {
        super(0);
        this.$filePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        Object obj;
        InputStream a2;
        Pair pair;
        yvh yvh;
        bad bad;
        Object obj2;
        List<bad.b> list;
        String str = this.$filePath;
        try {
            Result.Companion companion = Result.Companion;
            a2 = new tv7(str).a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (a2 != null) {
            Logger logger = cdb.f2737a;
            ArrayList a3 = cdb.a(a2, (ycb) zcb.b.getValue());
            if (a3 == null) {
                kg8.H("GainmapDecodeHelper", 3, new b(str));
                CloseableKt.closeFinally(a2, null);
                return -1L;
            }
            Iterator it = a3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    pair = null;
                    break;
                }
                pair = ddb.c((adb) it.next());
                if (pair != null) {
                    break;
                }
            }
            if (!(pair == null || (yvh = (yvh) pair.getSecond()) == null)) {
                Iterator it2 = a3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        bad = null;
                        break;
                    }
                    bad = g25.e(((adb) it2.next()).a());
                    if (bad != null) {
                        break;
                    }
                }
                if (bad == null) {
                    kg8.H("GainmapDecodeHelper", 3, new c(str));
                    CloseableKt.closeFinally(a2, null);
                    return -1L;
                }
                int a4 = vi8.a(a3);
                ArrayList arrayList = new ArrayList();
                List<yvh.a> list2 = yvh.j;
                if (list2 != null) {
                    int i = 0;
                    int i2 = 0;
                    for (Object obj3 : list2) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        yvh.a aVar = (yvh.a) obj3;
                        a1b a1b = new a1b(i);
                        bad.e eVar = bad.c;
                        bad.b bVar = (eVar == null || (list = eVar.f2281a) == null) ? null : list.get(i2);
                        a1b.f1749a = aVar.f12734a;
                        a1b.d = (long) (bVar != null ? bVar.b : 0);
                        String str2 = aVar.b;
                        a1b.b = str2;
                        if (!Intrinsics.areEqual(str2, "Primary")) {
                            a1b.c = (long) ((bVar != null ? bVar.c : 0) + a4);
                        }
                        arrayList.add(a1b);
                        i2 = i3;
                        i = 0;
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it3.next();
                    if (Intrinsics.areEqual(((a1b) obj2).b, "GainMap")) {
                        break;
                    }
                }
                a1b a1b2 = (a1b) obj2;
                long j = a1b2 != null ? a1b2.c : -1;
                if (j <= 0) {
                    kg8.H("GainmapDecodeHelper", 3, new a(str));
                }
                Long valueOf = Long.valueOf(j);
                CloseableKt.closeFinally(a2, null);
                return valueOf;
            }
            kg8.H("GainmapDecodeHelper", 3, new d(str));
            CloseableKt.closeFinally(a2, null);
            return -1L;
        }
        obj = Result.m99constructorimpl(null);
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.m("GainmapDecodeHelper", 3, r0, e.INSTANCE);
        }
        return -1L;
    }
}
