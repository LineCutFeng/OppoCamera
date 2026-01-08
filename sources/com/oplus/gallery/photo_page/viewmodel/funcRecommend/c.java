package com.oplus.gallery.photo_page.viewmodel.funcRecommend;

import android.graphics.Bitmap;
import android.os.Handler;
import androidx.annotation.MainThread;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.aqa;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.d3g;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.gtf;
import com.oplus.aiunit.vision.itf;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ktf;
import com.oplus.aiunit.vision.lsf;
import com.oplus.aiunit.vision.ltf;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.msf;
import com.oplus.aiunit.vision.nsf;
import com.oplus.aiunit.vision.osf;
import com.oplus.aiunit.vision.pl;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qpg;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.rl;
import com.oplus.aiunit.vision.rpg;
import com.oplus.aiunit.vision.s6f;
import com.oplus.aiunit.vision.spg;
import com.oplus.aiunit.vision.tpg;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.uyb;
import com.oplus.aiunit.vision.vsf;
import com.oplus.aiunit.vision.ysf;
import com.oplus.aiunit.vision.zsf;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoFuncViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoFuncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,813:1\n288#2,2:814\n1726#2,3:816\n1747#2,3:819\n1855#2,2:822\n288#2,2:826\n1855#2,2:832\n13309#3:824\n13309#3:825\n13310#3:828\n13310#3:829\n13309#3,2:830\n13309#3,2:834\n*S KotlinDebug\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel\n*L\n260#1:814,2\n370#1:816,3\n422#1:819,3\n526#1:822,2\n661#1:826,2\n739#1:832,2\n659#1:824\n660#1:825\n660#1:828\n659#1:829\n671#1:830,2\n741#1:834,2\n*E\n"})
/* loaded from: classes8.dex */
public final class c extends lyg {
    public a C;
    public List<? extends FuncItem> D;
    public final PhotoViewModel c;
    public final Function1<Integer, qlc> d;
    public Job e;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Boolean> v;
    public final MutableLiveData w;
    public final MutableLiveData<Pair<Boolean, String>> x;
    public final MutableLiveData<Boolean> y;
    public final qpg f = new qpg(this, 1);
    public final rpg g = new rpg(this, 1);
    public final spg h = new spg(this, 1);
    public final tpg i = new tpg(this, 1);
    public final lsf j = new lsf(this);
    public final msf k = new msf(this);
    public final ysf l = new ysf(this);
    public final nsf m = new nsf(this);
    public final MutableLiveData<rc8> n = new MutableLiveData<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>(Boolean.TRUE);
    public final Lazy q = LazyKt.lazy(ktf.INSTANCE);
    public final Lazy s = LazyKt.lazy(new itf(this));
    public final Lazy t = LazyKt.lazy(new ltf(this));
    public boolean u = true;
    public final Lazy z = LazyKt.lazy(zsf.INSTANCE);
    public final ArrayList A = new ArrayList();
    public final ConcurrentLinkedQueue<rl> B = new ConcurrentLinkedQueue<>();
    public final Lazy E = LazyKt.lazy(new vsf(this));
    public final b[] F = {new b(1, new KClass[]{Reflection.getOrCreateKotlinClass(FuncItem.f.class)}), new b(1, new KClass[]{Reflection.getOrCreateKotlinClass(FuncItem.j.class), Reflection.getOrCreateKotlinClass(FuncItem.b.class), Reflection.getOrCreateKotlinClass(FuncItem.g.class), Reflection.getOrCreateKotlinClass(FuncItem.h.class), Reflection.getOrCreateKotlinClass(FuncItem.d.class), Reflection.getOrCreateKotlinClass(FuncItem.c.class), Reflection.getOrCreateKotlinClass(FuncItem.a.class), Reflection.getOrCreateKotlinClass(FuncItem.k.class)}), new b(1, new KClass[]{Reflection.getOrCreateKotlinClass(FuncItem.n.class)}), new b(1, new KClass[]{Reflection.getOrCreateKotlinClass(FuncItem.l.class)}), new b(2, new KClass[]{Reflection.getOrCreateKotlinClass(FuncItem.m.class), Reflection.getOrCreateKotlinClass(FuncItem.i.class)}), new b(1, new KClass[]{Reflection.getOrCreateKotlinClass(FuncItem.e.class)})};
    public final gtf G = new gtf(this);

    /* compiled from: PhotoFuncViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoFuncViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$CachedFuncTask\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,813:1\n13309#2,2:814\n*S KotlinDebug\n*F\n+ 1 PhotoFuncViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/PhotoFuncViewModel$CachedFuncTask\n*L\n561#1:814,2\n*E\n"})
    /* loaded from: classes8.dex */
    public final class a extends s6f<List<? extends FuncItem>> {
        public final int d = 10;
        public final String e = "PhotoFuncViewModel.CachedFuncTask";

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.s6f
        public final String a() {
            return this.e;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s6f
        public final void c(List<? extends FuncItem> list) {
            List<? extends FuncItem> list2 = list;
            if (this.b || list2 == null) {
                kg8.c("PhotoFuncViewModel", 3, new a(this, list2));
                return;
            }
            c cVar = c.this;
            cVar.o().post(new osf(0, this, cVar, list2));
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.s6f
        public final List<? extends FuncItem> d() {
            c cVar = c.this;
            qlc invoke = cVar.d.invoke(Integer.valueOf(e7j.g(cVar.c.H())));
            if (invoke == null) {
                kg8.s("PhotoFuncViewModel", 3, null, b.INSTANCE, 4);
                return CollectionsKt.emptyList();
            }
            Bitmap n = cVar.n();
            if (n == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            pl[] plVarArr = (pl[]) cVar.E.getValue();
            for (pl plVar : plVarArr) {
                if (this.b) {
                    break;
                }
                plVar.getClass();
                Intrinsics.checkNotNullParameter(invoke, "mediaItem");
                Intrinsics.checkNotNullParameter(n, "bitmap");
                rl b = plVar.b(n, invoke);
                b.h(plVar.a(invoke));
                arrayList.addAll(b.e());
                cVar.o().post(new uyb(2, b, cVar));
            }
            return arrayList;
        }

        @Override // com.oplus.aiunit.vision.aja
        public final int getPriority() {
            return this.d;
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f14601a;
        public final KClass<? extends FuncItem>[] b;

        public b(int i, KClass<? extends FuncItem>[] kClassArr) {
            Intrinsics.checkNotNullParameter(kClassArr, "funcItems");
            this.f14601a = i;
            this.b = kClassArr;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f14601a == (bVar = (b) obj).f14601a && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return (Integer.hashCode(this.f14601a) * 31) + Arrays.hashCode(this.b);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RecommendGroup(count=");
            sb.append(this.f14601a);
            sb.append(", funcItems=");
            return q15.a(sb, Arrays.toString(this.b), ')');
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.funcRecommend.c$c  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0882c extends Lambda implements Function0<String> {
        public static final C0882c INSTANCE = new C0882c();

        public C0882c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkPageIdle, not ready, scrolling...";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkPageIdle, not ready, transition...";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkPageIdle, current bitmap is null";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkShowGuide] don't show guide, no recommend ai item";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.PhotoFuncViewModel$checkShowGuide$4", f = "PhotoFuncViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $callback;
        int label;
        final /* synthetic */ c this$0;

        /* compiled from: PhotoFuncViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $intelliFuncCount;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$intelliFuncCount = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkShowGuide] don't show guide, intelliFuncCount value = " + this.$intelliFuncCount;
            }
        }

        /* compiled from: PhotoFuncViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkShowGuide] don't show guide, intelliFuncSwitch has opened";
            }
        }

        /* compiled from: PhotoFuncViewModel.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.funcRecommend.c$g$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0883c extends Lambda implements Function0<String> {
            public static final C0883c INSTANCE = new C0883c();

            public C0883c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkShowGuide] don't show guide, olive guide dialog is showing";
            }
        }

        /* compiled from: PhotoFuncViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkShowGuide] don't show guide, last close time is less one day";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0, c cVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$callback = function0;
            this.this$0 = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.$callback, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = false;
                int f = bq4.f("feature_intelligent_editing_recommendation_count", 0);
                if (f >= 3) {
                    kg8.c("PhotoFuncViewModel", 3, new a(f));
                    this.$callback.invoke();
                    return Unit.INSTANCE;
                }
                this.this$0.getClass();
                if (bq4.e("intelligent_editing_recommendation", false, 4)) {
                    kg8.c("PhotoFuncViewModel", 3, b.INSTANCE);
                    this.$callback.invoke();
                    return Unit.INSTANCE;
                } else if (Intrinsics.areEqual(this.this$0.c.M().l.getValue(), Boxing.boxBoolean(true))) {
                    kg8.c("PhotoFuncViewModel", 3, C0883c.INSTANCE);
                    this.$callback.invoke();
                    return Unit.INSTANCE;
                } else {
                    long g = bq4.g("feature_close_guide_time", 0);
                    if (System.currentTimeMillis() <= uam.f(g)) {
                        z = true;
                    }
                    if (g == 0 || !z) {
                        this.this$0.v.postValue(Boxing.boxBoolean(true));
                        this.$callback.invoke();
                        return Unit.INSTANCE;
                    }
                    kg8.c("PhotoFuncViewModel", 3, d.INSTANCE);
                    this.$callback.invoke();
                    return Unit.INSTANCE;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getFocusBitmap, not current focusThumbnail";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getFocusBitmap, not is ThumbnailDrawable";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getFocusBitmap, bitmap is recycled";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getFocusBitmap, thumbnail is null";
        }
    }

    /* compiled from: PhotoFuncViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.PhotoFuncViewModel$onBind$1", f = "PhotoFuncViewModel.kt", i = {}, l = {Constant.CODE_OVERLOAD_ERROR}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(c cVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.this$0 = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<jj5> mutableStateFlow = this.this$0.c.H().f;
                ysf ysf = this.this$0.l;
                this.label = 1;
                if (u38.b(mutableStateFlow, ysf, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(PhotoViewModel photoViewModel, d3g d3g) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.c = photoViewModel;
        this.d = d3g;
        Boolean bool = Boolean.FALSE;
        this.o = new MutableLiveData<>(bool);
        this.r = new MutableLiveData<>(bool);
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(bool);
        this.v = mutableLiveData;
        this.w = mutableLiveData;
        this.x = new MutableLiveData<>(new Pair(bool, ""));
        this.y = new MutableLiveData<>(bool);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00fc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object h(com.oplus.gallery.photo_page.viewmodel.funcRecommend.c r9, com.oplus.aiunit.vision.qlc r10, kotlin.coroutines.Continuation r11) {
        /*
        // Method dump skipped, instructions count: 282
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.funcRecommend.c.h(com.oplus.gallery.photo_page.viewmodel.funcRecommend.c, com.oplus.aiunit.vision.qlc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ArrayList i(c cVar, List list) {
        Object obj;
        boolean z;
        cVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (b bVar : cVar.F) {
            KClass<? extends FuncItem>[] kClassArr = bVar.b;
            for (KClass<? extends FuncItem> kClass : kClassArr) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    FuncItem funcItem = (FuncItem) obj;
                    if (funcItem.f14600a != FuncItem.State.SUPPORTED || !Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(funcItem.getClass()), kClass)) {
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
                FuncItem funcItem2 = (FuncItem) obj;
                if (funcItem2 != null) {
                    arrayList.add(funcItem2);
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        PhotoViewModel photoViewModel = this.c;
        photoViewModel.S().v.observeForever(this.f);
        photoViewModel.S().C.observeForever(this.g);
        photoViewModel.E().o.observeForever(this.h);
        photoViewModel.P().i().c.observeForever(this.i);
        photoViewModel.M().l.observeForever(this.j);
        photoViewModel.S().T.observeForever(this.k);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new l(this, null), 2, null);
        photoViewModel.L().x.observeForever(this.m);
        bq4.j("intelligent_editing_recommendation", this.G);
    }

    public final void j() {
        long j2;
        PhotoViewModel photoViewModel = this.c;
        Integer value = photoViewModel.S().v.getValue();
        if (value == null || value.intValue() != 0) {
            kg8.c("PhotoFuncViewModel", 3, C0882c.INSTANCE);
        } else if (photoViewModel.S().C.getValue() != PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
            kg8.c("PhotoFuncViewModel", 3, d.INSTANCE);
        } else if (n() == null) {
            kg8.c("PhotoFuncViewModel", 3, e.INSTANCE);
        } else if (!this.A.isEmpty()) {
            Handler o = o();
            Lazy lazy = this.s;
            o.removeCallbacks((Runnable) lazy.getValue());
            Handler o2 = o();
            Runnable runnable = (Runnable) lazy.getValue();
            if (this.u) {
                j2 = 0;
            } else {
                j2 = 500;
            }
            o2.postDelayed(runnable, j2);
            this.u = false;
        }
    }

    public final void m(Function0<Unit> function0) {
        boolean z;
        boolean z2;
        List<? extends FuncItem> list = this.D;
        boolean z3 = false;
        if (list != null) {
            List<? extends FuncItem> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (FuncItem funcItem : list2) {
                    Intrinsics.checkNotNullParameter(funcItem, "funcItem");
                    if ((funcItem instanceof FuncItem.c) || (funcItem instanceof FuncItem.d) || (funcItem instanceof FuncItem.k) || (funcItem instanceof FuncItem.h) || (funcItem instanceof FuncItem.b) || (funcItem instanceof FuncItem.a)) {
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
            if (z) {
                z3 = true;
            }
        }
        if (!z3) {
            kg8.c("PhotoFuncViewModel", 3, f.INSTANCE);
            function0.invoke();
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new g(function0, this, null), 2, null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005b, code lost:
        if (r4.isRecycled() == true) goto L_0x005f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap n() {
        /*
            r6 = this;
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r6 = r6.c
            com.oplus.aiunit.vision.tjf r0 = r6.E()
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.tjf$c> r0 = r0.o
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.tjf$c r0 = (com.oplus.aiunit.vision.tjf.c) r0
            r1 = 0
            if (r0 == 0) goto L_0x001c
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r2 = r0.f10379a
            if (r2 == 0) goto L_0x001c
            int r2 = r2.d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x001d
        L_0x001c:
            r2 = r1
        L_0x001d:
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r6 = r6.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r6 = com.oplus.aiunit.vision.e7j.f(r6)
            if (r6 == 0) goto L_0x002e
            int r6 = r6.d
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L_0x002f
        L_0x002e:
            r6 = r1
        L_0x002f:
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            java.lang.String r2 = "PhotoFuncViewModel"
            r3 = 3
            if (r6 != 0) goto L_0x003e
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c$h r6 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.c.h.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r3, r6)
            return r1
        L_0x003e:
            r6 = 4
            if (r0 == 0) goto L_0x006a
            android.graphics.drawable.Drawable r0 = r0.b
            if (r0 != 0) goto L_0x0046
            goto L_0x006a
        L_0x0046:
            boolean r4 = r0 instanceof com.oplus.aiunit.vision.f5m
            if (r4 != 0) goto L_0x0050
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c$i r0 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.c.i.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r2, r3, r1, r0, r6)
            return r1
        L_0x0050:
            com.oplus.aiunit.vision.f5m r0 = (com.oplus.aiunit.vision.f5m) r0
            android.graphics.Bitmap r4 = r0.c
            if (r4 == 0) goto L_0x005e
            boolean r4 = r4.isRecycled()
            r5 = 1
            if (r4 != r5) goto L_0x005e
            goto L_0x005f
        L_0x005e:
            r5 = 0
        L_0x005f:
            if (r5 == 0) goto L_0x0067
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c$j r0 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.c.j.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r2, r3, r1, r0, r6)
            return r1
        L_0x0067:
            android.graphics.Bitmap r6 = r0.c
            return r6
        L_0x006a:
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c$k r0 = com.oplus.gallery.photo_page.viewmodel.funcRecommend.c.k.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r2, r3, r1, r0, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.funcRecommend.c.n():android.graphics.Bitmap");
    }

    public final Handler o() {
        return (Handler) this.z.getValue();
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        Job job = this.e;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Iterator<rl> it = this.B.iterator();
        while (it.hasNext()) {
            it.next().b = true;
        }
        o().removeCallbacksAndMessages(null);
        for (pl plVar : (pl[]) this.E.getValue()) {
            plVar.c();
        }
        PhotoViewModel photoViewModel = this.c;
        photoViewModel.S().v.removeObserver(this.f);
        photoViewModel.S().C.removeObserver(this.g);
        photoViewModel.E().o.removeObserver(this.h);
        photoViewModel.P().i().c.removeObserver(this.i);
        photoViewModel.M().l.removeObserver(this.j);
        photoViewModel.S().T.removeObserver(this.k);
        photoViewModel.L().x.removeObserver(this.m);
        bq4.k("intelligent_editing_recommendation", this.G);
        aqa aqa = (aqa) this.t.getValue();
        if (aqa != null) {
            aqa.close();
        }
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStart() {
        p();
    }

    @MainThread
    public final void p() {
        this.A.clear();
        o().removeCallbacks((Runnable) this.s.getValue());
        a aVar = this.C;
        if (aVar != null) {
            aVar.b = true;
        }
        ConcurrentLinkedQueue<rl> concurrentLinkedQueue = this.B;
        Iterator<rl> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            it.next().b = true;
        }
        concurrentLinkedQueue.clear();
        if (n() == null) {
            kg8.b("PhotoFuncViewModel", 3, "notifyFuncChanged, current bitmap is null");
            return;
        }
        PhotoViewModel photoViewModel = this.c;
        qlc invoke = this.d.invoke(Integer.valueOf(e7j.g(photoViewModel.H())));
        if (invoke == null) {
            kg8.b("PhotoFuncViewModel", 3, "notifyFuncChanged, mediaItem is null");
            return;
        }
        MutableLiveData<rc8> mutableLiveData = this.n;
        Status status = Status.START;
        String fue = invoke.b.toString();
        Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
        mutableLiveData.postValue(new rc8(status, fue, CollectionsKt.emptyList()));
        if (!invoke.S() || invoke.D() >= 4) {
            a aVar2 = new a();
            this.C = aVar2;
            photoViewModel.g.a(-1, aVar2);
            return;
        }
        kg8.b("PhotoFuncViewModel", 3, "notifyFuncChanged, is cloud small thumbnail");
        Status status2 = Status.END;
        String fue2 = invoke.b.toString();
        Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
        mutableLiveData.postValue(new rc8(status2, fue2, CollectionsKt.emptyList()));
    }

    public final void q(String str, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(str, TypedValues.TransitionType.S_FROM);
        Boolean valueOf = Boolean.valueOf(z);
        Lazy lazy = this.q;
        ((Map) lazy.getValue()).put(str, valueOf);
        Collection<Boolean> values = ((Map) lazy.getValue()).values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            for (Boolean bool : values) {
                if (!bool.booleanValue()) {
                    z2 = false;
                    break;
                }
            }
        }
        z2 = true;
        bd2.g(this.p, Boolean.valueOf(z2));
    }
}
