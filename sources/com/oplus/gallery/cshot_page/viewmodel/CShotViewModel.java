package com.oplus.gallery.cshot_page.viewmodel;

import android.app.Application;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.gla;
import com.oplus.aiunit.vision.jp2;
import com.oplus.aiunit.vision.mn2;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.otg;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.so2;
import com.oplus.aiunit.vision.sp2;
import com.oplus.aiunit.vision.sr2;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tr2;
import com.oplus.aiunit.vision.uha;
import com.oplus.aiunit.vision.ur2;
import com.oplus.aiunit.vision.uvd;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.wp2;
import com.oplus.aiunit.vision.yca;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import com.oplus.gallery.foundation.arch.sectionpage.ISectionViewModelSet;
import com.oplus.gallery.foundation.arch.sectionpage.SectionViewModelSetManager;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;

/* compiled from: CShotViewModel.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/cshot_page/viewmodel/CShotViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Lcom/oplus/aiunit/vision/uha;", "Landroid/app/Application;", "viewModelApplication", "<init>", "(Landroid/app/Application;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CShotViewModel extends AlbumViewModel implements uha {
    public static final /* synthetic */ int C = 0;
    public final Application u;
    public Lifecycle v;
    public final Lazy w = LazyKt.lazy(new f(this));
    public final MutableLiveData<Integer> x = new MutableLiveData<>(-1);
    public final MutableLiveData<Integer> y = new MutableLiveData<>();
    public final MutableLiveData<Integer> z = new MutableLiveData<>();
    public final uvd A = new uvd(new g(this));
    public final uvd B = new uvd(new d(this));

    /* compiled from: CShotViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<so2.a, Unit> {
        final /* synthetic */ CShotViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CShotViewModel cShotViewModel) {
            super(1);
            this.this$0 = cShotViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(so2.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(so2.a aVar) {
            CShotViewModel cShotViewModel = this.this$0;
            int i = aVar.d;
            String str = aVar.f10015a;
            String str2 = aVar.b;
            int i2 = CShotViewModel.C;
            cShotViewModel.getClass();
            BuildersKt.launch$default(cShotViewModel, null, null, new ur2(str2, i, str, cShotViewModel, null), 3, null);
        }
    }

    /* compiled from: CShotViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends otg {
        public final String v;
        public final CShotViewModel w;
        public final String x;

        public b(CShotViewModel cShotViewModel, com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, String str, boolean z, fu1<qlc, vbb> fu1, int i, c cVar) {
            super(aVar, z, i, fu1, cShotViewModel, cVar);
            this.v = cShotViewModel.getTaskConfigStrategy().e(aVar.getModelType());
            this.w = cShotViewModel;
            this.x = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.x;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.w;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.v;
        }
    }

    /* compiled from: CShotViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Integer, qlc> {
        final /* synthetic */ CShotViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(CShotViewModel cShotViewModel) {
            super(1);
            this.this$0 = cShotViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ qlc invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final qlc invoke(int i) {
            if (!this.this$0.j.k.b(i)) {
                return null;
            }
            fu1<qlc, vbb> fu1 = this.this$0.j;
            obb<qlc> obb = fu1.c[i % fu1.m];
            if (obb != null) {
                return obb.b;
            }
            return null;
        }
    }

    /* compiled from: CShotViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13919a;

        public e(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f13919a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13919a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13919a;
        }

        public final int hashCode() {
            return this.f13919a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13919a.invoke(obj);
        }
    }

    /* compiled from: CShotViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<SectionViewModelSetManager> {
        final /* synthetic */ CShotViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(CShotViewModel cShotViewModel) {
            super(0);
            this.this$0 = cShotViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SectionViewModelSetManager invoke() {
            return new SectionViewModelSetManager(this.this$0);
        }
    }

    /* compiled from: CShotViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<Integer, vbb> {
        final /* synthetic */ CShotViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(CShotViewModel cShotViewModel) {
            super(1);
            this.this$0 = cShotViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ vbb invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final vbb invoke(int i) {
            if (!this.this$0.j.j.b(i)) {
                return null;
            }
            fu1<qlc, vbb> fu1 = this.this$0.j;
            return fu1.b[i % fu1.n];
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CShotViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "viewModelApplication");
        this.u = application;
        W().d.observeForever(new e(new a(this)));
    }

    public final mn2 V() {
        return (mn2) Z().a(mn2.class);
    }

    public final so2 W() {
        return (so2) Z().a(so2.class);
    }

    public final jp2 X() {
        return (jp2) Z().a(jp2.class);
    }

    public final wp2 Y() {
        return (wp2) Z().a(wp2.class);
    }

    public final ISectionViewModelSet Z() {
        return (ISectionViewModelSet) this.w.getValue();
    }

    public final void a0(int i, int i2) {
        int i3 = (i2 + 1) / 2;
        setVisibleRange(((Number) tgc.f(Integer.valueOf(i - i3), 0, Integer.valueOf(getTotalSize() - 1))).intValue(), ((Number) tgc.f(Integer.valueOf(i + i3), 0, Integer.valueOf(getTotalSize() - 1))).intValue());
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final BaseReloadTask<qlc, vbb> createReloadTask(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, fu1<qlc, vbb> fu1, boolean z, String str) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        b bVar = new b(this, aVar, str, z, fu1, getSpanCount(), new c(this));
        bVar.b = getTaskConfigStrategy().d(this, null);
        return bVar;
    }

    @Override // com.oplus.aiunit.vision.uha
    public final Lifecycle d() {
        return this.v;
    }

    @Override // com.oplus.aiunit.vision.uha
    public final void f(Lifecycle lifecycle) {
        if (!Intrinsics.areEqual(this.v, lifecycle)) {
            Lifecycle lifecycle2 = this.v;
            if (lifecycle2 != null) {
                lifecycle2.removeObserver(Z());
            }
            this.v = lifecycle;
            if (lifecycle != null) {
                lifecycle.addObserver(Z());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uha
    public final Map<Class<? extends gla>, gla> g() {
        return MapsKt.mapOf(TuplesKt.to(so2.class, new so2(this)), TuplesKt.to(jp2.class, new jp2(this)), TuplesKt.to(wp2.class, new wp2(this, this, new tr2(this))), TuplesKt.to(mn2.class, new mn2(this, new sr2(this), getSession(), this)), TuplesKt.to(sp2.class, new sp2(this)));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "CShotViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.yca
    public final boolean isInBackground() {
        if (getLifeCycleEvent() == Lifecycle.Event.ON_STOP) {
            return true;
        }
        return false;
    }

    /* compiled from: CShotViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<qlc, Integer, vbb> {
        public c(Object obj) {
            super(2, obj, CShotViewModel.class, "createViewData", "createViewData(Lcom/oplus/gallery/business_lib/model/data/base/item/MediaItem;I)Lcom/oplus/gallery/business_lib/ui/view/ItemViewData;", 0);
        }

        public final vbb invoke(qlc qlc, int i) {
            Intrinsics.checkNotNullParameter(qlc, "p0");
            int i2 = CShotViewModel.C;
            return ((CShotViewModel) this.receiver).D(i, qlc);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ vbb invoke(qlc qlc, Integer num) {
            return invoke(qlc, num.intValue());
        }
    }
}
