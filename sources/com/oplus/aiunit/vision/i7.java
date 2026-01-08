package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeVM.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$executeOptimizing$2$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n+ 6 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,2043:1\n563#2:2044\n1#3:2045\n1#3:2051\n1#3:2053\n1#3:2062\n2634#4:2046\n766#4:2047\n857#4,2:2048\n2634#4:2050\n2634#4:2052\n288#4,2:2060\n68#5,6:2054\n46#6,3:2063\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$executeOptimizing$2$2\n*L\n1244#1:2044\n1244#1:2045\n1258#1:2051\n1268#1:2053\n1244#1:2046\n1255#1:2047\n1255#1:2048,2\n1258#1:2050\n1268#1:2052\n1276#1:2060,2\n1269#1:2054,6\n1320#1:2063,3\n*E\n"})
/* loaded from: classes10.dex */
public final class i7 extends Lambda implements Function1<List<? extends rb>, Unit> {
    final /* synthetic */ Continuation<Map<y15, ? extends List<? extends y15>>> $continuation;
    final /* synthetic */ boolean $isAutoOpt;
    final /* synthetic */ long $manualOptStart;
    final /* synthetic */ Map<y15, List<y15>> $toOptimizedMap;
    final /* synthetic */ u6 this$0;

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<rb> $optimizedList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<rb> list) {
            super(0);
            this.$optimizedList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$optimizedList, new StringBuilder("executeOptimizing: after optimizing, optimizedList size = "));
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<rb> $optimizedList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<rb> list) {
            super(0);
            this.$optimizedList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeOptimizing: failed, error = " + this.$optimizedList.get(0).b();
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $cvFaceInfo;
        final /* synthetic */ rb $optimized;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(y15 y15, rb rbVar) {
            super(0);
            this.$cvFaceInfo = y15;
            this.$optimized = rbVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("executeOptimizing: cvFaceInfo.data = ");
            xr4.c(que.b, this.$cvFaceInfo.i, sb, " , bitmap = ");
            sb.append(this.$optimized.a());
            sb.append(" , optimized.error = ");
            sb.append(this.$optimized.b());
            return sb.toString();
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeOptimizing: match no cvFaceInfo.";
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeOptimizing: match no main cvFaceInfo.";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.coroutines.Continuation<? super java.util.Map<com.oplus.aiunit.vision.y15, ? extends java.util.List<? extends com.oplus.aiunit.vision.y15>>> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.aiunit.vision.y15, ? extends java.util.List<? extends com.oplus.aiunit.vision.y15>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i7(Continuation<? super Map<y15, ? extends List<? extends y15>>> continuation, Map<y15, ? extends List<? extends y15>> map, u6 u6Var, boolean z, long j) {
        super(1);
        this.$continuation = continuation;
        this.$toOptimizedMap = map;
        this.this$0 = u6Var;
        this.$isAutoOpt = z;
        this.$manualOptStart = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends rb> list) {
        invoke((List<rb>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<rb> list) {
        Unit unit;
        Map.Entry<y15, List<y15>> entry;
        Iterator it;
        Map<y15, List<y15>> map;
        y15 key;
        Object obj;
        Bitmap a2;
        Rect a3;
        Bitmap g;
        boolean z;
        boolean z2;
        xpa xpa;
        qlc qlc;
        qlc qlc2;
        Intrinsics.checkNotNullParameter(list, "optimizedList");
        int i = 3;
        kg8.c("AIBestTakeVM", 3, new a(list));
        String str = "";
        boolean z3 = false;
        boolean z4 = true;
        if (list.size() != 1 || list.get(0).b() == 0) {
            List<rb> list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (((rb) obj2).b() == 0) {
                    arrayList.add(obj2);
                }
            }
            if (!(!arrayList.isEmpty() || (xpa = this.this$0.c) == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null)) {
                for (rb rbVar : list2) {
                    m6 m6Var = n6.f7447a;
                    int b2 = rbVar.b();
                    String e2 = rbVar.e();
                    if (e2 == null) {
                        e2 = str;
                    }
                    n6.c(2, b2, qlc, e2);
                }
            }
            Map<y15, List<y15>> map2 = this.$toOptimizedMap;
            u6 u6Var = this.this$0;
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                rb rbVar2 = (rb) it2.next();
                Iterator<Map.Entry<y15, List<y15>>> it3 = map2.entrySet().iterator();
                while (true) {
                    unit = null;
                    if (!it3.hasNext()) {
                        entry = null;
                        break;
                    }
                    entry = it3.next();
                    if (rbVar2.c() == ((int) entry.getKey().f12357a)) {
                        z2 = z4;
                        continue;
                    } else {
                        z2 = z3;
                        continue;
                    }
                    if (z2) {
                        break;
                    }
                }
                if (entry == null || (key = entry.getKey()) == null) {
                    it = it2;
                    map = map2;
                    kg8.H("AIBestTakeVM", 3, e.INSTANCE);
                    i = 3;
                } else {
                    Iterator<T> it4 = entry.getValue().iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it4.next();
                        y15 y15 = (y15) obj;
                        int d2 = rbVar2.d();
                        Intrinsics.checkNotNullParameter(y15, "cvFaceInfo");
                        if (d2 == y15.hashCode()) {
                            z = z4;
                            continue;
                        } else {
                            z = z3;
                            continue;
                        }
                        if (z) {
                            break;
                        }
                    }
                    y15 y152 = (y15) obj;
                    if (y152 == null) {
                        kg8.H("AIBestTakeVM", i, d.INSTANCE);
                        it = it2;
                        map = map2;
                    } else {
                        kg8.c("AIBestTakeVM", i, new c(y152, rbVar2));
                        y152.E = rbVar2.b();
                        y152.F = (long) rbVar2.c();
                        y152.G = System.currentTimeMillis();
                        if (rbVar2.b() != 0 || (a2 = rbVar2.a()) == null) {
                            it = it2;
                            map = map2;
                        } else {
                            Rect f = rbVar2.f();
                            if (f != null) {
                                Bitmap b3 = r6.b(y152, u6Var.s, a2, rbVar2.f(), u6Var.r);
                                Rect rect = key.b;
                                int width = a2.getWidth();
                                int height = a2.getHeight();
                                if (width > 0 && height > 0) {
                                    float width2 = ((float) rect.width()) / ((float) width);
                                    float height2 = ((float) rect.height()) / ((float) height);
                                    it = it2;
                                    map = map2;
                                    RectF rectF = new RectF(((float) f.left) * width2, ((float) f.top) * height2, ((float) f.right) * width2, ((float) f.bottom) * height2);
                                    RectF rectF2 = new RectF();
                                    float f2 = ((float) rect.left) + rectF.left;
                                    rectF2.left = f2;
                                    rectF2.top = ((float) rect.top) + rectF.top;
                                    rectF2.right = rectF.width() + f2;
                                    rectF2.bottom = rectF.height() + rectF2.top;
                                    rect = tue.a(rectF2);
                                } else {
                                    it = it2;
                                    map = map2;
                                }
                                p1.h(b3, y152);
                                p1.i(y152, rect);
                                Intrinsics.checkNotNullParameter(key, "faceInfo");
                                String c2 = p1.c(key);
                                synchronized (p1.c) {
                                    a3 = p1.b.a(c2);
                                }
                                if (a3 == null && (g = p1.g(key)) != null) {
                                    key.F = (long) rbVar2.c();
                                    key.G = System.currentTimeMillis();
                                    p1.h(r6.b(key, u6Var.s, g, rbVar2.f(), u6Var.r), key);
                                    p1.i(key, rect);
                                }
                                unit = Unit.INSTANCE;
                            } else {
                                it = it2;
                                map = map2;
                            }
                            if (unit == null) {
                                ColorSpace colorSpace = u6Var.r;
                                if (colorSpace == null) {
                                    colorSpace = yk4.c();
                                }
                                w52.I(a2, colorSpace, "saveOptimizedBitmap");
                                p1.h(a2, y152);
                            }
                        }
                        i = 3;
                    }
                }
                z3 = false;
                z4 = true;
                it2 = it;
                map2 = map;
            }
            if (!this.$isAutoOpt) {
                m6 m6Var2 = n6.f7447a;
                long currentTimeMillis = System.currentTimeMillis() - this.$manualOptStart;
                if (currentTimeMillis > 0) {
                    ArrayList arrayList2 = n6.c;
                    arrayList2.add(Long.valueOf(currentTimeMillis));
                    n6.f7447a.i = (long) CollectionsKt___CollectionsKt.averageOfLong(arrayList2);
                }
            }
            try {
                this.$continuation.resumeWith(Result.m99constructorimpl(this.$toOptimizedMap));
                Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            kg8.H("AIBestTakeVM", 3, new b(list));
            Continuation<Map<y15, ? extends List<? extends y15>>> continuation = this.$continuation;
            Map<y15, List<y15>> map3 = this.$toOptimizedMap;
            for (Map.Entry<y15, List<y15>> entry2 : map3.entrySet()) {
                for (y15 y153 : entry2.getValue()) {
                    y153.E = list.get(0).b();
                }
            }
            continuation.resumeWith(Result.m99constructorimpl(map3));
            xpa xpa2 = this.this$0.c;
            if (!(xpa2 == null || (qlc2 = (qlc) han.b(xpa2, "InputArgumentsVM/MediaItem")) == null)) {
                m6 m6Var3 = n6.f7447a;
                int b4 = list.get(0).b();
                String e3 = list.get(0).e();
                if (e3 != null) {
                    str = e3;
                }
                n6.c(2, b4, qlc2, str);
            }
        }
    }
}
