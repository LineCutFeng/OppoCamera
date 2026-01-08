package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.mr2;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.framework.abilities.selection.ISelectionAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CShotPageManagementViewModel.kt */
@SourceDebugExtension({"SMAP\nCShotPageManagementViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotPageManagementViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/pagemanagement/CShotPageManagementViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1855#2,2:285\n1002#2,2:288\n1#3:287\n*S KotlinDebug\n*F\n+ 1 CShotPageManagementViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/pagemanagement/CShotPageManagementViewModel\n*L\n202#1:285,2\n212#1:288,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wp2 extends nr2 {
    public final CShotViewModel c;
    public final CoroutineScope d;
    public final Function1<Integer, qlc> e;
    public final /* synthetic */ mr2 f;
    public boolean g;
    public final Lazy h = LazyKt.lazy(yp2.INSTANCE);
    public final Lazy i = LazyKt.lazy(new xp2(this));
    public final MutableLiveData<Float> j = new MutableLiveData<>();
    public float k = Float.NaN;

    /* compiled from: CShotPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ vbb $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vbb vbb) {
            super(0);
            this.$this_run = vbb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[covertToPhotoItemViewData] covert failed , cause mediaItem is null , itemViewData : " + this.$this_run;
        }
    }

    /* compiled from: CShotPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ qlc $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, qlc qlc) {
            super(0);
            this.$index = i;
            this.$it = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getMinMediaAspectRatio] skip aspect ratio at index: " + this.$index + ", cause width is " + this.$it.R() + " and height is " + this.$it.y();
        }
    }

    /* compiled from: CShotPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f11801a;

        public c(eq2 eq2) {
            Intrinsics.checkNotNullParameter(eq2, "function");
            this.f11801a = eq2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f11801a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f11801a;
        }

        public final int hashCode() {
            return this.f11801a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f11801a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wp2(CShotViewModel cShotViewModel, CoroutineScope coroutineScope, tr2 tr2) {
        super(cShotViewModel);
        Intrinsics.checkNotNullParameter(cShotViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(coroutineScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(tr2, "mediaItemGetter");
        this.c = cShotViewModel;
        this.d = coroutineScope;
        this.e = tr2;
        this.f = new mr2(cShotViewModel, coroutineScope, tr2);
    }

    public final void a(int i, ArrayList<Integer> arrayList) {
        PhotoItemViewData.ContentQuality contentQuality;
        vbb vbb;
        PhotoItemViewData e;
        PhotoItemViewData e2;
        CShotViewModel cShotViewModel = this.c;
        vbb vbb2 = (vbb) cShotViewModel.A.b(i);
        if (vbb2 == null || (e2 = e(vbb2)) == null) {
            contentQuality = null;
        } else {
            contentQuality = e2.a();
        }
        if (contentQuality != PhotoItemViewData.ContentQuality.HIGH && (vbb = (vbb) cShotViewModel.A.b(i)) != null && (e = e(vbb)) != null) {
            arrayList.add(Integer.valueOf(e.d));
        }
    }

    public final PhotoItemViewData e(vbb vbb) {
        qlc invoke = this.e.invoke(Integer.valueOf(vbb.getPosition()));
        if (invoke == null) {
            kg8.H("CShotPageManagementViewModel", 3, new a(vbb));
            return null;
        }
        int position = vbb.getPosition();
        Intrinsics.checkNotNullParameter(invoke, "mediaItem");
        if (!invoke.W()) {
            return null;
        }
        Intrinsics.checkNotNullParameter(invoke, "mediaItem");
        return new PhotoItemViewData(invoke, position);
    }

    public final void f() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        mr2 mr2 = this.f;
        CShotViewModel cShotViewModel = mr2.f7293a;
        Context applicationContext = cShotViewModel.u.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(ISelectionAbility.class);
        } else {
            autoCloseable = null;
        }
        ISelectionAbility iSelectionAbility = (ISelectionAbility) autoCloseable;
        if (iSelectionAbility != null) {
            try {
                qla<fue> qla = mr2.g;
                if (qla != null) {
                    iSelectionAbility.n2(qla.e());
                }
                qla<fue> qla2 = mr2.g;
                if (qla2 != null) {
                    qla2.d(mr2);
                    Unit unit = Unit.INSTANCE;
                }
                AutoCloseableKt.closeFinally(iSelectionAbility, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(iSelectionAbility, th);
                    throw th2;
                }
            }
        }
        cShotViewModel.W().d.removeObserver(new mr2.a(mr2.h));
        cShotViewModel.getActiveInfoLiveData().removeObserver(new mr2.a(mr2.i));
    }

    public final float g() {
        if (!Float.isNaN(this.k)) {
            return this.k;
        }
        int totalSize = this.c.getTotalSize();
        for (int i = 0; i < totalSize; i++) {
            qlc invoke = this.e.invoke(Integer.valueOf(i));
            if (invoke != null) {
                if (invoke.R() == 0 || invoke.y() == 0) {
                    kg8.H("CShotPageManagementViewModel", 5, new b(i, invoke));
                } else {
                    float b2 = vlc.b(invoke);
                    if (Float.isNaN(this.k) || b2 < this.k) {
                        this.k = b2;
                    }
                }
            }
        }
        return this.k;
    }

    public final void h(int i, long j, ArrayList arrayList, boolean z) {
        BuildersKt.launch$default(this, tfj.h(Dispatchers.INSTANCE), null, new zp2(this, i, z, arrayList, j, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.nr2, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        this.c.x.observeForever(new c(new eq2(this)));
        mr2 mr2 = this.f;
        CShotViewModel cShotViewModel = mr2.f7293a;
        cShotViewModel.W().d.observeForever(new mr2.a(mr2.h));
        cShotViewModel.getActiveInfoLiveData().observeForever(new mr2.a(mr2.i));
    }

    @Override // com.oplus.aiunit.vision.nr2, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        kg8.c("CShotPageManagementViewModel", 5, new dq2(this));
        if (((Boolean) this.h.getValue()).booleanValue() && this.g) {
            h(-1, System.currentTimeMillis(), new ArrayList(), false);
            this.g = false;
        }
    }
}
