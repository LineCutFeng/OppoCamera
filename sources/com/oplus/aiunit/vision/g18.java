package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import androidx.collection.ArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.ng5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import com.oplus.tbluniformeditor.plugins.ipufilter.bean.BasicToneSourceImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: FilterVM.kt */
@SourceDebugExtension({"SMAP\nFilterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1379:1\n1#2:1380\n1747#3,3:1381\n766#3:1384\n857#3,2:1385\n1855#3,2:1387\n29#4:1389\n29#4:1393\n29#4:1395\n81#5:1390\n81#5:1394\n81#5:1396\n37#6,2:1391\n*S KotlinDebug\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM\n*L\n519#1:1381,3\n709#1:1384\n709#1:1385,2\n772#1:1387,2\n871#1:1389\n881#1:1393\n929#1:1395\n871#1:1390\n881#1:1394\n929#1:1396\n872#1:1391,2\n*E\n"})
/* loaded from: classes10.dex */
public final class g18 extends s96 {
    public static final Lazy<Boolean> S = LazyKt.lazy(c.INSTANCE);
    public static final Lazy<String> T = LazyKt.lazy(d.INSTANCE);
    public static final Lazy<String> U = LazyKt.lazy(e.INSTANCE);
    public List<? extends yde> B;
    public com.oplus.gallery.framework.abilities.editing.sink.a E;
    public IAvSink F;
    public final gmd<Unit> G;
    public final j H;
    public final n O;
    public final m P;
    public final l R;
    public final k8i<List<gz7>> f;
    public final k8i<List<sl6>> g;
    public final k8i<List<y4m>> h;
    public final k8i<Integer> i;
    public final k8i<Integer> j;
    public final k8i<hz1> k;
    public final k8i<Rect[]> l;
    public final k8i<Rect[]> m;
    public com.oplus.gallery.framework.abilities.editing.effect.a n;
    public ArrayList q;
    public final k8i<z08> r;
    public d4a s;
    public c9a t;
    public IAvTrack u;
    public a4a v;
    public Job w;
    public boolean x;
    public boolean y;
    public boolean z;
    public c08 o = new c08((String) null, (String) null, 0.0f, (String) null, 0.0f, 0, false, (Float) null, (Float) null, (Float) null, (Rect[]) null, (hz1) null, 8191);
    public c08 p = new c08((String) null, (String) null, 0.0f, (String) null, 0.0f, 0, false, (Float) null, (Float) null, (Float) null, (Rect[]) null, (hz1) null, 8191);
    public final CopyOnWriteArrayList<y4m> A = new CopyOnWriteArrayList<>();
    public z08 C = new z08(0);
    public final int D = this.d.getResources().getDimensionPixelSize(R$dimen.picture3d_filter_image_item_width);
    public final h Q = new h(this);

    /* compiled from: FilterVM.kt */
    @SourceDebugExtension({"SMAP\nFilterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM$1$1$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1379:1\n37#2,2:1380\n*S KotlinDebug\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM$1$1$1\n*L\n374#1:1380,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<ng5, Unit> {
        final /* synthetic */ g18 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g18 g18) {
            super(1);
            this.this$0 = g18;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ng5 ng5) {
            invoke(ng5);
            return Unit.INSTANCE;
        }

        public final void invoke(ng5 ng5) {
            k8i<Rect[]> k8i;
            Intrinsics.checkNotNullParameter(ng5, "detectingResult");
            kg8.b("FilterVM", 3, "strategyId detectingResult = " + ng5);
            Rect[] rectArr = null;
            ng5.a aVar = ng5 instanceof ng5.a ? (ng5.a) ng5 : null;
            if ((aVar != null ? aVar.f7586a : null) == FaceState.FACE && (k8i = this.this$0.l) != null) {
                List<Rect> list = ((ng5.a) ng5).b;
                if (list != null) {
                    rectArr = (Rect[]) list.toArray(new Rect[0]);
                }
                k8i.a(rectArr);
            }
        }
    }

    /* compiled from: FilterVM.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes10.dex */
    public static final class b extends Enum<b> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ApplyOrigin = new b("ApplyOrigin", 0);
        public static final b RemoveAll = new b("RemoveAll", 1);
        public static final b UseCurrent = new b("UseCurrent", 2);

        private static final /* synthetic */ b[] $values() {
            return new b[]{ApplyOrigin, RemoveAll, UseCurrent};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_filter", false, 4));
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return g18.S.getValue().booleanValue() ? "default" : Const.CMD_FILTER_ORIGINAL;
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return g18.S.getValue().booleanValue() ? "default" : Const.KEY_FILTER_ORIGINAL;
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class f {
        public static String a() {
            return g18.T.getValue();
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4367a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.ApplyOrigin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.RemoveAll.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.UseCurrent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4367a = iArr;
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g18 f4368a;

        public h(g18 g18) {
            this.f4368a = g18;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            g18 g18 = this.f4368a;
            if (g18.y) {
                c08 c08 = g18.p;
                s96.g(g18, new c08(c08.i, c08.j, c08.k, c08.l, c08.m, c08.n, true, c08.q, c08.r, c08.s, c08.t, g18.q(), 128), null, false, null, 14);
            }
            ie72.a(true, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ g18 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(g18 g18) {
            super(0);
            this.this$0 = g18;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[doFilterEffect] faceList:");
            String arrays = Arrays.toString(this.this$0.p.t);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            return sb.toString();
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g18 f4369a;

        public j(g18 g18) {
            this.f4369a = g18;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Code restructure failed: missing block: B:67:0x0163, code lost:
            if (r5 == null) goto L_0x0165;
         */
        /* JADX WARNING: Removed duplicated region for block: B:126:0x024e  */
        /* JADX WARNING: Removed duplicated region for block: B:127:0x0251  */
        @Override // com.oplus.aiunit.vision.n67
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit b() {
            /*
            // Method dump skipped, instructions count: 673
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g18.j.b():java.lang.Object");
        }
    }

    /* compiled from: FilterVM.kt */
    @SourceDebugExtension({"SMAP\nFilterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM$operatingMemoObserver$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1379:1\n766#2:1380\n857#2,2:1381\n*S KotlinDebug\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterVM$operatingMemoObserver$1\n*L\n340#1:1380\n340#1:1381,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<xde, Unit> {
        final /* synthetic */ g18 this$0;

        /* compiled from: FilterVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<operatingMemoObserver> there is no source in extension, try get from memo.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(g18 g18) {
            super(1);
            this.this$0 = g18;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(xde xde) {
            invoke(xde);
            return Unit.INSTANCE;
        }

        public final void invoke(xde xde) {
            Intrinsics.checkNotNullParameter(xde, "operatingMemo");
            g18 g18 = this.this$0;
            Lazy<Boolean> lazy = g18.S;
            if (g18.q() == null) {
                g18 g182 = this.this$0;
                oa3 oa3 = xde.c;
                Integer num = null;
                List<yde> list = oa3 != null ? oa3.b : null;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        String e = ((yde) obj).e();
                        AvEffect.t.f14121a.getClass();
                        if (Intrinsics.areEqual(e, AvEffect.t.b)) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        kg8.c("FilterVM", 3, a.INSTANCE);
                        int i = 0;
                        ArrayMap<String, Object> d = ((yde) arrayList.get(0)).d();
                        k8i<hz1> k8i = g182.k;
                        if (k8i != null) {
                            Object obj2 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_VERSION);
                            Float f = obj2 instanceof Float ? (Float) obj2 : null;
                            float f2 = 0.0f;
                            float floatValue = f != null ? f.floatValue() : 0.0f;
                            Object obj3 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_ENABLE);
                            Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                            boolean booleanValue = bool != null ? bool.booleanValue() : false;
                            Object obj4 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE);
                            float[] fArr = obj4 instanceof float[] ? (float[]) obj4 : null;
                            Object obj5 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_STR);
                            Float f3 = obj5 instanceof Float ? (Float) obj5 : null;
                            float floatValue2 = f3 != null ? f3.floatValue() : 0.0f;
                            Object obj6 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_DVIG);
                            Float f4 = obj6 instanceof Float ? (Float) obj6 : null;
                            if (f4 != null) {
                                f2 = f4.floatValue();
                            }
                            Object obj7 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_MAX_VALUE_IN);
                            Integer num2 = obj7 instanceof Integer ? (Integer) obj7 : null;
                            int intValue = num2 != null ? num2.intValue() : 0;
                            Object obj8 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_TUNE_LUT_ENABLE);
                            Boolean bool2 = obj8 instanceof Boolean ? (Boolean) obj8 : null;
                            cz1 cz1 = new cz1(floatValue, booleanValue, fArr, floatValue2, f2, intValue, bool2 != null ? bool2.booleanValue() : false);
                            Object obj9 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE);
                            float[] fArr2 = obj9 instanceof float[] ? (float[]) obj9 : null;
                            Object obj10 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_LMT_LUT_TABLE);
                            byte[] bArr = obj10 instanceof byte[] ? (byte[]) obj10 : null;
                            Object obj11 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE_WIDTH);
                            Integer num3 = obj11 instanceof Integer ? (Integer) obj11 : null;
                            int intValue2 = num3 != null ? num3.intValue() : 0;
                            Object obj12 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE_HEIGHT);
                            Integer num4 = obj12 instanceof Integer ? (Integer) obj12 : null;
                            int intValue3 = num4 != null ? num4.intValue() : 0;
                            Object obj13 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE_WIDTH);
                            Integer num5 = obj13 instanceof Integer ? (Integer) obj13 : null;
                            int intValue4 = num5 != null ? num5.intValue() : 0;
                            Object obj14 = d.get(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE_HEIGHT);
                            if (obj14 instanceof Integer) {
                                num = (Integer) obj14;
                            }
                            if (num != null) {
                                i = num.intValue();
                            }
                            k8i.a(new hz1(cz1, fArr2, bArr, intValue2, intValue3, intValue4, i));
                        }
                    }
                }
            }
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class m implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g18 f4370a;

        public m(g18 g18) {
            this.f4370a = g18;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Integer num;
            Boolean bool;
            Integer num2;
            List list;
            gz7 gz7;
            int i;
            sl6 sl6;
            Integer num3;
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length >= 3) {
                Object obj = objArr[0];
                List list2 = null;
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    int intValue = num.intValue();
                    Object obj2 = objArr[1];
                    if (obj2 instanceof Boolean) {
                        bool = (Boolean) obj2;
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        Object obj3 = objArr[2];
                        if (obj3 instanceof Integer) {
                            num2 = (Integer) obj3;
                        } else {
                            num2 = null;
                        }
                        if (num2 != null) {
                            int intValue2 = num2.intValue();
                            g18 g18 = this.f4370a;
                            xpa xpa = g18.c;
                            if (xpa != null) {
                                list = (List) han.c(xpa, "FilterVM/FilterList", "FilterSection");
                            } else {
                                list = null;
                            }
                            if (!(list == null || (gz7 = (gz7) list.get(g18.r())) == null)) {
                                if (gz7.h == intValue) {
                                    g18.x = true;
                                } else {
                                    gz7.h = intValue;
                                    xpa xpa2 = g18.c;
                                    if (xpa2 == null || (num3 = (Integer) han.c(xpa2, "FilterVM/CurrentRulerIndex", "FilterSection")) == null) {
                                        i = 0;
                                    } else {
                                        i = num3.intValue();
                                    }
                                    if (intValue2 != i && booleanValue) {
                                        k8i<Integer> k8i = g18.j;
                                        if (k8i != null) {
                                            k8i.a(Integer.valueOf(intValue2));
                                        }
                                        VibratorUtils.e(g18.f9810a.getApplication(), VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, false);
                                    }
                                    if (g18.r() != 0) {
                                        if (xpa2 != null) {
                                            list2 = (List) han.c(xpa2, "FilterVM/MenuItemList", "FilterSection");
                                        }
                                        if (!(list2 == null || (sl6 = (sl6) list2.get(g18.r())) == null)) {
                                            sl6.setCenterText(String.valueOf(intValue));
                                        }
                                    }
                                    g18.p(intValue);
                                }
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends irk<Integer, Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g18 f4371a;

        public n(g18 g18) {
            this.f4371a = g18;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Integer b(Integer num) {
            List list;
            int i;
            gz7 gz7;
            int intValue = num.intValue();
            g18 g18 = this.f4371a;
            g18.getClass();
            kg8.c("FilterVM", 3, new p18(intValue));
            k8i<Integer> k8i = g18.i;
            if (k8i != null) {
                k8i.a(Integer.valueOf(intValue));
            }
            xpa xpa = g18.c;
            if (xpa != null) {
                list = (List) han.c(xpa, "FilterVM/FilterList", "FilterSection");
            } else {
                list = null;
            }
            if (list == null || (gz7 = (gz7) list.get(intValue)) == null) {
                i = 0;
            } else {
                i = gz7.h;
            }
            g18.p(i);
            return Integer.valueOf(i);
        }
    }

    static {
        new f();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g18(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        j jVar = new j(this);
        this.H = jVar;
        n nVar = new n(this);
        this.O = nVar;
        m mVar = new m(this);
        this.P = mVar;
        l lVar = new l(this);
        this.R = lVar;
        xpa xpa = this.c;
        if (xpa != null) {
            this.f = han.g(xpa, "FilterVM/FilterList", "FilterSection");
            this.g = han.g(xpa, "FilterVM/MenuItemList", "FilterSection");
            this.h = han.g(xpa, "FilterVM/ThumbnailList", "FilterSection");
            this.i = han.g(xpa, "FilterVM/CurrentMenuIndex", "FilterSection");
            this.j = han.g(xpa, "FilterVM/CurrentRulerIndex", "FilterSection");
            this.r = han.g(xpa, "FilterVM/UiState", "FilterSection");
            gmd<Unit> gmd = null;
            this.k = xpa.j(null, "FilterVM/BasicToneSource");
            this.l = xpa.j(null, "FilterVM/OriginImageFaceInfo");
            this.m = xpa.j(null, "FilterVM/ThumbnailImageFaceInfo");
            xpa.o("FilterVM/LoadFilters", jVar);
            xpa.o("FilterVM/SelectMenuItem", nVar);
            xpa.o("FilterVM/RulerValue", mVar);
            han.l(xpa, "OperatingVM/OperatingMemo", lVar);
            gmd<Unit> k2 = han.k(xpa, "DetectingVM/DetectByStrategy");
            if (k2 != null) {
                k2.a(new lg5(R$id.strategy_filter, new a(this), true));
                gmd = k2;
            }
            this.G = gmd;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0034, code lost:
        if (r0 != false) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004f, code lost:
        if (r0 != false) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0085, code lost:
        if (r0 == false) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0097, code lost:
        if (r0 == false) goto L_0x0099;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o() {
        /*
            r8 = this;
            boolean r0 = r8.x
            r1 = 1
            if (r0 == 0) goto L_0x00b5
            boolean r0 = r8.z
            if (r0 != 0) goto L_0x000b
            goto L_0x00b5
        L_0x000b:
            com.oplus.aiunit.vision.c08 r3 = r8.p
            com.oplus.aiunit.vision.c08 r0 = r8.o
            java.lang.String r0 = r0.i
            java.lang.String r2 = r3.i
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            r2 = 0
            if (r0 != 0) goto L_0x0088
            com.oplus.aiunit.vision.c08 r0 = r8.o
            java.lang.String r0 = r0.i
            java.lang.String r4 = com.oplus.aiunit.vision.g18.f.a()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r4 = 0
            if (r0 == 0) goto L_0x0036
            com.oplus.aiunit.vision.c08 r0 = r8.p
            float r0 = r0.k
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0033
            r0 = r1
            goto L_0x0034
        L_0x0033:
            r0 = r2
        L_0x0034:
            if (r0 == 0) goto L_0x0099
        L_0x0036:
            com.oplus.aiunit.vision.c08 r0 = r8.p
            java.lang.String r0 = r0.i
            java.lang.String r5 = com.oplus.aiunit.vision.g18.f.a()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L_0x0051
            com.oplus.aiunit.vision.c08 r0 = r8.o
            float r0 = r0.k
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x004e
            r0 = r1
            goto L_0x004f
        L_0x004e:
            r0 = r2
        L_0x004f:
            if (r0 == 0) goto L_0x0099
        L_0x0051:
            com.oplus.aiunit.vision.c08 r0 = r8.o
            java.lang.String r0 = r0.i
            java.lang.String r5 = com.oplus.aiunit.vision.g18.f.a()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L_0x009a
            com.oplus.aiunit.vision.c08 r0 = r8.p
            java.lang.String r0 = r0.i
            java.lang.String r5 = com.oplus.aiunit.vision.g18.f.a()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L_0x009a
            com.oplus.aiunit.vision.c08 r0 = r8.p
            float r0 = r0.k
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0077
            r0 = r1
            goto L_0x0078
        L_0x0077:
            r0 = r2
        L_0x0078:
            if (r0 == 0) goto L_0x0099
            com.oplus.aiunit.vision.c08 r0 = r8.o
            float r0 = r0.k
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0084
            r0 = r1
            goto L_0x0085
        L_0x0084:
            r0 = r2
        L_0x0085:
            if (r0 != 0) goto L_0x009a
            goto L_0x0099
        L_0x0088:
            com.oplus.aiunit.vision.c08 r0 = r8.o
            float r0 = r0.k
            com.oplus.aiunit.vision.c08 r4 = r8.p
            float r4 = r4.k
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0096
            r0 = r1
            goto L_0x0097
        L_0x0096:
            r0 = r2
        L_0x0097:
            if (r0 != 0) goto L_0x009a
        L_0x0099:
            r2 = r1
        L_0x009a:
            r3.p = r2
            r8.p = r3
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 14
            r2 = r8
            com.oplus.aiunit.vision.s96.g(r2, r3, r4, r5, r6, r7)
            r8.y = r1
            com.oplus.aiunit.vision.g18$i r0 = new com.oplus.aiunit.vision.g18$i
            r0.<init>(r8)
            java.lang.String r8 = "FilterVM"
            r1 = 5
            com.oplus.aiunit.vision.kg8.c(r8, r1, r0)
            return
        L_0x00b5:
            r8.x = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g18.o():void");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        List<? extends yde> list;
        super.onCreate();
        if (bq4.e("feature_is_support_project_save", false, 4)) {
            xpa xpa = this.c;
            if (xpa != null) {
                AvEffect.t.f14121a.getClass();
                list = (List) han.d(xpa, "OperatingVM/FindRecordsAfterNonparametric", AvEffect.t.b);
            } else {
                list = null;
            }
            this.B = list;
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        bh1 a2;
        super.onDestroy();
        Job job = this.w;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        v();
        EditingVM editingVM = this.f9810a;
        c9a c9a = editingVM.b.b;
        if (!(c9a == null || (a2 = c9a.a()) == null)) {
            a2.Y0();
            a2.G0("");
        }
        IAvSink iAvSink = this.F;
        if (iAvSink != null) {
            editingVM.b.K(IAvSink.AvSinkType.BITMAP, iAvSink);
            this.F = null;
        }
        xpa xpa = this.c;
        if (xpa != null) {
            han.o(xpa, "FilterVM/FilterList", "FilterSection", this.f);
            han.o(xpa, "FilterVM/MenuItemList", "FilterSection", this.g);
            han.o(xpa, "FilterVM/ThumbnailList", "FilterSection", this.h);
            han.o(xpa, "FilterVM/CurrentMenuIndex", "FilterSection", this.i);
            han.o(xpa, "FilterVM/CurrentRulerIndex", "FilterSection", this.j);
            han.o(xpa, "FilterVM/UiState", "FilterSection", this.r);
            xpa.b("FilterVM/LoadFilters", this.H);
            xpa.b("FilterVM/SelectMenuItem", this.O);
            xpa.b("FilterVM/RulerValue", this.P);
            xpa.h("OperatingVM/OperatingMemo", this.R);
            han.p(xpa, "FilterVM/BasicToneSource", this.k);
            han.p(xpa, "FilterVM/OriginImageFaceInfo", this.l);
            han.p(xpa, "FilterVM/ThumbnailImageFaceInfo", this.m);
            han.s(xpa, "DetectingVM/DetectByStrategy", this.G);
        }
        CopyOnWriteArrayList<y4m> copyOnWriteArrayList = this.A;
        Iterator<y4m> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().b.recycle();
        }
        copyOnWriteArrayList.clear();
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.Q);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.Q);
        }
    }

    public final void p(int i2) {
        AvEffect.n nVar;
        String str;
        int r = r();
        if (r == 0) {
            this.p = t();
            o();
            return;
        }
        ArrayList arrayList = this.q;
        Rect[] rectArr = null;
        if (arrayList != null) {
            nVar = (AvEffect.n) arrayList.get(r - 1);
        } else {
            nVar = null;
        }
        if (nVar != null) {
            Map<String, String> map = xy7.f12325a;
            String str2 = nVar.f14116a;
            String str3 = map.get(str2);
            if (str3 == null) {
                str = str2;
            } else {
                str = str3;
            }
            String str4 = nVar.b;
            c08 c08 = this.o;
            String str5 = c08.i;
            float f2 = c08.k;
            float f3 = ((float) i2) / 100.0f;
            int i3 = c08.n;
            hz1 q = q();
            c08 c082 = this.o;
            Float f4 = c082.q;
            Float f5 = c082.r;
            Float f6 = c082.s;
            xpa xpa = this.c;
            if (xpa != null) {
                rectArr = (Rect[]) han.b(xpa, "FilterVM/OriginImageFaceInfo");
            }
            this.p = new c08(str, str4, f3, str5, f2, i3, false, f4, f5, f6, rectArr, q, 192);
            o();
        }
    }

    public final hz1 q() {
        xpa xpa = this.c;
        if (xpa != null) {
            return (hz1) han.b(xpa, "FilterVM/BasicToneSource");
        }
        return null;
    }

    public final int r() {
        Integer num;
        xpa xpa = this.c;
        if (xpa == null || (num = (Integer) han.c(xpa, "FilterVM/CurrentMenuIndex", "FilterSection")) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final c08 t() {
        Rect[] rectArr;
        String a2 = f.a();
        String value = U.getValue();
        c08 c08 = this.o;
        String str = c08.i;
        float f2 = c08.k;
        int i2 = c08.n;
        Float f3 = c08.q;
        Float f4 = c08.r;
        Float f5 = c08.s;
        xpa xpa = this.c;
        if (xpa != null) {
            rectArr = (Rect[]) han.b(xpa, "FilterVM/OriginImageFaceInfo");
        } else {
            rectArr = null;
        }
        return new c08(a2, value, 1.0f, str, f2, i2, false, f3, f4, f5, rectArr, (hz1) null, 4288);
    }

    public final void u(b bVar, Function0<Unit> function0) {
        long currentTimeMillis = System.currentTimeMillis();
        int i2 = wp4.b.d;
        com.oplus.gallery.framework.abilities.editing.sink.e eVar = new com.oplus.gallery.framework.abilities.editing.sink.e(new wh1(i2, i2), new k(this, function0, currentTimeMillis, bVar));
        this.f9810a.b.c(IAvSink.AvSinkType.PREVIEW, eVar);
        this.F = eVar;
    }

    public final void v() {
        GalleryApplication galleryApplication;
        c9a c9a = this.t;
        if (c9a != null) {
            com.oplus.gallery.framework.abilities.editing.sink.a aVar = this.E;
            if (aVar != null) {
                c9a.X().f12982a.d(IAvSink.AvSinkType.BITMAP, aVar);
            }
            Context applicationContext = this.d.getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(z8a.class);
            }
            z8a z8a = (z8a) autoCloseable;
            if (z8a != null) {
                z8a.r2(c9a.m());
            }
        }
    }

    /* compiled from: FilterVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function2<IAvSink.b, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $block;
        final /* synthetic */ b $clearFilterType;
        final /* synthetic */ long $start;
        final /* synthetic */ g18 this$0;

        /* compiled from: FilterVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ b $clearFilterType;
            final /* synthetic */ IAvSink.b $frame;
            final /* synthetic */ int $responseCode;
            final /* synthetic */ long $start;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(IAvSink.b bVar, int i, long j, b bVar2) {
                super(0);
                this.$frame = bVar;
                this.$responseCode = i;
                this.$start = j;
                this.$clearFilterType = bVar2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[removeFilterAndLoadThumbs], frame:");
                sb.append(this.$frame);
                sb.append(", responseCode:");
                sb.append(this.$responseCode);
                sb.append(" , cost = ");
                mu7.b(System.currentTimeMillis(), this.$start, sb, " , clearFilterType = ");
                sb.append(this.$clearFilterType);
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(g18 g18, Function0<Unit> function0, long j, b bVar) {
            super(2);
            this.this$0 = g18;
            this.$block = function0;
            this.$start = j;
            this.$clearFilterType = bVar;
        }

        public final void invoke(IAvSink.b bVar, int i) {
            Intrinsics.checkNotNullParameter(bVar, TypedValues.AttributesType.S_FRAME);
            kg8.c("FilterVM", 3, new a(bVar, i, this.$start, this.$clearFilterType));
            g18 g18 = this.this$0;
            IAvSink iAvSink = g18.F;
            if (iAvSink != null) {
                g18.f9810a.b.K(iAvSink.c(), iAvSink);
                g18.F = null;
            }
            this.$block.invoke();
            yah yah = new yah(bVar.f14128a, bVar.b, bVar.c, TexConfig.ARGB_8888, bVar.d, bVar.f, bVar.h);
            g18 g182 = this.this$0;
            Job job = g182.w;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            g182.w = BuildersKt__Builders_commonKt.launch$default(g182, Dispatchers.getIO(), null, new n18(g182, yah, null), 2, null);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(IAvSink.b bVar, Integer num) {
            invoke(bVar, num.intValue());
            return Unit.INSTANCE;
        }
    }
}
