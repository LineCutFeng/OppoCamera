package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import com.oplus.gallery.photoeditor.editingvvm.beauty.data.InputFuncType;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.BeautyExtendDataFinder;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.FaceBeautyBean;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.FaceBeautyBeanKt;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.photoeditor.track.EditErrorCode;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import com.oplus.tbluniformeditor.plugins.beauty.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BeautyVM.kt */
@SourceDebugExtension({"SMAP\nBeautyVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautyVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/BeautyVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1007:1\n1#2:1008\n1855#3,2:1009\n1855#3,2:1011\n1855#3,2:1013\n1747#3,3:1015\n1549#3:1018\n1620#3,3:1019\n1549#3:1022\n1620#3,3:1023\n288#3,2:1026\n2624#3,3:1028\n1855#3,2:1031\n1864#3,3:1033\n766#3:1036\n857#3,2:1037\n1855#3,2:1039\n766#3:1041\n857#3,2:1042\n1855#3:1044\n766#3:1045\n857#3,2:1046\n1855#3,2:1048\n1856#3:1050\n1855#3,2:1051\n1855#3,2:1053\n1855#3,2:1055\n*S KotlinDebug\n*F\n+ 1 BeautyVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/BeautyVM\n*L\n246#1:1009,2\n251#1:1011,2\n319#1:1013,2\n351#1:1015,3\n372#1:1018\n372#1:1019,3\n406#1:1022\n406#1:1023,3\n460#1:1026,2\n639#1:1028,3\n674#1:1031,2\n687#1:1033,3\n721#1:1036\n721#1:1037,2\n721#1:1039,2\n772#1:1041\n772#1:1042,2\n772#1:1044\n773#1:1045\n773#1:1046,2\n774#1:1048,2\n772#1:1050\n807#1:1051,2\n852#1:1053,2\n924#1:1055,2\n*E\n"})
/* loaded from: classes10.dex */
public final class q02 extends s96 {
    public rz1 h;
    public k8i<Integer> k;
    public k8i<p7j> l;
    public k8i<List<sl6>> m;
    public k8i<List<Integer>> n;
    public boolean p;
    public final Lazy f = LazyKt.lazy(d.INSTANCE);
    public List<rz1> g = CollectionsKt.emptyList();
    public int i = -1;
    public final int j = this.d.getResources().getInteger(R$integer.picture3d_rule_scroller_view_default_end_value);
    public List<FaceBeautyBean> o = CollectionsKt.emptyList();
    public String q = "";
    public final Lazy r = LazyKt.lazy(new b(this));
    public final ArrayList s = new ArrayList();
    public final e t = new e(this);
    public final h u = new h(this);
    public final o02 v = new o02(this);
    public final f w = new f(this);
    public final a x = new a(this);
    public final p02 y = new p02(this);

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ q02 f8761a;

        public a(q02 q02) {
            this.f8761a = q02;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            boolean z;
            n4a n4a;
            yde yde;
            boolean z2;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            q02 q02 = this.f8761a;
            List<rz1> list = q02.g;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (rz1 rz1 : list) {
                    if (rz1.c != 0) {
                        z2 = true;
                        continue;
                    } else {
                        z2 = false;
                        continue;
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            kg8.c("BeautyVM", 3, new y02(z));
            if (!z) {
                ie72.a(false, true);
            } else if (!q02.w()) {
                b02 o = q02.o(q02, false, q02.h, true, 1);
                ArrayList arrayList = q02.s;
                arrayList.add(o);
                yde yde2 = (yde) CollectionsKt.first((List<? extends Object>) arrayList);
                if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                    n4a = new q8j();
                } else {
                    n4a = new g5j();
                }
                if (n4a.b() == BeautyFeatureType.IPU) {
                    yde yde3 = (yde) CollectionsKt.last((List<? extends Object>) arrayList);
                    Intrinsics.checkNotNullParameter(yde2, "oldRecord");
                    Intrinsics.checkNotNullParameter(yde3, "newRecord");
                    yde3.l(yde2);
                    yde = yde3;
                } else {
                    int size = arrayList.size();
                    for (int i = 1; i < size; i++) {
                        yde yde4 = (yde) arrayList.get(i);
                        Intrinsics.checkNotNullParameter(yde2, "oldRecord");
                        Intrinsics.checkNotNullParameter(yde4, "newRecord");
                        yde2.l(yde4);
                    }
                    yde = yde2;
                }
                s96.g(q02, yde, null, false, new z02(ie72), 6);
            } else {
                ie72.a(true, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<m9b> {
        final /* synthetic */ q02 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(q02 q02) {
            super(0);
            this.this$0 = q02;
        }

        @Override // kotlin.jvm.functions.Function0
        public final m9b invoke() {
            Object t = this.this$0.f9810a.b.t(MetadataType.EXTENDED, BeautyExtendDataFinder.EXTENSION_KEY_BEAUTY_INFO);
            return BeautyExtendDataFinder.INSTANCE.getBeautyExtendData(t instanceof byte[] ? (byte[]) t : null);
        }
    }

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ q02 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(q02 q02) {
            super(0);
            this.this$0 = q02;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            xpa xpa = this.this$0.c;
            if (xpa != null) {
                han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, false, 0, 0, null, null, null, false, 4079));
            }
        }
    }

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_beauty", false, 4));
        }
    }

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends n67<Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ q02 f8762a;

        public e(q02 q02) {
            this.f8762a = q02;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Unit b() {
            boolean z;
            ArrayList<AvEffect.n> arrayList;
            q02 q02 = this.f8762a;
            boolean w = q02.w();
            EditingVM editingVM = q02.f9810a;
            xpa xpa = q02.c;
            if (w) {
                if (xpa != null) {
                    com.oplus.gallery.framework.abilities.editing.effect.a o = editingVM.b.o(AvEffect.o.f14117a);
                    if (o != null) {
                        arrayList = o.d();
                    } else {
                        arrayList = null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList != null) {
                        for (AvEffect.n nVar : arrayList) {
                            FaceBeautyBean faceBeautyBean = (FaceBeautyBean) ydb.c(nVar.d, FaceBeautyBean.class);
                            arrayList2.add(new FaceBeautyBean(faceBeautyBean.getImageName(), faceBeautyBean.getTextName(), faceBeautyBean.getDefaultValueName(), faceBeautyBean.getType(), faceBeautyBean.getHintTextName(), faceBeautyBean.getDefaultValue(), faceBeautyBean.getItemValues(), faceBeautyBean.isSingleItem()));
                        }
                    }
                    q02.o = arrayList2;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        FaceBeautyBean faceBeautyBean2 = (FaceBeautyBean) it.next();
                        Application application = q02.d;
                        String c = new wx2(application).c(faceBeautyBean2.getTextName());
                        Bitmap n = w52.n(new wx2(application).b(faceBeautyBean2.getImageName()), null);
                        if (!Intrinsics.areEqual(c, "") && n != null) {
                            arrayList3.add(new sl6(faceBeautyBean2.getType().hashCode(), false, false, false, 0, c, 0, -1, n, null, 0, false, false, !faceBeautyBean2.isSingleItem(), false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16768518, null));
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        qlc qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
                        if (qlc != null) {
                            int i = R$id.strategy_beauty;
                            int ordinal = EditExceptionType.CAMERA_EXCEPTION.ordinal();
                            int ordinal2 = EditErrorCode.CAMERA_RESOURCE_EXCEPTION.ordinal();
                            Intrinsics.checkNotNull(qlc);
                            sh6.a(ordinal, ordinal2, "getCameraResourceFailed", i, qlc);
                        }
                        han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_editor_text_beauty_can_not_use_for_the_moment), null, null, 6));
                        han.e(xpa, "OperatingVM/Action", new qde(R$id.editor_id_text_action_cancel));
                    }
                    k8i<List<sl6>> k8i = q02.m;
                    if (k8i != null) {
                        k8i.a(arrayList3);
                    }
                    kg8.c("BeautyVM", 3, new a12(q02));
                    k8i<List<Integer>> k8i2 = q02.n;
                    if (k8i2 != null) {
                        k8i2.a(q02.t());
                    }
                    Iterable<IndexedValue> withIndex = CollectionsKt.withIndex(q02.o);
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(withIndex, 10));
                    for (IndexedValue indexedValue : withIndex) {
                        int component1 = indexedValue.component1();
                        FaceBeautyBean faceBeautyBean3 = (FaceBeautyBean) indexedValue.component2();
                        rz1 rz1 = new rz1(FaceBeautyBeanKt.getViewId(faceBeautyBean3), faceBeautyBean3.isSingleItem(), component1, 48);
                        if (faceBeautyBean3.isSingleItem()) {
                            IntRange intRange = new IntRange(ArraysKt.first(faceBeautyBean3.getItemValues()), ArraysKt.last(faceBeautyBean3.getItemValues()));
                            Intrinsics.checkNotNullParameter(intRange, "<set-?>");
                            rz1.e = intRange;
                        } else if (q02.h == null) {
                            q02.h = rz1;
                        }
                        String type = faceBeautyBean3.getType();
                        Intrinsics.checkNotNullParameter(type, "<set-?>");
                        rz1.f = type;
                        arrayList4.add(rz1);
                    }
                    q02.g = arrayList4;
                }
            } else if (xpa != null) {
                ArrayList<sl6> o2 = kw6.o(editingVM.getApplication(), R$array.picture3d_editor_array_beauty_state_id_array, R$array.picture3d_editor_array_beauty_state_icon_array, R$array.picture3d_editor_array_beauty_state_text_array);
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(o2, 10));
                Iterator<sl6> it2 = o2.iterator();
                while (it2.hasNext()) {
                    rz1 rz12 = new rz1(it2.next().getViewId(), true, 0, 112);
                    if (rz12.f9699a == R$id.picture3d_editor_id_beauty_one_key_beauty) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        q02.h = rz12;
                        rz12.d = false;
                    }
                    arrayList5.add(rz12);
                }
                q02.g = arrayList5;
                k8i<List<sl6>> k8i3 = q02.m;
                if (k8i3 != null) {
                    k8i3.a(o2);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends n67<List<? extends String>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ q02 f8763a;

        public f(q02 q02) {
            this.f8763a = q02;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final List<? extends String> b() {
            q02 q02 = this.f8763a;
            q02.getClass();
            ArrayList arrayList = new ArrayList();
            if (q02.w()) {
                for (FaceBeautyBean faceBeautyBean : q02.o) {
                    arrayList.add(new wx2(q02.d).d(faceBeautyBean.getHintTextName()));
                }
            } else {
                for (sl6 sl6 : q02.r()) {
                    arrayList.add("");
                }
            }
            return arrayList;
        }
    }

    /* compiled from: BeautyVM.kt */
    @SourceDebugExtension({"SMAP\nBeautyVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautyVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/BeautyVM$onCreate$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1007:1\n1855#2,2:1008\n*S KotlinDebug\n*F\n+ 1 BeautyVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/BeautyVM$onCreate$3\n*L\n307#1:1008,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ q02 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(q02 q02) {
            super(1);
            this.this$0 = q02;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            if (d4a != null) {
                String b = d4a.c().b();
                AvEffect.o.f14117a.getClass();
                if (Intrinsics.areEqual(b, AvEffect.o.b)) {
                    q02 q02 = this.this$0;
                    for (String str : CollectionsKt.listOf((Object[]) new String[]{Const.KEY_BEAUTY_SKIN_BRIGHT, Const.KEY_BEAUTY_SKIN_SOFTEN, Const.KEY_BEAUTY_DEBLEMISH, Const.KEY_BEAUTY_SLENDER_FACE, Const.KEY_BEAUTY_ENLARGEMENT_EYE, Const.KEY_BEAUTY_EYE_BRIGHT, Const.KEY_BEAUTY_DEPOUCH, Const.KEY_BEAUTY_TEETH_WHITE})) {
                        d4a.e(str, q02.y);
                    }
                    d4a.e(com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.KEY_BEAUTY_RESPONSE_RESULT, this.this$0.y);
                }
            }
        }
    }

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class h implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ q02 f8764a;

        public h(q02 q02) {
            this.f8764a = q02;
        }

        /* JADX WARNING: Removed duplicated region for block: B:119:0x0273  */
        /* JADX WARNING: Removed duplicated region for block: B:135:0x02a0  */
        /* JADX WARNING: Removed duplicated region for block: B:149:0x02c7  */
        /* JADX WARNING: Removed duplicated region for block: B:150:0x02c9  */
        /* JADX WARNING: Removed duplicated region for block: B:153:0x02de  */
        /* JADX WARNING: Removed duplicated region for block: B:154:0x02e1  */
        /* JADX WARNING: Removed duplicated region for block: B:157:0x02f9  */
        /* JADX WARNING: Removed duplicated region for block: B:184:0x0284 A[SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.kui
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(java.lang.Object[] r17) {
            /*
            // Method dump skipped, instructions count: 770
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q02.h.a(java.lang.Object[]):java.lang.Object");
        }
    }

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ Object $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, Object obj) {
            super(0);
            this.$key = str;
            this.$value = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "valueObserver  key = " + this.$key + ",value = " + this.$value;
        }
    }

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onValueChanged: effect value is not changed.";
        }
    }

    /* compiled from: BeautyVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $it;
        final /* synthetic */ String $key;
        final /* synthetic */ rz1 $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, int i, rz1 rz1) {
            super(0);
            this.$key = str;
            this.$it = i;
            this.$this_apply = rz1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "value observer key : " + this.$key + " , value = " + this.$it + " , effectValue = " + this.$this_apply.c + ", displayValue = " + this.$this_apply.b;
        }
    }

    /* compiled from: BeautyVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyVM$valueObserver$1$3$1$4$1", f = "BeautyVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $position;
        int label;
        final /* synthetic */ q02 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(q02 q02, int i, Continuation<? super l> continuation) {
            super(2, continuation);
            this.this$0 = q02;
            this.$position = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.this$0, this.$position, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k8i<Integer> k8i = this.this$0.k;
                if (k8i != null) {
                    k8i.a(Boxing.boxInt(this.$position));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q02(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    public static b02 o(q02 q02, boolean z, rz1 rz1, boolean z2, int i2) {
        boolean z3;
        boolean z4;
        Integer num;
        String str;
        Integer num2;
        String str2;
        String str3;
        boolean z5 = false;
        if ((i2 & 1) != 0) {
            z3 = false;
        } else {
            z3 = z;
        }
        if ((i2 & 2) != 0) {
            rz1 = null;
        }
        if ((i2 & 4) != 0) {
            z4 = false;
        } else {
            z4 = z2;
        }
        if (!q02.w()) {
            if (rz1 != null) {
                num2 = Integer.valueOf(rz1.f9699a);
            } else {
                num2 = null;
            }
            if (rz1 != null) {
                if (rz1.f9699a == R$id.picture3d_editor_id_beauty_one_key_beauty) {
                    z5 = true;
                }
                if (z5) {
                    str3 = "cmd_one_key_beauty";
                } else {
                    str3 = "cmd_normal_beauty";
                }
                str2 = str3;
            } else {
                str2 = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (rz1 != null) {
                linkedHashMap.put(rz1.a(), Integer.valueOf(rz1.c));
            }
            return new b02(num2, str2, z3, z4, linkedHashMap);
        }
        if (rz1 != null) {
            num = Integer.valueOf(rz1.f9699a);
        } else {
            num = null;
        }
        if (z3) {
            str = "cmd_face_detection";
        } else {
            str = com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.IPU_BEAUTY_CMD_RENDER;
        }
        return new b02(num, str, z3, true, (Map<String, Object>) t65.a((m9b) q02.r.getValue(), q02.q, q02.q(), InputFuncType.EDIT.getValue()));
    }

    public static boolean v(int i2, List list) {
        boolean z;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FaceBeautyBean faceBeautyBean = (FaceBeautyBean) it.next();
            if (FaceBeautyBeanKt.getViewId(faceBeautyBean) == i2) {
                return !faceBeautyBean.isSingleItem();
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("BeautyVM/LoadMenu", this.t);
            xpa.o("BeautyVM/SelectItem", this.u);
            xpa.o("BeautyVM/ChangeValue", this.v);
            xpa.o("BeautyVM/MultiItemHintInfo", this.w);
            this.m = han.g(xpa, "BeautyVM/Menu", "BeautySection");
            this.k = han.g(xpa, "BeautyVM/UpdateItem", "BeautySection");
            this.l = han.g(xpa, "BeautyVM/RulerViewState", "BeautySection");
            this.n = han.g(xpa, "BeautyVM/MultiItemIndexList", "BeautySection");
        }
        b02 o = o(this, true, null, false, 6);
        this.s.add(o);
        s96.g(this, o, null, false, new g(this), 6);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        p02 p02;
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            d4a d4a = (d4a) han.b(xpa, "OperatingVM/EffectUsage");
            if (d4a != null) {
                String b2 = d4a.c().b();
                AvEffect.o.f14117a.getClass();
                if (Intrinsics.areEqual(b2, AvEffect.o.b)) {
                    Iterator it = CollectionsKt.listOf((Object[]) new String[]{Const.KEY_BEAUTY_SKIN_BRIGHT, Const.KEY_BEAUTY_SKIN_SOFTEN, Const.KEY_BEAUTY_DEBLEMISH, Const.KEY_BEAUTY_SLENDER_FACE, Const.KEY_BEAUTY_ENLARGEMENT_EYE, Const.KEY_BEAUTY_EYE_BRIGHT, Const.KEY_BEAUTY_DEPOUCH, Const.KEY_BEAUTY_TEETH_WHITE}).iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        p02 = this.y;
                        if (!hasNext) {
                            break;
                        }
                        d4a.h((String) it.next(), p02);
                    }
                    d4a.h(com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.KEY_BEAUTY_RESPONSE_RESULT, p02);
                }
            }
            xpa.b("BeautyVM/LoadMenu", this.t);
            xpa.b("BeautyVM/SelectItem", this.u);
            xpa.b("BeautyVM/ChangeValue", this.v);
            xpa.b("BeautyVM/MultiItemHintInfo", this.w);
            han.o(xpa, "BeautyVM/Menu", "BeautySection", this.m);
            han.o(xpa, "BeautyVM/UpdateItem", "BeautySection", this.k);
            han.o(xpa, "BeautyVM/RulerViewState", "BeautySection", this.l);
            han.o(xpa, "BeautyVM/MultiItemIndexList", "BeautySection", this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("OperatingAction/Confirm", this.x);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("OperatingAction/Confirm", this.x);
        }
    }

    public final void p(List<? extends sl6> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.g) {
            if (true ^ ((rz1) obj).d) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            rz1 rz1 = (rz1) it.next();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (true) {
                boolean z = false;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                sl6 sl6 = (sl6) next;
                if (v(sl6.getViewId(), this.o) || sl6.getViewId() == R$id.picture3d_editor_id_beauty_one_key_beauty) {
                    z = true;
                }
                if (z) {
                    arrayList2.add(next);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                sl6 sl62 = (sl6) it3.next();
                rz1.b = 0;
                rz1.c = 0;
                sl62.setDisableStyle(true);
                k8i<Integer> k8i = this.k;
                if (k8i != null) {
                    k8i.a(Integer.valueOf(list.indexOf(sl62)));
                }
            }
        }
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (rz1 rz1 : this.g) {
            if (rz1.d) {
                arrayList.add(Integer.valueOf(rz1.c));
            }
        }
        return arrayList;
    }

    public final List<sl6> r() {
        List<sl6> list;
        xpa xpa = this.c;
        if (xpa == null || (list = (List) han.c(xpa, "BeautyVM/Menu", "BeautySection")) == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    public final ArrayList t() {
        ArrayList arrayList = new ArrayList();
        if (!w()) {
            arrayList.add(0);
            return arrayList;
        } else if (this.o.isEmpty()) {
            return arrayList;
        } else {
            int size = this.o.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!this.o.get(i2).isSingleItem()) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            return arrayList;
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    public final void u(rz1 rz1) {
        boolean z;
        int i2;
        Object obj;
        String str;
        Map map;
        boolean z2;
        Integer num;
        boolean z3;
        boolean z4 = false;
        if (!w()) {
            z = false;
            break;
        }
        List<rz1> list = this.g;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (rz1 rz12 : list) {
                if (rz12.c != 0) {
                    z3 = true;
                    continue;
                } else {
                    z3 = false;
                    continue;
                }
                if (z3) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        xpa xpa = this.c;
        if (!z) {
            if (xpa != null) {
                han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, true, 500, 0, null, null, null, false, 4047));
            }
            if (!this.p) {
                CpuFrequencyManager.a(CpuFrequencyManager.Action.STORAGE_BOOST, 2000);
                this.p = true;
            }
            ArrayList arrayList = this.s;
            Iterator it = arrayList.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                i2 = rz1.f9699a;
                if (!hasNext) {
                    obj = null;
                    break;
                }
                obj = it.next();
                b02 b02 = (b02) obj;
                if (!w() ? (num = b02.k) != null && num.intValue() == i2 : !Intrinsics.areEqual(b02.l, "cmd_face_detection")) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
            b02 b022 = (b02) obj;
            if (b022 != null) {
                if (w()) {
                    str = com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const.IPU_BEAUTY_CMD_RENDER;
                } else {
                    if (i2 == R$id.picture3d_editor_id_beauty_one_key_beauty) {
                        z4 = true;
                    }
                    if (z4) {
                        str = "cmd_one_key_beauty";
                    } else {
                        str = "cmd_normal_beauty";
                    }
                }
                if (w()) {
                    map = t65.a((m9b) this.r.getValue(), this.q, q(), InputFuncType.EDIT.getValue());
                } else {
                    map = MapsKt.mutableMapOf(TuplesKt.to(rz1.a(), Integer.valueOf(rz1.c)));
                }
                Intrinsics.checkNotNullParameter(map, "specificArguments");
                b022.d().put(Constants.GLOBAL_KEY_EXECUTE_COMMAND, str);
                for (Map.Entry entry : map.entrySet()) {
                    b022.d().put(entry.getKey(), entry.getValue());
                }
            } else {
                b022 = o(this, false, rz1, false, 5);
                arrayList.add(b022);
            }
            d(b022, OperatingType.RECORD_AND_EFFECT, null, new c(this));
        } else if (xpa != null) {
            yde yde = (yde) han.d(xpa, "OperatingVM/UndoStackAndEffect", j12.INSTANCE, Boolean.TRUE);
        }
    }

    public final boolean w() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final void x(String str, boolean z, rz1 rz1) {
        Object obj;
        boolean z2;
        Object obj2;
        boolean z3;
        kg8.c("BeautyVM", 3, new d12(str, z, rz1));
        if (str != null && Intrinsics.areEqual(str, rz1.f)) {
            List<sl6> r = r();
            boolean z4 = rz1.d;
            int i2 = this.j;
            if (z4) {
                Iterator<T> it = r.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (rz1.f9699a == ((sl6) obj2).getViewId()) {
                        z3 = true;
                        continue;
                    } else {
                        z3 = false;
                        continue;
                    }
                    if (z3) {
                        break;
                    }
                }
                sl6 sl6 = (sl6) obj2;
                if (!(sl6 == null || Intrinsics.areEqual(str, rz1.f))) {
                    sl6.setDisableStyle(false);
                    sl6.setLoadProgress(((float) rz1.c) / ((float) i2));
                    Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new e12(this, r.indexOf(sl6), null), 2, null);
                }
            } else if (z) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : this.g) {
                    if (((rz1) obj3).d) {
                        arrayList.add(obj3);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    rz1 rz12 = (rz1) it2.next();
                    Iterator<T> it3 = r.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it3.next();
                        if (rz12.f9699a == ((sl6) obj).getViewId()) {
                            z2 = true;
                            continue;
                        } else {
                            z2 = false;
                            continue;
                        }
                        if (z2) {
                            break;
                        }
                    }
                    sl6 sl62 = (sl6) obj;
                    if (sl62 != null) {
                        sl62.setDisableStyle(false);
                        float f2 = (float) i2;
                        sl62.setLoadProgress(((float) rz12.c) / f2);
                        sl62.setOldLoadProgress(((float) rz12.b) / f2);
                        rz12.b = rz12.c;
                        Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new f12(this, r.indexOf(sl62), null), 2, null);
                    }
                }
            }
        }
    }

    public final void y(List<? extends sl6> list) {
        Object obj;
        boolean z;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            sl6 sl6 = (sl6) obj;
            rz1 rz1 = this.h;
            if (rz1 == null || sl6.getViewId() != rz1.f9699a) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                break;
            }
        }
        sl6 sl62 = (sl6) obj;
        if (sl62 != null) {
            sl62.setCenterText("");
            k8i<Integer> k8i = this.k;
            if (k8i != null) {
                k8i.a(Integer.valueOf(list.indexOf(sl62)));
            }
        }
    }
}
