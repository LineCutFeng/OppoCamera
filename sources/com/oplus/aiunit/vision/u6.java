package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.util.SizeF;
import com.oplus.aiunit.open.aiface.plugin.AIFaceConstant;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.abilities.config.SensitiveFuncBanItem;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.FaceFrameState;
import com.oplus.gallery.photoeditor.editingvvm.operating.SaveStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.codec.language.Soundex;

/* compiled from: AIBestTakeVM.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 Timing.kt\nkotlin/system/TimingKt\n+ 8 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n+ 9 Rect.kt\nandroidx/core/graphics/RectKt\n+ 10 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 11 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,2043:1\n1#2:2044\n1#2:2046\n1#2:2058\n1#2:2139\n1#2:2163\n1#2:2168\n1#2:2176\n1#2:2250\n2634#3:2045\n1855#3,2:2047\n1855#3:2049\n1855#3,2:2050\n1856#3:2052\n1855#3:2053\n1855#3,2:2054\n1856#3:2056\n2634#3:2057\n1549#3:2067\n1620#3,3:2068\n766#3:2071\n857#3,2:2072\n1963#3,14:2074\n766#3:2088\n857#3,2:2089\n766#3:2091\n857#3:2092\n1747#3,3:2095\n858#3:2099\n1963#3,14:2100\n1726#3,3:2135\n766#3:2152\n857#3,2:2153\n766#3:2164\n857#3,2:2165\n2634#3:2167\n2645#3:2175\n1864#3,2:2177\n288#3,2:2179\n1866#3:2181\n1477#3:2189\n1502#3,3:2190\n1505#3,3:2200\n1360#3:2212\n1446#3,5:2213\n819#3:2218\n847#3,2:2219\n1477#3:2221\n1502#3,3:2222\n1505#3,3:2232\n1549#3:2237\n1620#3,3:2238\n1549#3:2241\n1620#3,3:2242\n1549#3:2245\n1620#3,3:2246\n288#3,2:2251\n1855#3,2:2253\n1855#3,2:2258\n766#3:2265\n857#3,2:2266\n1963#3,14:2269\n1855#3,2:2283\n1747#3,3:2288\n77#4:2059\n551#5:2060\n536#5,6:2061\n526#5:2155\n511#5,6:2156\n551#5:2182\n536#5,6:2183\n372#5,7:2193\n526#5:2205\n511#5,6:2206\n372#5,7:2225\n187#6,2:2093\n189#6:2098\n167#6,3:2132\n563#6:2138\n76#6:2140\n96#6,5:2141\n76#6:2146\n96#6,5:2147\n563#6:2162\n215#6,2:2203\n215#6,2:2235\n563#6:2249\n215#6,2:2262\n215#6:2264\n216#6:2268\n17#7,6:2114\n17#7,6:2120\n17#7,6:2126\n68#8,6:2169\n344#9,3:2255\n344#9,3:2285\n29#10:2260\n81#11:2261\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM\n*L\n687#1:2046\n850#1:2058\n1146#1:2139\n1155#1:2163\n1163#1:2168\n1173#1:2176\n1364#1:2250\n687#1:2045\n732#1:2047,2\n751#1:2049\n754#1:2050,2\n751#1:2052\n772#1:2053\n773#1:2054,2\n772#1:2056\n850#1:2057\n932#1:2067\n932#1:2068,3\n952#1:2071\n952#1:2072,2\n952#1:2074,14\n954#1:2088\n954#1:2089,2\n956#1:2091\n956#1:2092\n958#1:2095,3\n956#1:2099\n960#1:2100,14\n1137#1:2135,3\n1151#1:2152\n1151#1:2153,2\n1156#1:2164\n1156#1:2165,2\n1163#1:2167\n1173#1:2175\n1173#1:2177,2\n1176#1:2179,2\n1173#1:2181\n1202#1:2189\n1202#1:2190,3\n1202#1:2200,3\n1214#1:2212\n1214#1:2213,5\n1215#1:2218\n1215#1:2219,2\n1216#1:2221\n1216#1:2222,3\n1216#1:2232,3\n1327#1:2237\n1327#1:2238,3\n1328#1:2241\n1328#1:2242,3\n1329#1:2245\n1329#1:2246,3\n1368#1:2251,2\n1405#1:2253,2\n1662#1:2258,2\n1701#1:2265\n1701#1:2266,2\n1712#1:2269,14\n1731#1:2283,2\n1739#1:2288,3\n882#1:2059\n932#1:2060\n932#1:2061,6\n1155#1:2155\n1155#1:2156,6\n1202#1:2182\n1202#1:2183,6\n1202#1:2193,7\n1213#1:2205\n1213#1:2206,6\n1216#1:2225,7\n957#1:2093,2\n957#1:2098\n1059#1:2132,3\n1146#1:2138\n1150#1:2140\n1150#1:2141,5\n1151#1:2146\n1151#1:2147,5\n1155#1:2162\n1203#1:2203,2\n1217#1:2235,2\n1364#1:2249\n1682#1:2262,2\n1698#1:2264\n1698#1:2268\n1026#1:2114,6\n1042#1:2120,6\n1054#1:2126,6\n1164#1:2169,6\n1644#1:2255,3\n1760#1:2285,3\n1673#1:2260\n1673#1:2261\n*E\n"})
/* loaded from: classes10.dex */
public final class u6 extends s96 {
    public final a A;
    public final w B;
    public final y C;
    public final c D;
    public final p E;
    public final u F;
    public Job G;
    public Job H;
    public Job O;
    public final e P;
    public final v U;
    public final i V;
    public final z W;
    public gc b0;
    public com.oplus.gallery.framework.abilities.editing.sink.a f;
    public final k8i<List<wn7>> g;
    public final k8i<gn7> h;
    public final k8i<gn7> i;
    public final k8i<AIBestTakeState> j;
    public final k8i<Bitmap> k;
    public final l m;
    public final q n;
    public final k8i<Size> o;
    public ColorSpace r;
    public Size s;
    public SizeF t;
    public RectF v;
    public boolean w;
    public Function0<Unit> x;
    public final h y;
    public final o z;
    public final LinkedHashMap l = new LinkedHashMap();
    public Map<y15, ? extends List<? extends y15>> p = MapsKt.emptyMap();
    public final Lazy q = LazyKt.lazy(new m(this));
    public List<y15> u = new ArrayList();
    public final x Q = new x(this);
    public final t R = new t(this);
    public final f S = new f(this);
    public final g T = new g(this);
    public final w2 X = new w2(this.d);
    public final Lazy Y = LazyKt.lazy(new d(this));
    public final i6 Z = new i6(this.d);
    public final j a0 = j.INSTANCE;

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<AIBestTakeState, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10658a;

        public a(u6 u6Var) {
            this.f10658a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(AIBestTakeState aIBestTakeState) {
            AIBestTakeState aIBestTakeState2 = aIBestTakeState;
            Intrinsics.checkNotNullParameter(aIBestTakeState2, BusinessConstants.PARAM_ARG);
            k8i<AIBestTakeState> k8i = this.f10658a.j;
            if (k8i != null) {
                k8i.a(aIBestTakeState2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "asFaceFrame: exceed max ref count, no need to fill in data.";
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10659a;

        public c(u6 u6Var) {
            this.f10659a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            int i;
            w2 w2Var = this.f10659a.X;
            if (((Boolean) w2Var.h.getValue()).booleanValue()) {
                i = 200;
            } else {
                i = 500;
            }
            w2Var.c().N(i);
            kg8.c("AIBestTakeVM", 3, r7.INSTANCE);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<m2> {
        final /* synthetic */ u6 this$0;

        /* compiled from: AIBestTakeVM.kt */
        /* loaded from: classes10.dex */
        public static final class a implements qie {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ u6 f10660a;

            public a(u6 u6Var) {
                this.f10660a = u6Var;
            }

            /* JADX WARNING: Removed duplicated region for block: B:75:0x0070 A[SYNTHETIC] */
            @Override // com.oplus.aiunit.vision.qie
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object a(java.util.Map r27, com.oplus.aiunit.vision.q2 r28) {
                /*
                // Method dump skipped, instructions count: 561
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u6.d.a.a(java.util.Map, com.oplus.aiunit.vision.q2):java.lang.Object");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(u6 u6Var) {
            super(0);
            this.this$0 = u6Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final m2 invoke() {
            m2 m2Var = new m2();
            a aVar = new a(this.this$0);
            Intrinsics.checkNotNullParameter(aVar, "emitter");
            m2Var.f7013a = 6;
            m2Var.b = 8;
            m2Var.d = aVar;
            kg8.c("AIBestTakeOptimizer", 3, new l2(6, 8));
            return m2Var;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10661a;

        public e(u6 u6Var) {
            this.f10661a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            u6 u6Var = this.f10661a;
            u6Var.Z.b();
            Job job = u6Var.G;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            Job job2 = u6Var.H;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            Job job3 = u6Var.O;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            xpa xpa = u6Var.c;
            if (xpa != null) {
                han.e(xpa, "OperatingVM/Action", new qde(R$id.action_finish_strategy, "cancelAIBestTakeRep"));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10662a;

        public f(u6 u6Var) {
            this.f10662a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            n6.b(0);
            kg8.c("AIBestTakeVM", 3, v6.INSTANCE);
            u6 u6Var = this.f10662a;
            u6Var.Z.b();
            Job job = u6Var.G;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            Job job2 = u6Var.H;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            Job job3 = u6Var.O;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            ie72.a(false, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10663a;

        public g(u6 u6Var) {
            this.f10663a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            u6 u6Var = this.f10663a;
            xpa xpa = u6Var.c;
            if (xpa != null) {
                han.m(xpa, "PreviewVM/PreviewRenderState", false, new a7(ie72));
            }
            kg8.c("AIBestTakeVM", 3, b7.INSTANCE);
            kg8.c("AIBestTakeVM", 3, y6.INSTANCE);
            a0k.L(u6Var.f9810a.b, new z6(u6Var));
            n6.b(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10664a;

        public h(u6 u6Var) {
            this.f10664a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            Function0<Unit> function0 = this.f10664a.x;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function1<cee, Unit> {
        final /* synthetic */ u6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(u6 u6Var) {
            super(1);
            this.this$0 = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(cee cee) {
            invoke(cee);
            return Unit.INSTANCE;
        }

        public final void invoke(cee cee) {
            boolean z;
            List<wn7> list;
            List<wn7> list2;
            Intrinsics.checkNotNullParameter(cee, "it");
            u6 u6Var = this.this$0;
            u6Var.getClass();
            if (cee != null) {
                String str = cee.b;
                if (Intrinsics.areEqual(str, "performRedo")) {
                    z = true;
                } else {
                    z = Intrinsics.areEqual(str, "performUndo");
                }
                if (z) {
                    k8i<gn7> k8i = u6Var.i;
                    if (k8i != null) {
                        k8i.a(null);
                    }
                    yde yde = cee.f2759a;
                    boolean z2 = yde instanceof l4;
                    xpa xpa = u6Var.c;
                    if (z2) {
                        for (y15 y15 : CollectionsKt.toList(((l4) yde).i)) {
                            if (!(xpa == null || (list2 = (List) han.b(xpa, "AIBestTakeVM/AIBestTakeFaceFrames")) == null)) {
                                kg8.c("AIBestTakeVM", 3, new u8(y15));
                                Iterator<T> it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        wn7 wn7 = (wn7) it.next();
                                        kg8.c("AIBestTakeVM", 3, new v8(wn7));
                                        if (wn7.b == y15.d) {
                                            for (gn7 gn7 : wn7.h) {
                                                kg8.c("AIBestTakeVM", 3, new w8(gn7));
                                                gn7.c = gn7.b == y15.f12357a;
                                            }
                                            u6Var.w(list2);
                                        }
                                    }
                                }
                            }
                        }
                    } else if (xpa != null && (list = (List) han.b(xpa, "AIBestTakeVM/AIBestTakeFaceFrames")) != null) {
                        for (wn7 wn72 : list) {
                            for (IndexedValue indexedValue : CollectionsKt.withIndex(wn72.h)) {
                                ((gn7) indexedValue.component2()).c = indexedValue.component1() == 0;
                            }
                        }
                        u6Var.w(list);
                    }
                }
            }
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function2<y15, AIBestTakeState, Boolean> {
        public static final j INSTANCE = new j();

        /* compiled from: AIBestTakeVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f10665a;

            static {
                int[] iArr = new int[AIBestTakeState.values().length];
                try {
                    iArr[AIBestTakeState.OPTIMIZING_SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AIBestTakeState.OPTIMIZING_FAIL_SENSITIVE_CONTENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AIBestTakeState.OPTIMIZING_FAIL_TIMEOUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AIBestTakeState.OPTIMIZING_FAIL_NETWORK_ERROR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AIBestTakeState.OPTIMIZING_FAIL_DAILY_REQUEST_LIMIT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AIBestTakeState.OPTIMIZING_FAIL_BUSY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AIBestTakeState.OPTIMIZING_FAIL.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f10665a = iArr;
            }
        }

        public j() {
            super(2);
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0032, code lost:
            if (r1 != 3000405) goto L_0x0017;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0039, code lost:
            if (r2.E == 429) goto L_0x0064;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0041, code lost:
            if (r2.E == 3000429) goto L_0x0064;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0048, code lost:
            if (r2.E == 504) goto L_0x0064;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0050, code lost:
            if (r2.E == 3000502) goto L_0x0064;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x005d, code lost:
            if (r1 != 3000600) goto L_0x0017;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0062, code lost:
            if (r2.E == 0) goto L_0x0064;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke(com.oplus.aiunit.vision.y15 r2, com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState r3) {
            /*
                r1 = this;
                java.lang.String r1 = "face"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                java.lang.String r1 = "state"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
                int[] r1 = com.oplus.aiunit.vision.u6.j.a.f10665a
                int r3 = r3.ordinal()
                r1 = r1[r3]
                r3 = 1
                r0 = 0
                switch(r1) {
                    case 1: goto L_0x0060;
                    case 2: goto L_0x0053;
                    case 3: goto L_0x004b;
                    case 4: goto L_0x0044;
                    case 5: goto L_0x003c;
                    case 6: goto L_0x0035;
                    case 7: goto L_0x0019;
                    default: goto L_0x0017;
                }
            L_0x0017:
                r3 = r0
                goto L_0x0064
            L_0x0019:
                int r1 = r2.E
                r2 = 3000400(0x2dc850, float:4.204456E-39)
                if (r1 == r2) goto L_0x0064
                r2 = 3000505(0x2dc8b9, float:4.204603E-39)
                if (r1 == r2) goto L_0x0064
                r2 = 3000509(0x2dc8bd, float:4.204609E-39)
                if (r1 == r2) goto L_0x0064
                r2 = 3000500(0x2dc8b4, float:4.204596E-39)
                if (r1 == r2) goto L_0x0064
                r2 = 3000405(0x2dc855, float:4.204463E-39)
                if (r1 != r2) goto L_0x0017
                goto L_0x0064
            L_0x0035:
                int r1 = r2.E
                r2 = 429(0x1ad, float:6.01E-43)
                if (r1 != r2) goto L_0x0017
                goto L_0x0064
            L_0x003c:
                int r1 = r2.E
                r2 = 3000429(0x2dc86d, float:4.204497E-39)
                if (r1 != r2) goto L_0x0017
                goto L_0x0064
            L_0x0044:
                int r1 = r2.E
                r2 = 504(0x1f8, float:7.06E-43)
                if (r1 != r2) goto L_0x0017
                goto L_0x0064
            L_0x004b:
                int r1 = r2.E
                r2 = 3000502(0x2dc8b6, float:4.204599E-39)
                if (r1 != r2) goto L_0x0017
                goto L_0x0064
            L_0x0053:
                int r1 = r2.E
                r2 = 3000603(0x2dc91b, float:4.20474E-39)
                if (r1 == r2) goto L_0x0064
                r2 = 3000600(0x2dc918, float:4.204736E-39)
                if (r1 != r2) goto L_0x0017
                goto L_0x0064
            L_0x0060:
                int r1 = r2.E
                if (r1 != 0) goto L_0x0017
            L_0x0064:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u6.j.invoke(com.oplus.aiunit.vision.y15, com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState):java.lang.Boolean");
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ StringBuilder $groupFaceId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(StringBuilder sb) {
            super(0);
            this.$groupFaceId = sb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getGroupFaceId  " + ((Object) this.$groupFaceId);
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends n67<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10666a;

        public l(u6 u6Var) {
            this.f10666a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Boolean b() {
            return Boolean.valueOf(this.f10666a.X.c().O());
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        final /* synthetic */ u6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(u6 u6Var) {
            super(0);
            this.this$0 = u6Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String tag = PhotoEditorType.AI_BESTTAKE.getTag();
            xpa xpa = this.this$0.c;
            return Boolean.valueOf(Intrinsics.areEqual(tag, xpa != null ? (String) han.b(xpa, "InputArgumentsVM/EditType") : null));
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ long $bannedTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j) {
            super(0);
            this.$bannedTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isFunctionBaned: bannedTime = " + this.$bannedTime + " , current time = " + System.currentTimeMillis();
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10667a;

        public o(u6 u6Var) {
            this.f10667a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            u6 u6Var = this.f10667a;
            xpa xpa = u6Var.c;
            if (xpa != null) {
                han.j(xpa, "PreviewVM/PreviewLoaded", new s7(u6Var));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends irk<gn7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10668a;

        public p(u6 u6Var) {
            this.f10668a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(gn7 gn7) {
            gn7 gn72 = gn7;
            Intrinsics.checkNotNullParameter(gn72, BusinessConstants.PARAM_ARG);
            u6 u6Var = this.f10668a;
            u6Var.getClass();
            if (u6.u()) {
                u6Var.x(AIBestTakeState.OPTIMIZING_FAIL_BAN);
                kg8.c("AIBestTakeVM", 3, w7.INSTANCE);
            } else {
                Job job = u6Var.H;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                u6Var.H = null;
                Job job2 = u6Var.O;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                u6Var.O = null;
                u6Var.H = BuildersKt__Builders_commonKt.launch$default(u6Var, null, null, new x7(u6Var, gn72, null), 3, null);
                u6Var.O = BuildersKt__Builders_commonKt.launch$default(u6Var, null, null, new y7(u6Var, null), 3, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends n67<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10669a;

        public q(u6 u6Var) {
            this.f10669a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Boolean b() {
            w2 w2Var = this.f10669a.X;
            return Boolean.valueOf(w2Var.c().r(w2Var.f11527a));
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeVM$publishFaceFrames$1", f = "AIBestTakeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class r extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<wn7> $faceFrames;
        int label;
        final /* synthetic */ u6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(u6 u6Var, List<wn7> list, Continuation<? super r> continuation) {
            super(2, continuation);
            this.this$0 = u6Var;
            this.$faceFrames = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new r(this.this$0, this.$faceFrames, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k8i<List<wn7>> k8i = this.this$0.g;
                if (k8i != null) {
                    k8i.a(this.$faceFrames);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((r) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeVM$publishState$1", f = "AIBestTakeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class s extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AIBestTakeState $state;
        int label;
        final /* synthetic */ u6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(u6 u6Var, AIBestTakeState aIBestTakeState, Continuation<? super s> continuation) {
            super(2, continuation);
            this.this$0 = u6Var;
            this.$state = aIBestTakeState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.this$0, this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k8i<AIBestTakeState> k8i = this.this$0.j;
                if (k8i != null) {
                    k8i.a(this.$state);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((s) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class t extends irk<dee, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10670a;

        public t(u6 u6Var) {
            this.f10670a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dee dee) {
            dee dee2 = dee;
            Intrinsics.checkNotNullParameter(dee2, BusinessConstants.PARAM_ARG);
            u6 u6Var = this.f10670a;
            u6Var.y(null, null);
            a0k.L(u6Var.f9810a.b, new z7(dee2));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class u extends irk<gn7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10671a;

        public u(u6 u6Var) {
            this.f10671a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(gn7 gn7) {
            gn7 gn72 = gn7;
            Intrinsics.checkNotNullParameter(gn72, BusinessConstants.PARAM_ARG);
            u6 u6Var = this.f10671a;
            u6Var.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(u6Var, null, null, new l8(u6Var, gn72, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function1<SaveStatus, Unit> {
        final /* synthetic */ u6 this$0;

        /* compiled from: AIBestTakeVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "saveStatusObserver  SAVE_BEGIN";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(u6 u6Var) {
            super(1);
            this.this$0 = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SaveStatus saveStatus) {
            invoke(saveStatus);
            return Unit.INSTANCE;
        }

        public final void invoke(SaveStatus saveStatus) {
            Intrinsics.checkNotNullParameter(saveStatus, "it");
            if (saveStatus == SaveStatus.SAVE_BEGIN) {
                kg8.c("AIBestTakeVM", 3, a.INSTANCE);
                u6 u6Var = this.this$0;
                u6Var.getClass();
                kg8.c("AIBestTakeVM", 3, y6.INSTANCE);
                a0k.L(u6Var.f9810a.b, new z6(u6Var));
            }
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class w extends irk<wn7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10672a;

        public w(u6 u6Var) {
            this.f10672a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(wn7 wn7) {
            wn7 wn72 = wn7;
            Intrinsics.checkNotNullParameter(wn72, BusinessConstants.PARAM_ARG);
            this.f10672a.y(null, wn72);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class x extends irk<dee, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10673a;

        public x(u6 u6Var) {
            this.f10673a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(dee dee) {
            dee dee2 = dee;
            Intrinsics.checkNotNullParameter(dee2, BusinessConstants.PARAM_ARG);
            u6 u6Var = this.f10673a;
            u6Var.y(null, null);
            a0k.L(u6Var.f9810a.b, new a8(dee2));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class y extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10674a;

        public y(u6 u6Var) {
            this.f10674a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            this.f10674a.y(null, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class z extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ u6 f10675a;

        public z(u6 u6Var) {
            this.f10675a = u6Var;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            if (bool.booleanValue()) {
                u6 u6Var = this.f10675a;
                u6.z(u6Var, new y8(u6Var), 1);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u6(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        l lVar = new l(this);
        this.m = lVar;
        q qVar = new q(this);
        this.n = qVar;
        h hVar = new h(this);
        this.y = hVar;
        o oVar = new o(this);
        this.z = oVar;
        a aVar = new a(this);
        this.A = aVar;
        w wVar = new w(this);
        this.B = wVar;
        y yVar = new y(this);
        this.C = yVar;
        c cVar = new c(this);
        this.D = cVar;
        p pVar = new p(this);
        this.E = pVar;
        u uVar = new u(this);
        this.F = uVar;
        e eVar = new e(this);
        this.P = eVar;
        v vVar = new v(this);
        this.U = vVar;
        i iVar = new i(this);
        this.V = iVar;
        z zVar = new z(this);
        this.W = zVar;
        xpa xpa = this.c;
        if (xpa != null) {
            this.j = xpa.k("AIBestTakeVM/AIBestTakeState", aVar);
            this.g = xpa.j(null, "AIBestTakeVM/AIBestTakeFaceFrames");
            this.h = xpa.j(null, "AIBestTakeVM/AIBestTakeFaceContentLoaded");
            this.i = xpa.j(null, "AIBestTakeVM/AIBestTakeFaceContentReplaced");
            this.k = xpa.j(null, "AIBestTakeVM/AIBestTakeThumbnail");
            this.o = xpa.j(null, "AIBestTakeVM/AIBestTakeTargetSize");
            xpa.o("AIBestTakeVM/AIBestTakeIsScannerIdle", lVar);
            xpa.o("AIBestTakeVM/AIBestTakeNeedScan", qVar);
            xpa.o("AIBestTakeVM/Launch", oVar);
            xpa.o("AIBestTakeVM/CancelAIBestTake", eVar);
            xpa.o("AIBestTakeVM/SelectTarget", wVar);
            xpa.o("AIBestTakeVM/UnselectTarget", yVar);
            xpa.o("AIBestTakeVM/BackgroundScanTarget", cVar);
            xpa.o("AIBestTakeVM/ManualFaceContent", pVar);
            xpa.o("AIBestTakeVM/AIBestTakeReplaceFace", uVar);
            xpa.o("AIBestTakeVM/AIBestTakeFocusChanged", zVar);
            xpa.o("AIBestTakeVM/AIBestTakeContinueReplacing", hVar);
            han.l(xpa, "OperatingVM/Record", iVar);
            han.l(xpa, "OperatingAction/SaveStatus", vVar);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0171 A[LOOP:4: B:52:0x016b->B:54:0x0171, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x019a A[LOOP:5: B:56:0x0194->B:58:0x019a, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01bb  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01f8  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0229  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0281  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object o(com.oplus.aiunit.vision.u6 r16, java.util.Map r17, kotlin.coroutines.Continuation r18) {
        /*
        // Method dump skipped, instructions count: 917
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u6.o(com.oplus.aiunit.vision.u6, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:153:0x03c2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:213:0x044d */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v21, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v73, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v74, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v58, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v59, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.math.BigDecimal, com.oplus.aiunit.vision.qlc] */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x03c2, code lost:
        if (r2 != false) goto L_0x03fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01e2, code lost:
        if (r6.Y(r4, new com.oplus.aiunit.vision.tpi.a(), new com.oplus.aiunit.vision.z2b(r4, new com.oplus.aiunit.vision.ghd(), com.oplus.aiunit.vision.tpi.d())) == null) goto L_0x01ee;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02c1  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x02e0  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x02e8  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02eb  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0336  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0338  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x03cb  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x03e9  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x03f5  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0402  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x046c  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x0477  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x04cd  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0224  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x022f  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object p(com.oplus.aiunit.vision.u6 r33, android.graphics.Bitmap r34, android.graphics.ColorSpace r35, kotlin.coroutines.Continuation r36) {
        /*
        // Method dump skipped, instructions count: 1300
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u6.p(com.oplus.aiunit.vision.u6, android.graphics.Bitmap, android.graphics.ColorSpace, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static String r(List list) {
        StringBuilder sb = new StringBuilder("key_group_face_id:");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y15 y15 = (y15) it.next();
            sb.append(y15.f12357a);
            sb.append("-");
            sb.append(y15.d);
            sb.append(",");
        }
        kg8.c("AIBestTakeVM", 3, new k(sb));
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static Rect t(y15 y15, Rect rect) {
        cwc<Rect> cwc;
        Rect a2;
        Rect rect2;
        Object obj;
        cwc<Bitmap> cwc2 = p1.f8306a;
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        String c2 = p1.c(y15);
        Object obj2 = p1.c;
        synchronized (obj2) {
            cwc = p1.b;
            a2 = cwc.a(c2);
        }
        if (a2 != null) {
            return a2;
        }
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        StringBuilder sb = new StringBuilder();
        sb.append(y15.f12357a);
        sb.append(Soundex.SILENT_MARKER);
        sb.append(y15.d);
        sb.append(Soundex.SILENT_MARKER);
        Regex regex = new Regex(tmc.a(sb, y15.F, "-.*-optimized_rect"));
        synchronized (obj2) {
            Set<String> keySet = cwc.f3021a.keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
            Iterator<T> it = keySet.iterator();
            while (true) {
                rect2 = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (regex.matches((String) obj)) {
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                rect2 = p1.b.a(str);
            }
        }
        if (rect2 == null) {
            return rect;
        }
        return rect2;
    }

    public static boolean u() {
        long g2 = bq4.g("ai_best_take_banned_time", 0);
        kg8.c("AIBestTakeVM", 3, new n(g2));
        if (g2 > System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static y15 v(List list) {
        y15 y15;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            y15 = null;
        } else {
            Object next = it.next();
            if (!it.hasNext()) {
                y15 = next;
            } else {
                float f2 = ((y15) next).z;
                do {
                    Object next2 = it.next();
                    float f3 = ((y15) next2).z;
                    if (Float.compare(f2, f3) < 0) {
                        next = next2;
                        f2 = f3;
                    }
                } while (it.hasNext());
                y15 = next;
            }
        }
        return y15;
    }

    public static void z(u6 u6Var, y8 y8Var, int i2) {
        Function0 function0 = y8Var;
        if ((i2 & 2) != 0) {
            function0 = s8.INSTANCE;
        }
        u6Var.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(u6Var, Dispatchers.getIO(), null, new t8(0, u6Var, function0, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        Context context = null;
        z(this, null, 3);
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        gc gcVar = new gc(context, new hc(R$string.authorizing_ai_group_photo_statement, com.oplus.gallery.photoeditor.R$string.photoeditorpage_best_take_need_connect_network), AIFaceConstant.DETECT_NAME);
        this.b0 = gcVar;
        gcVar.c(new p8(this), new q8(this));
        m6 m6Var = n6.f7447a;
        m6Var.f7054a = !((Boolean) this.q.getValue()).booleanValue();
        m6Var.j = d6b.e(this.c) ? 1 : 0;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        boolean z2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        super.onDestroy();
        this.x = null;
        Job job = this.G;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.H;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.O;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        m2 m2Var = (m2) this.Y.getValue();
        m2Var.getClass();
        kg8.b("AIBestTakeOptimizer", 3, "stopOptimizing");
        m2Var.i = true;
        m2Var.b();
        this.Z.b();
        i6 i6Var = this.Z;
        i6Var.c = null;
        c9a c9a = i6Var.b;
        if (c9a != null) {
            Context applicationContext = i6Var.f5361a.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(z8a.class);
            } else {
                autoCloseable = null;
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a != null) {
                z8a.r2(c9a.m());
            }
            i6Var.b = null;
        }
        w2 w2Var = this.X;
        baa baa = w2Var.c;
        if (baa != null) {
            baa.close();
        }
        w2Var.c = null;
        faa faa = w2Var.b;
        if (faa != null) {
            faa.close();
        }
        w2Var.b = null;
        n3 n3Var = w2Var.g;
        if (n3Var != null) {
            tpi.f(n3Var);
            w2Var.g = null;
        }
        List<y15> list = this.u;
        boolean z3 = !this.w;
        cwc<Bitmap> cwc = p1.f8306a;
        Intrinsics.checkNotNullParameter(list, "facesToKeep");
        kg8.c("AIBestTakeFaceCache", 3, new l1(list, z3));
        synchronized (p1.c) {
            if (z3) {
                p1.d.clear();
            }
            List<y15> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (y15 y15 : list2) {
                arrayList.add(p1.b(y15));
            }
            p1.d.addAll(arrayList);
            Set<String> keySet = p1.f8306a.f3021a.keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : keySet) {
                if (!StringsKt__StringsKt.contains$default((String) obj, "optimized", false, 2, (Object) null)) {
                    arrayList2.add(obj);
                }
            }
            for (String str : CollectionsKt.toSet(arrayList2)) {
                cwc<Bitmap> cwc2 = p1.f8306a;
                cwc2.getClass();
                Intrinsics.checkNotNullParameter(str, "key");
                cwc2.f3021a.remove(str);
            }
            boolean e2 = bq4.e("is_product_light_low", false, 6);
            cwc<Bitmap> cwc3 = p1.f8306a;
            long size = ((long) cwc3.f3021a.size()) - ((long) p1.d.size());
            if (e2 || size > 20 || (!list.isEmpty())) {
                Set<String> keySet2 = cwc3.f3021a.keySet();
                Intrinsics.checkNotNullExpressionValue(keySet2, "<get-keys>(...)");
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : keySet2) {
                    String str2 = (String) obj2;
                    LinkedHashSet<String> linkedHashSet = p1.d;
                    if (!(linkedHashSet instanceof Collection) || !linkedHashSet.isEmpty()) {
                        for (String str3 : linkedHashSet) {
                            if (new Regex(str3).matches(str2)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (!z2) {
                        arrayList3.add(obj2);
                    }
                }
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    String str4 = (String) it.next();
                    cwc<Bitmap> cwc4 = p1.f8306a;
                    cwc4.getClass();
                    Intrinsics.checkNotNullParameter(str4, "key");
                    cwc4.f3021a.remove(str4);
                }
            }
            kg8.c("AIBestTakeFaceCache", 3, new m1(size));
            Unit unit = Unit.INSTANCE;
        }
        com.oplus.gallery.framework.abilities.editing.sink.a aVar = this.f;
        if (aVar != null) {
            this.f9810a.b.K(IAvSink.AvSinkType.BITMAP, aVar);
            this.f = null;
        }
        xpa xpa = this.c;
        if (xpa != null) {
            han.n(xpa, "AIBestTakeVM/AIBestTakeState", this.A, this.j);
            han.p(xpa, "AIBestTakeVM/AIBestTakeFaceFrames", this.g);
            han.p(xpa, "AIBestTakeVM/AIBestTakeFaceContentLoaded", this.h);
            han.p(xpa, "AIBestTakeVM/AIBestTakeFaceContentReplaced", this.i);
            han.p(xpa, "AIBestTakeVM/AIBestTakeThumbnail", this.k);
            han.p(xpa, "AIBestTakeVM/AIBestTakeTargetSize", this.o);
            xpa.b("AIBestTakeVM/AIBestTakeIsScannerIdle", this.m);
            xpa.b("AIBestTakeVM/AIBestTakeNeedScan", this.n);
            xpa.b("AIBestTakeVM/Launch", this.z);
            xpa.b("AIBestTakeVM/CancelAIBestTake", this.P);
            xpa.b("AIBestTakeVM/SelectTarget", this.B);
            xpa.b("AIBestTakeVM/UnselectTarget", this.C);
            xpa.b("AIBestTakeVM/BackgroundScanTarget", this.D);
            xpa.b("AIBestTakeVM/ManualFaceContent", this.E);
            xpa.b("AIBestTakeVM/AIBestTakeReplaceFace", this.F);
            xpa.b("AIBestTakeVM/AIBestTakeFocusChanged", this.W);
            xpa.b("AIBestTakeVM/AIBestTakeContinueReplacing", this.y);
            xpa.h("OperatingVM/Record", this.V);
            xpa.h("OperatingAction/SaveStatus", this.U);
        }
        gc gcVar = this.b0;
        if (gcVar != null) {
            gcVar.b();
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Redo", this.R);
            xpa.b("OperatingAction/Undo", this.Q);
            xpa.b("OperatingAction/Cancel", this.S);
            xpa.b("OperatingAction/Confirm", this.T);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Redo", this.R);
            xpa.o("OperatingAction/Undo", this.Q);
            xpa.o("OperatingAction/Cancel", this.S);
            xpa.o("OperatingAction/Confirm", this.T);
        }
    }

    public final wn7 q(Map.Entry<? extends y15, ? extends List<? extends y15>> entry, boolean z2) {
        Rect rect;
        Size size;
        Size size2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ArrayList arrayList = new ArrayList();
        y15 y15 = (y15) entry.getKey();
        if (p1.g(y15) != null) {
            arrayList.add(new gn7(2, p1.d(y15), ((y15) entry.getKey()).f12357a, y15.f12357a, z2));
        }
        for (IndexedValue indexedValue : CollectionsKt.withIndex((Iterable) entry.getValue())) {
            int component1 = indexedValue.component1();
            y15 y152 = (y15) indexedValue.component2();
            if (p1.g(y152) != null) {
                if (arrayList.size() <= 4) {
                    int size3 = (((List) entry.getValue()).size() - component1) - 1;
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (((gn7) it.next()).e == y152.A) {
                                z6 = true;
                                continue;
                            } else {
                                z6 = false;
                                continue;
                            }
                            if (z6) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = false;
                    if (!z3 || arrayList.size() + size3 <= 4) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (!z4) {
                        long j2 = ((y15) entry.getKey()).f12357a;
                        long j3 = y152.f12357a;
                        if (z2 || component1 != 0) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        arrayList.add(new gn7(y152.A, p1.d(y152), j2, j3, z5));
                    }
                }
                kg8.c("AIBestTakeVM", 3, b.INSTANCE);
            }
        }
        Size size4 = this.s;
        if (size4 != null) {
            rect = tue.a(z15.b((y15) entry.getKey(), size4));
        } else {
            rect = new Rect();
        }
        long j4 = ((y15) entry.getKey()).f12357a;
        int i2 = ((y15) entry.getKey()).d;
        Size size5 = this.s;
        SizeF sizeF = this.t;
        RectF rectF = this.v;
        Intrinsics.checkNotNullParameter(rect, "faceRect");
        if (size5 == null) {
            size2 = new Size(rect.width(), rect.height());
        } else if (sizeF == null) {
            size2 = new Size(rect.width(), rect.height());
        } else if (rectF == null) {
            size2 = new Size(rect.width(), rect.height());
        } else {
            RectF b2 = xzb.b(new RectF(0.0f, 0.0f, sizeF.getWidth(), sizeF.getHeight()), rectF);
            size = new Size((int) (((float) rect.width()) * (b2.width() / ((float) size5.getWidth()))), (int) (((float) rect.height()) * (b2.height() / ((float) size5.getHeight()))));
            return new wn7(j4, i2, rect, size, FaceFrameState.NORMAL, arrayList);
        }
        size = size2;
        return new wn7(j4, i2, rect, size, FaceFrameState.NORMAL, arrayList);
    }

    public final void w(List<wn7> list) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new r(this, list, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    public final void x(AIBestTakeState aIBestTakeState) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        th = 0;
        if (aIBestTakeState == AIBestTakeState.OPTIMIZING_FAIL_SENSITIVE_CONTENT) {
            Context applicationContext = this.d.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            } else {
                autoCloseable = th;
            }
            yla yla = (yla) autoCloseable;
            if (yla != null) {
                try {
                    yla.s7(SensitiveFuncBanItem.AI_BEST_TAKE);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new s(this, aIBestTakeState, th), 2, null);
    }

    public final void y(List<wn7> list, wn7 wn7) {
        boolean z2;
        FaceFrameState faceFrameState;
        if (list == null) {
            xpa xpa = this.c;
            if (xpa != null) {
                list = (List) han.b(xpa, "AIBestTakeVM/AIBestTakeFaceFrames");
            } else {
                list = null;
            }
        }
        if (list != null) {
            for (wn7 wn72 : list) {
                if (wn7 == null || wn72.f11778a != wn7.f11778a) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                wn72.g = z2;
                if (wn72.h.size() <= 1) {
                    faceFrameState = FaceFrameState.INVISIBLE;
                } else if (z2) {
                    faceFrameState = FaceFrameState.HIGHLIGHT;
                } else {
                    faceFrameState = FaceFrameState.NORMAL;
                }
                Intrinsics.checkNotNullParameter(faceFrameState, "<set-?>");
                wn72.e = faceFrameState;
            }
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            w(arrayList);
        }
    }
}
