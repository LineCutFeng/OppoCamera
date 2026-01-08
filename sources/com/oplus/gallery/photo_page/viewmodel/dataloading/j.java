package com.oplus.gallery.photo_page.viewmodel.dataloading;

import android.content.Context;
import android.os.Process;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import com.oplus.aiunit.vision.a8a;
import com.oplus.aiunit.vision.asf;
import com.oplus.aiunit.vision.bbe;
import com.oplus.aiunit.vision.bmf;
import com.oplus.aiunit.vision.cmf;
import com.oplus.aiunit.vision.dmf;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.emf;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.fmf;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.glf;
import com.oplus.aiunit.vision.gmf;
import com.oplus.aiunit.vision.hlf;
import com.oplus.aiunit.vision.hmf;
import com.oplus.aiunit.vision.hqe;
import com.oplus.aiunit.vision.ij5;
import com.oplus.aiunit.vision.ilf;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.j8a;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.jlf;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.klf;
import com.oplus.aiunit.vision.l1l;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ld7;
import com.oplus.aiunit.vision.lj5;
import com.oplus.aiunit.vision.llf;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.m55;
import com.oplus.aiunit.vision.mlf;
import com.oplus.aiunit.vision.n55;
import com.oplus.aiunit.vision.nlf;
import com.oplus.aiunit.vision.nmf;
import com.oplus.aiunit.vision.o8k;
import com.oplus.aiunit.vision.olf;
import com.oplus.aiunit.vision.pga;
import com.oplus.aiunit.vision.pl8;
import com.oplus.aiunit.vision.plf;
import com.oplus.aiunit.vision.psb;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.ql8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rl8;
import com.oplus.aiunit.vision.roe;
import com.oplus.aiunit.vision.tlf;
import com.oplus.aiunit.vision.ulf;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.vlf;
import com.oplus.aiunit.vision.vsb;
import com.oplus.aiunit.vision.wha;
import com.oplus.aiunit.vision.wlf;
import com.oplus.aiunit.vision.xha;
import com.oplus.aiunit.vision.xlf;
import com.oplus.aiunit.vision.xrd;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.yha;
import com.oplus.aiunit.vision.ylf;
import com.oplus.aiunit.vision.z55;
import com.oplus.gallery.foundation.util.lifecycle.SingleLiveEvent;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.FutureTask;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PhotoDataLoadingViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoDataLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDataLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModel\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1958:1\n29#2:1959\n29#2:1961\n81#3:1960\n81#3:1962\n*S KotlinDebug\n*F\n+ 1 PhotoDataLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModel\n*L\n1088#1:1959\n1099#1:1961\n1088#1:1960\n1099#1:1962\n*E\n"})
/* loaded from: classes7.dex */
public final class j extends lyg {
    public static final hqe z = new hqe(32, 256, 512, 128);
    public final PhotoViewModel c;
    public final CoroutineScope d;
    public eoa j;
    public a8a k;
    public n55<qlc> l;
    public o8k m;
    public vsb o;
    public final ql8<c, PhotoItemViewData> q;
    public final a r;
    public boolean u;
    public String v;
    public Long x;
    public final MutableLiveData<ij5> e = new MutableLiveData<>();
    public final MutableStateFlow<jj5> f = StateFlowKt.MutableStateFlow(null);
    public final MutableLiveData<lj5> g = new MutableLiveData<>();
    public final SingleLiveEvent<Integer> h = new SingleLiveEvent<>();
    public final Lazy i = LazyKt.lazy(new i(this));
    public final glf n = new glf(this);
    public final Lazy p = LazyKt.lazy(new q(this));
    public final hlf s = new hlf(this);
    public final ilf t = new ilf(this);
    public boolean w = true;
    public Lifecycle.Event y = Lifecycle.Event.ON_ANY;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public final class a implements yca {

        /* renamed from: a  reason: collision with root package name */
        public final Lazy f14589a = LazyKt.lazy(C0876a.INSTANCE);
        public final Lazy b;

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.j$a$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0876a extends Lambda implements Function0<Set<? extends String>> {
            public static final C0876a INSTANCE = new C0876a();

            public C0876a() {
                super(0);
            }

            /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final Set<? extends String> invoke() {
                return SetsKt.setOf((Object[]) new String[]{"AlbumDetail", "TimelineTab", "SelectionAlbumSet", "PhotoEdit", "VideoEdit"});
            }
        }

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class b extends Lambda implements Function0<C0877a> {
            final /* synthetic */ j this$0;

            /* compiled from: PhotoDataLoadingViewModel.kt */
            /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.j$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes7.dex */
            public static final class C0877a extends xsl {

                /* renamed from: a  reason: collision with root package name */
                public final String f14590a = "PhotoLoad";
                public final boolean b = true;
                public final /* synthetic */ j c;

                public C0877a(j jVar) {
                    this.c = jVar;
                }

                @Override // com.oplus.aiunit.vision.xsl
                public final ld7 a() {
                    return new ld7(true, String.valueOf(this.c.hashCode()), 2);
                }

                @Override // com.oplus.aiunit.vision.xsl
                public final <T> int c(T t) {
                    return 0;
                }

                @Override // com.oplus.aiunit.vision.xsl
                public final <T> String e(T t) {
                    return this.f14590a;
                }

                @Override // com.oplus.aiunit.vision.xsl
                public final boolean f() {
                    return this.b;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(j jVar) {
                super(0);
                this.this$0 = jVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final C0877a invoke() {
                return new C0877a(this.this$0);
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
            this.b = LazyKt.lazy(new b(j.this));
        }

        @Override // com.oplus.aiunit.vision.yca
        public final Set<String> getAffinities() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.yca
        public final String getContainer() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.yca
        public final String getId() {
            return "Photo";
        }

        @Override // com.oplus.aiunit.vision.yca
        public final Lifecycle.Event getLifeCycleEvent() {
            return j.this.y;
        }

        @Override // com.oplus.aiunit.vision.yca
        public final Set<String> getLinkages() {
            return (Set) this.f14589a.getValue();
        }

        @Override // com.oplus.aiunit.vision.yca
        public final xsl getTaskConfigStrategy() {
            return (xsl) this.b.getValue();
        }

        @Override // com.oplus.aiunit.vision.yca
        public final boolean isChild() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.yca
        public final boolean isInBackground() {
            return yca.a.c(this);
        }

        @Override // com.oplus.aiunit.vision.yca
        public final boolean isInForeground() {
            return yca.a.d(this);
        }

        @Override // com.oplus.aiunit.vision.yca
        public final boolean isOnDestroy() {
            return yca.a.e(this);
        }

        @Override // com.oplus.aiunit.vision.yca
        public final boolean isOnPause() {
            return yca.a.f(this);
        }

        @Override // com.oplus.aiunit.vision.yca
        public final boolean isOnPreload() {
            return yca.a.g(this);
        }

        @Override // com.oplus.aiunit.vision.yca
        public final boolean isOnStart() {
            return yca.a.h(this);
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b implements wha<PhotoItemViewData> {
        @Override // com.oplus.aiunit.vision.wha
        public final ArrayList a(List list, List list2) {
            Intrinsics.checkNotNullParameter(list, "oldData");
            Intrinsics.checkNotNullParameter(list2, "newData");
            DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff(new PhotoDataLoadingViewModel$PhotoPagingDiffer$calculateDiff$diffResult$1(list, list2));
            Intrinsics.checkNotNullExpressionValue(calculateDiff, "calculateDiff(...)");
            ArrayList arrayList = new ArrayList();
            calculateDiff.dispatchUpdatesTo(new PhotoDataLoadingViewModel$PhotoPagingDiffer$calculateDiff$1(arrayList));
            return arrayList;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f14591a;
        public final int b;
        public final a.d c;

        public c(String str, int i, a.d dVar) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(dVar, "reloadType");
            this.f14591a = str;
            this.b = i;
            this.c = dVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f14591a, cVar.f14591a) && this.b == cVar.b && Intrinsics.areEqual(this.c, cVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + l65.a(this.b, this.f14591a.hashCode() * 31, 31);
        }

        public final String toString() {
            return "PhotoPagingLoadKey(id=" + this.f14591a + ", index=" + this.b + ", reloadType=" + this.c + ')';
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public final class d implements xha<Unit> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        @Override // com.oplus.aiunit.vision.xha
        public final FutureTask execute(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "command");
            FutureTask futureTask = new FutureTask(runnable, Unit.INSTANCE);
            Job unused = BuildersKt__Builders_commonKt.launch$default(j.this.d, Dispatchers.getMain(), null, new k(futureTask, null), 2, null);
            return futureTask;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoDataLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDataLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModel$PhotoPagingSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1958:1\n1855#2,2:1959\n*S KotlinDebug\n*F\n+ 1 PhotoDataLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModel$PhotoPagingSource\n*L\n1455#1:1959,2\n*E\n"})
    /* loaded from: classes7.dex */
    public final class e implements yha<c, PhotoItemViewData> {

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $focusHintItemPath;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$focusHintItemPath = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkFocusHintAndSnapshotValid] check failed cause focusHintItemPath : " + this.$focusHintItemPath;
            }
        }

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ String $focusHintItemPath;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(0);
                this.$focusHintItemPath = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkFocusHintAndSnapshotValid] check failed cause focusHint not in set , path : " + this.$focusHintItemPath;
            }
        }

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkFocusHintAndSnapshotValid] check failed cause dataSession is null";
            }
        }

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ n55<qlc> $session;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(n55<qlc> n55) {
                super(0);
                this.$session = n55;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkFocusHintAndSnapshotValid] check failed cause dataSession is closed , session : " + this.$session;
            }
        }

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.j$e$e  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0878e extends Lambda implements Function0<String> {
            final /* synthetic */ String $focusHintItemPath;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0878e(String str) {
                super(0);
                this.$focusHintItemPath = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkFocusHintAndSnapshotValid] check failed cause focusHint not in model , path : " + this.$focusHintItemPath;
            }
        }

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[totalCount] cannot get total count , cause session is closed , use 0 instead";
            }
        }

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class g extends Lambda implements Function0<String> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[totalCount] cannot get total count , cause session is null , use 0 instead";
            }
        }

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class h extends Lambda implements Function0<String> {
            public static final h INSTANCE = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[version] cannot find version , cause session is closed , use -1 instead";
            }
        }

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class i extends Lambda implements Function0<String> {
            public static final i INSTANCE = new i();

            public i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[version] cannot find version , cause session is null , use -1 instead";
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public e() {
        }

        @Override // com.oplus.aiunit.vision.yha
        public final int a() {
            n55<qlc> n55 = j.this.l;
            if (n55 == null) {
                kg8.x("PhotoDataLoadingViewModel", 7, g.INSTANCE);
                return 0;
            } else if (!n55.isClosed()) {
                return n55.c().b;
            } else {
                kg8.x("PhotoDataLoadingViewModel", 7, f.INSTANCE);
                return 0;
            }
        }

        @Override // com.oplus.aiunit.vision.yha
        public final z55 b(Object obj, psb.a aVar) {
            Object obj2;
            Object obj3;
            Object obj4;
            Object obj5;
            Object obj6;
            z55<Object> z55;
            c cVar = (c) obj;
            j jVar = j.this;
            Intrinsics.checkNotNullParameter(cVar, "key");
            Intrinsics.checkNotNullParameter(aVar, "loadConfig");
            try {
                Result.Companion companion = Result.Companion;
                a0 a0Var = new a0(this, cVar);
                jVar.getClass();
                obj2 = Result.m99constructorimpl((z55) j.y("loadDataFromShare", a0Var));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj2);
            if (r2 != null) {
                kg8.l("PhotoDataLoadingViewModel", 7, "[loadData] load from shared failed, error:", r2);
            }
            z55 z552 = null;
            if (Result.m105isFailureimpl(obj2)) {
                obj2 = null;
            }
            z55 z553 = (z55) obj2;
            if (z553 != null) {
                kg8.x("PhotoDataLoadingViewModel", 7, new p(cVar, aVar, z553));
                return z553;
            }
            try {
                w wVar = new w(this, cVar);
                jVar.getClass();
                obj3 = Result.m99constructorimpl((z55) j.y("loadDataFromFocusHint", wVar));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj3 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r22 = Result.m102exceptionOrNullimpl(obj3);
            if (r22 != null) {
                kg8.l("PhotoDataLoadingViewModel", 7, "[loadData] load from focusHint failed, error:", r22);
            }
            if (Result.m105isFailureimpl(obj3)) {
                obj3 = null;
            }
            z55 z554 = (z55) obj3;
            if (z554 != null) {
                kg8.x("PhotoDataLoadingViewModel", 7, new q(cVar, aVar, z554));
                return z554;
            }
            try {
                y yVar = new y(this, cVar);
                jVar.getClass();
                obj4 = Result.m99constructorimpl((z55) j.y("loadDataFromFocusHintOrigin", yVar));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj4 = Result.m99constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable r23 = Result.m102exceptionOrNullimpl(obj4);
            if (r23 != null) {
                kg8.l("PhotoDataLoadingViewModel", 7, "[loadData] load from focusHintOrigin failed, error:", r23);
            }
            if (Result.m105isFailureimpl(obj4)) {
                obj4 = null;
            }
            z55 z555 = (z55) obj4;
            if (z555 != null) {
                kg8.x("PhotoDataLoadingViewModel", 7, new r(cVar, aVar, z555));
                return z555;
            }
            try {
                z zVar = new z(this, cVar, aVar);
                jVar.getClass();
                obj5 = Result.m99constructorimpl((z55) j.y("loadDataFromFocusHintRange", zVar));
            } catch (Throwable th4) {
                Result.Companion companion5 = Result.Companion;
                obj5 = Result.m99constructorimpl(ResultKt.createFailure(th4));
            }
            Throwable r24 = Result.m102exceptionOrNullimpl(obj5);
            if (r24 != null) {
                kg8.l("PhotoDataLoadingViewModel", 7, "[loadData] load from focusHintRange failed, error:", r24);
            }
            if (Result.m105isFailureimpl(obj5)) {
                obj5 = null;
            }
            z55 z556 = (z55) obj5;
            if (z556 != null) {
                kg8.x("PhotoDataLoadingViewModel", 7, new s(cVar, aVar, z556));
                return z556;
            }
            try {
                x xVar = new x(this, cVar);
                jVar.getClass();
                obj6 = Result.m99constructorimpl((z55) j.y("loadDataFromFocusHintElect", xVar));
            } catch (Throwable th5) {
                Result.Companion companion6 = Result.Companion;
                obj6 = Result.m99constructorimpl(ResultKt.createFailure(th5));
            }
            Throwable r25 = Result.m102exceptionOrNullimpl(obj6);
            if (r25 != null) {
                kg8.l("PhotoDataLoadingViewModel", 7, "[loadData] load from focusHintElect failed, error:", r25);
            }
            if (!Result.m105isFailureimpl(obj6)) {
                z552 = obj6;
            }
            z55 z557 = z552;
            if (z557 != null) {
                kg8.x("PhotoDataLoadingViewModel", 7, new t(cVar, aVar, z557));
                return z557;
            }
            try {
                v vVar = new v(this, cVar, aVar);
                jVar.getClass();
                z55 = Result.m99constructorimpl((z55) j.y("loadDataFromDataAbility", vVar));
            } catch (Throwable th6) {
                Result.Companion companion7 = Result.Companion;
                z55 = Result.m99constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(z55);
            if (r0 != null) {
                kg8.l("PhotoDataLoadingViewModel", 7, "[loadData] load from data ability failed, error:", r0);
            }
            z55<Object> z558 = z55.e;
            Intrinsics.checkNotNull(z558, "null cannot be cast to non-null type com.oplus.gallery.foundation.gallerypaging.bean.DataSnapshot<com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData>");
            if (Result.m105isFailureimpl(z55)) {
                z55 = z558;
            }
            z55 z559 = (z55) z55;
            kg8.x("PhotoDataLoadingViewModel", 7, new u(cVar, aVar, z559));
            return z559;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.yha
        public final int c(c cVar) {
            Integer num;
            int i2;
            c cVar2 = cVar;
            Intrinsics.checkNotNullParameter(cVar2, "key");
            fue b2 = fue.b(cVar2.f14591a);
            j jVar = j.this;
            n55<qlc> n55 = jVar.l;
            int i3 = cVar2.b;
            if (n55 != null) {
                Intrinsics.checkNotNull(b2);
                num = Integer.valueOf(n55.a(b2, i3, jVar.o));
            } else {
                num = null;
            }
            if (num != null && num.intValue() >= 0 && num.intValue() < a()) {
                return num.intValue();
            }
            kg8.x("PhotoDataLoadingViewModel", 7, new l(jVar, cVar2, this, num));
            if (i3 < 0 || i3 >= a()) {
                if (i3 < Math.abs(i3 - a())) {
                    kg8.x("PhotoDataLoadingViewModel", 7, new n(i3, this, cVar2));
                    i2 = 0;
                } else {
                    kg8.x("PhotoDataLoadingViewModel", 7, new o(i3, this, cVar2));
                    i2 = a() - 1;
                }
                return i2;
            }
            kg8.x("PhotoDataLoadingViewModel", 7, new m(i3, cVar2));
            return i3;
        }

        public final <T> boolean d(String str, int i2, Iterable<? extends T> iterable, Function1<? super T, Boolean> function1) {
            boolean z;
            Object obj;
            boolean z2 = true;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.H("PhotoDataLoadingViewModel", 3, new a(str));
                return false;
            }
            Iterator<? extends T> it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = (Object) null;
                    break;
                }
                obj = (Object) it.next();
                if (function1.invoke(obj).booleanValue()) {
                    break;
                }
            }
            if (obj == null) {
                kg8.H("PhotoDataLoadingViewModel", 3, new b(str));
                return false;
            }
            j jVar = j.this;
            n55<qlc> n55 = jVar.l;
            if (n55 == null) {
                kg8.H("PhotoDataLoadingViewModel", 3, c.INSTANCE);
                return false;
            } else if (n55.isClosed()) {
                kg8.H("PhotoDataLoadingViewModel", 3, new d(n55));
                return false;
            } else {
                fue b2 = fue.b(str);
                Intrinsics.checkNotNull(b2);
                if (n55.a(b2, i2, jVar.o) == -1) {
                    z2 = false;
                }
                if (z2) {
                    return z2;
                }
                kg8.H("PhotoDataLoadingViewModel", 3, new C0878e(str));
                return false;
            }
        }

        @Override // com.oplus.aiunit.vision.yha
        public final long getVersion() {
            n55<qlc> n55 = j.this.l;
            if (n55 == null) {
                kg8.x("PhotoDataLoadingViewModel", 7, i.INSTANCE);
                return -1;
            } else if (!n55.isClosed()) {
                return n55.c().f10294a;
            } else {
                kg8.x("PhotoDataLoadingViewModel", 7, h.INSTANCE);
                return -1;
            }
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public final class f implements xha<Unit> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public f() {
        }

        @Override // com.oplus.aiunit.vision.xha
        public final FutureTask execute(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "command");
            FutureTask futureTask = new FutureTask(runnable, Unit.INSTANCE);
            j jVar = j.this;
            eoa m = j.m(jVar);
            if (m == null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(jVar.d, Dispatchers.getIO(), null, new s1(futureTask, null), 2, null);
                return futureTask;
            } else if (Intrinsics.areEqual(m.D2(new h(jVar, futureTask)), Boolean.TRUE)) {
                return futureTask;
            } else {
                return null;
            }
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public final class g implements bbe<c, PhotoItemViewData> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public g() {
        }

        @Override // com.oplus.aiunit.vision.bbe
        public final void a(m55<c, PhotoItemViewData> m55) {
            Intrinsics.checkNotNullParameter(m55, "result");
            j jVar = j.this;
            jVar.getClass();
            j.y("onDataLoaded." + m55.a(), new x1(m55, jVar));
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public final class h extends AbsLoadTask<Unit> {
        public final Runnable j;
        public final String k;
        public final a l;
        public int m;
        public final String n = "PhotoDataLoadingViewModel";

        public h(j jVar, FutureTask futureTask) {
            Intrinsics.checkNotNullParameter(futureTask, "runnable");
            this.j = futureTask;
            this.k = ((a) jVar.p.getValue()).getTaskConfigStrategy().e(null);
            Lazy lazy = jVar.p;
            this.l = (a) lazy.getValue();
            this.m = ((a) lazy.getValue()).getTaskConfigStrategy().d((a) lazy.getValue(), null);
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.n;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String b() {
            return "PhotoDataLoadingViewModel";
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final int d() {
            return this.m;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.l;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.k;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final Unit h() {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            Process.setThreadPriority(-2);
            this.j.run();
            Process.setThreadPriority(threadPriority);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final void j(int i) {
            this.m = i;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class i extends Lambda implements Function0<PhotoDerivativeData> {
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PhotoDerivativeData invoke() {
            return new PhotoDerivativeData(this.this$0.c);
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.j$j  reason: collision with other inner class name */
    /* loaded from: classes7.dex */
    public static final class C0879j extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoItemViewData $newViewData;
        final /* synthetic */ j this$0;

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.j$j$a */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ jj5 $diffedPhotoItemViewData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(jj5 jj5) {
                super(0);
                this.$diffedPhotoItemViewData = jj5;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[dispatchFocusViewData] dispatch diffedFocusViewData : " + this.$diffedPhotoItemViewData;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0879j(j jVar, PhotoItemViewData photoItemViewData) {
            super(0);
            this.this$0 = jVar;
            this.$newViewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (!Intrinsics.areEqual(e7j.f(this.this$0), this.$newViewData)) {
                jj5 jj5 = new jj5(e7j.f(this.this$0), this.$newViewData);
                kg8.x("PhotoDataLoadingViewModel", 7, new a(jj5));
                this.this$0.f.setValue(jj5);
                this.this$0.r.a(new a.e.f(this.$newViewData.b));
            }
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isPositiveOrder;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z) {
            super(0);
            this.$isPositiveOrder = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getLoadOptions] isPositiveOrder:" + this.$isPositiveOrder;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class l extends Lambda implements Function0<vsb> {
        final /* synthetic */ l1l $sortRule;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(l1l l1l) {
            super(0);
            this.$sortRule = l1l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final vsb invoke() {
            return new vsb(CollectionsKt.listOf(this.$sortRule));
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ pga $operator;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(pga pga) {
            super(0);
            this.$operator = pga;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isCoverSupported] can not know is cover supported , cause operator is not default operator , use default value false , operator : " + this.$operator;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isCoverSupported] can not know is cover supported , cause operator is null , use default value false";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isCoverSupported] can not know is cover supported , cause data session is null , use default value false";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ vsb $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(vsb vsb) {
            super(0);
            this.$this_apply = vsb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadOptions] init load options : " + this.$this_apply;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    @SourceDebugExtension({"SMAP\nPhotoDataLoadingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDataLoadingViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModel$loadTaskOwner$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1958:1\n1#2:1959\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class q extends Lambda implements Function0<a> {
        final /* synthetic */ j this$0;

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ a $it;
            final /* synthetic */ j this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(j jVar, a aVar) {
                super(0);
                this.this$0 = jVar;
                this.$it = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[loadTaskOwner] vm=" + this.this$0.hashCode() + ", loadTaskOwner=" + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            a aVar = new a();
            kg8.c("PhotoDataLoadingViewModel", 3, new a(this.this$0, aVar));
            return aVar;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            j.super.d();
            ql8<c, PhotoItemViewData> ql8 = this.this$0.q;
            ql8.getClass();
            qi8.b("Paging.GalleryPaging.close", new rl8(ql8));
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class s extends Lambda implements Function0<Unit> {
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getClass();
            j jVar = this.this$0;
            Lifecycle.Event event = Lifecycle.Event.ON_CREATE;
            jVar.y = event;
            Job job = (Job) j.y("registerObservers", new z1(jVar));
            j.n(this.this$0, event);
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class t extends Lambda implements Function0<Unit> {
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getClass();
            j jVar = this.this$0;
            Lifecycle.Event event = Lifecycle.Event.ON_DESTROY;
            jVar.y = event;
            j.y("unregisterObservers", new a2(jVar));
            j jVar2 = this.this$0;
            jVar2.getClass();
            j.y("closeSession", new klf(jVar2));
            j jVar3 = this.this$0;
            jVar3.getClass();
            j.y("closeAbilities", new jlf(jVar3));
            j.n(this.this$0, event);
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class u extends Lambda implements Function0<Unit> {
        final /* synthetic */ j this$0;

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPause] failed to switch taskManagerAbility to background , cause taskManagerAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Unit unit;
            this.this$0.getClass();
            j jVar = this.this$0;
            Lifecycle.Event event = Lifecycle.Event.ON_PAUSE;
            jVar.y = event;
            eoa m = j.m(jVar);
            if (m != null) {
                m.O6(j.j(this.this$0));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.x("PhotoDataLoadingViewModel", 3, a.INSTANCE);
            }
            j.n(this.this$0, event);
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class v extends Lambda implements Function0<Unit> {
        final /* synthetic */ j this$0;

        /* compiled from: PhotoDataLoadingViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onResume] failed to switch taskManagerAbility to foreground , cause taskManagerAbility is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Unit unit;
            this.this$0.getClass();
            j jVar = this.this$0;
            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
            jVar.y = event;
            eoa m = j.m(jVar);
            if (m != null) {
                m.L6(j.j(this.this$0));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.x("PhotoDataLoadingViewModel", 3, a.INSTANCE);
            }
            j.n(this.this$0, event);
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class w extends Lambda implements Function0<Unit> {
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getClass();
            j jVar = this.this$0;
            Lifecycle.Event event = Lifecycle.Event.ON_START;
            jVar.y = event;
            y45.f12397a.getClass();
            if (!y45.c) {
                j45.n();
                y45.c = true;
            }
            j.n(this.this$0, event);
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class x extends Lambda implements Function0<Unit> {
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(j jVar) {
            super(0);
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getClass();
            j jVar = this.this$0;
            Lifecycle.Event event = Lifecycle.Event.ON_STOP;
            jVar.y = event;
            y45.f12397a.getClass();
            if (y45.c) {
                j45.k();
                y45.c = false;
            }
            j.n(this.this$0, event);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(PhotoViewModel photoViewModel, CoroutineScope coroutineScope) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        this.c = photoViewModel;
        this.d = coroutineScope;
        vsb t2 = t(null);
        kg8.x("PhotoDataLoadingViewModel", 3, new p(t2));
        this.o = t2;
        ql8.a aVar = new ql8.a();
        hqe hqe = z;
        Intrinsics.checkNotNullParameter(hqe, "pagingConfig");
        aVar.f9046a = hqe;
        e eVar = new e();
        Intrinsics.checkNotNullParameter(eVar, "pagingSource");
        aVar.b = eVar;
        b bVar = new b();
        Intrinsics.checkNotNullParameter(bVar, "pagingDiffer");
        aVar.e = bVar;
        f fVar = new f();
        Intrinsics.checkNotNullParameter(fVar, "workExecutor");
        aVar.c = fVar;
        d dVar = new d();
        Intrinsics.checkNotNullParameter(dVar, "notificationExecutor");
        aVar.d = dVar;
        g gVar = new g();
        Intrinsics.checkNotNullParameter(gVar, "listener");
        ArrayList arrayList = aVar.f;
        arrayList.add(gVar);
        ql8<c, PhotoItemViewData> ql8 = new ql8<>();
        ql8.c = aVar.f9046a;
        ql8.d = aVar.b;
        ql8.e = aVar.c;
        ql8.f = aVar.d;
        ql8.g = aVar.e;
        ql8.h.addAll(arrayList);
        roe.b.b("Paging.GalleryPaging", null, new pl8(ql8, aVar));
        this.q = ql8;
        this.r = new a(coroutineScope, new xrd(this));
    }

    public static final void h(j jVar) {
        boolean z2;
        Object obj;
        int i2;
        if (jVar.w) {
            v2h i3 = e7j.i(jVar);
            if (i3 == null) {
                kg8.x("PhotoDataLoadingViewModel", 3, plf.INSTANCE);
                return;
            }
            String str = jVar.v;
            if (str != null) {
                if (str.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    fue b2 = fue.b(str);
                    Intrinsics.checkNotNull(b2);
                    Intrinsics.checkNotNullParameter(b2, "path");
                    z55<PhotoItemViewData> z55 = i3.f11076a;
                    Iterator<Integer> it = z55.c.iterator();
                    while (true) {
                        obj = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Integer next = it.next();
                        int intValue = next.intValue();
                        String fue = b2.toString();
                        PhotoItemViewData a2 = z55.a(intValue);
                        if (a2 != null) {
                            obj = a2.c;
                        }
                        if (Intrinsics.areEqual(fue, obj)) {
                            obj = next;
                            break;
                        }
                    }
                    Integer num = (Integer) obj;
                    if (num != null) {
                        i2 = num.intValue();
                    } else {
                        i2 = -1;
                    }
                    if (i2 == -1) {
                        kg8.x("PhotoDataLoadingViewModel", 3, new mlf(i2, str, b2));
                        return;
                    }
                    ij5 ij5 = new ij5(e7j.d(jVar), new asf(str, i2));
                    kg8.x("PhotoDataLoadingViewModel", 7, new nlf(ij5));
                    jVar.w = false;
                    jVar.x = Long.valueOf(System.currentTimeMillis());
                    y("dispatchFocusHintIfNeed." + ij5, new olf(jVar, ij5));
                    return;
                }
            }
            kg8.x("PhotoDataLoadingViewModel", 3, llf.INSTANCE);
        }
    }

    public static final a8a i(j jVar) {
        GalleryApplication galleryApplication;
        if (jVar.k == null) {
            Context applicationContext = jVar.c.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(a8a.class);
            }
            a8a a8a = (a8a) autoCloseable;
            if (a8a == null) {
                kg8.x("PhotoDataLoadingViewModel", 3, xlf.INSTANCE);
            }
            jVar.k = a8a;
        }
        return jVar.k;
    }

    public static final a j(j jVar) {
        return (a) jVar.p.getValue();
    }

    public static final eoa m(j jVar) {
        GalleryApplication galleryApplication;
        if (jVar.j == null) {
            Context applicationContext = jVar.c.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(eoa.class);
            }
            eoa eoa = (eoa) autoCloseable;
            if (eoa == null) {
                kg8.x("PhotoDataLoadingViewModel", 3, ylf.INSTANCE);
            }
            jVar.j = eoa;
        }
        return jVar.j;
    }

    public static final void n(j jVar, Lifecycle.Event event) {
        jVar.getClass();
        kg8.x("PhotoDataLoadingViewModel", 7, new bmf(event));
        jVar.r.a(new a.e.g(event));
    }

    public static final void p(j jVar) {
        jVar.getClass();
        y("tryOutputFocusChanged." + e7j.g(jVar), new nmf(jVar));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        if (r3.containsKey("is_positive_order") == true) goto L_0x000d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.vsb t(android.os.Bundle r3) {
        /*
            java.lang.String r0 = "is_positive_order"
            if (r3 == 0) goto L_0x000c
            boolean r1 = r3.containsKey(r0)
            r2 = 1
            if (r1 != r2) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r2 = 0
        L_0x000d:
            if (r2 == 0) goto L_0x001c
            com.oplus.gallery.business_lib.api.ISettingDM r1 = com.oplus.aiunit.vision.e01.j()
            boolean r1 = r1.e()
            boolean r3 = r3.getBoolean(r0, r1)
            goto L_0x0024
        L_0x001c:
            com.oplus.gallery.business_lib.api.ISettingDM r3 = com.oplus.aiunit.vision.e01.j()
            boolean r3 = r3.e()
        L_0x0024:
            com.oplus.gallery.photo_page.viewmodel.dataloading.j$k r0 = new com.oplus.gallery.photo_page.viewmodel.dataloading.j$k
            r0.<init>(r3)
            java.lang.String r1 = "PhotoDataLoadingViewModel"
            r2 = 7
            com.oplus.aiunit.vision.kg8.x(r1, r2, r0)
            if (r3 == 0) goto L_0x003b
            com.oplus.aiunit.vision.l1l r3 = new com.oplus.aiunit.vision.l1l
            com.oplus.gallery.framework.abilities.data.Order r0 = com.oplus.gallery.framework.abilities.data.Order.ASC
            com.oplus.gallery.framework.abilities.data.Dimension r1 = com.oplus.gallery.framework.abilities.data.Dimension.DateTaken
            r3.<init>(r0, r1)
            goto L_0x0044
        L_0x003b:
            com.oplus.aiunit.vision.l1l r3 = new com.oplus.aiunit.vision.l1l
            com.oplus.gallery.framework.abilities.data.Order r0 = com.oplus.gallery.framework.abilities.data.Order.DESC
            com.oplus.gallery.framework.abilities.data.Dimension r1 = com.oplus.gallery.framework.abilities.data.Dimension.DateTaken
            r3.<init>(r0, r1)
        L_0x0044:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getLoadOptions."
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.oplus.gallery.photo_page.viewmodel.dataloading.j$l r1 = new com.oplus.gallery.photo_page.viewmodel.dataloading.j$l
            r1.<init>(r3)
            java.lang.Object r3 = y(r0, r1)
            com.oplus.aiunit.vision.vsb r3 = (com.oplus.aiunit.vision.vsb) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.dataloading.j.t(android.os.Bundle):com.oplus.aiunit.vision.vsb");
    }

    public static qlc u(PhotoItemViewData photoItemViewData) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "photoItemViewData");
        qlc qlc = photoItemViewData.f14564a;
        if (qlc instanceof qlc) {
            return qlc;
        }
        return null;
    }

    public static String v(PhotoItemViewData photoItemViewData) {
        StringBuilder sb = new StringBuilder("ItemViewData(id:");
        sb.append(photoItemViewData.c);
        sb.append(",mediaId:");
        sb.append(photoItemViewData.d);
        sb.append(",position:");
        return kj1.a(sb, photoItemViewData.b, ')');
    }

    public static Object y(String str, Function0 function0) {
        return qi8.b("PhotoDataLoadingViewModel." + str, function0);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void d() {
        y("onCleared", new r(this));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        y("onCreate", new s(this));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        y("onDestroy", new t(this));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onPause() {
        y("onPause", new u(this));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onResume() {
        y("onResume", new v(this));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStart() {
        y("onStart", new w(this));
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onStop() {
        y("onStop", new x(this));
    }

    public final void q(PhotoItemViewData photoItemViewData) {
        String str;
        StringBuilder sb = new StringBuilder("from ");
        PhotoItemViewData f2 = e7j.f(this);
        if (f2 != null) {
            str = v(f2);
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" to ");
        sb.append(v(photoItemViewData));
        y(sb.toString(), new C0879j(this, photoItemViewData));
    }

    public final PhotoDerivativeData r() {
        return (PhotoDerivativeData) this.i.getValue();
    }

    public final boolean w() {
        j8a j8a;
        n55<qlc> n55 = this.l;
        if (n55 == null) {
            kg8.s("PhotoDataLoadingViewModel", 3, null, o.INSTANCE, 4);
            return false;
        }
        pga d2 = n55.d();
        if (d2 == null) {
            kg8.s("PhotoDataLoadingViewModel", 3, null, n.INSTANCE, 4);
            return false;
        }
        if (d2 instanceof j8a) {
            j8a = (j8a) d2;
        } else {
            j8a = null;
        }
        if (j8a != null) {
            return j8a.d();
        }
        kg8.s("PhotoDataLoadingViewModel", 3, null, new m(d2), 4);
        return false;
    }

    public final Unit x(qlc qlc) {
        List<Object> list;
        j8a j8a;
        j8a j8a2;
        if (!w()) {
            kg8.s("PhotoDataLoadingViewModel", 3, null, tlf.INSTANCE, 4);
        }
        n55<qlc> n55 = this.l;
        if (n55 == null) {
            kg8.s("PhotoDataLoadingViewModel", 3, null, wlf.INSTANCE, 4);
            list = CollectionsKt.emptyList();
        } else {
            pga d2 = n55.d();
            if (d2 == null) {
                kg8.s("PhotoDataLoadingViewModel", 3, null, vlf.INSTANCE, 4);
                list = CollectionsKt.emptyList();
            } else {
                pga d3 = n55.d();
                if (d3 instanceof j8a) {
                    j8a2 = (j8a) d3;
                } else {
                    j8a2 = null;
                }
                if (j8a2 == null) {
                    kg8.s("PhotoDataLoadingViewModel", 3, null, new ulf(d2), 4);
                    list = CollectionsKt.emptyList();
                } else {
                    list = j8a2.c();
                }
            }
        }
        if (!list.contains(qlc)) {
            kg8.s("PhotoDataLoadingViewModel", 3, null, new cmf(qlc), 4);
            return Unit.INSTANCE;
        } else if (!w()) {
            kg8.s("PhotoDataLoadingViewModel", 3, null, new dmf(qlc), 4);
            return Unit.INSTANCE;
        } else {
            n55<qlc> n552 = this.l;
            if (n552 == null) {
                kg8.s("PhotoDataLoadingViewModel", 3, null, new hmf(qlc), 4);
                return Unit.INSTANCE;
            }
            pga d4 = n552.d();
            if (d4 == null) {
                kg8.s("PhotoDataLoadingViewModel", 3, null, new gmf(qlc), 4);
                return Unit.INSTANCE;
            }
            if (d4 instanceof j8a) {
                j8a = (j8a) d4;
            } else {
                j8a = null;
            }
            if (j8a == null) {
                kg8.s("PhotoDataLoadingViewModel", 3, null, new fmf(d4), 4);
                return Unit.INSTANCE;
            }
            kg8.c("PhotoDataLoadingViewModel", 3, new emf(qlc));
            j8a.b();
            return Unit.INSTANCE;
        }
    }
}
