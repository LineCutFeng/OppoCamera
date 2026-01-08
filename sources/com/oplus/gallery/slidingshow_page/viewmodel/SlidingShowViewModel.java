package com.oplus.gallery.slidingshow_page.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ouk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.ttk;
import com.oplus.aiunit.vision.vtk;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* compiled from: SlidingShowViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/slidingshow_page/viewmodel/SlidingShowViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "slidingshow_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSlidingShowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingShowViewModel.kt\ncom/oplus/gallery/slidingshow_page/viewmodel/SlidingShowViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
/* loaded from: classes10.dex */
public final class SlidingShowViewModel extends BaseViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final MutableLiveData<Integer> f15514a = new MutableLiveData<>(0);
    public final MutableLiveData<Integer> b = new MutableLiveData<>(-1);
    public final ttk c = new ttk(ViewModelKt.getViewModelScope(this), getSession(), new a(this));
    public final ouk d = new ouk(ViewModelKt.getViewModelScope(this), getSession(), new b(this));
    public final vtk e = new vtk();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingShowViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.a();
        this.d.a();
        vtk vtk = this.e;
        vtk.p = false;
        Job job = vtk.o;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        kg8.e("PagingManager", "release", null);
        kg8.e("SlidingShowViewModel", "onCleared", null);
    }

    /* compiled from: SlidingShowViewModel.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Integer, qlc> {
        public a(Object obj) {
            super(1, obj, SlidingShowViewModel.class, "getMediaItem", "getMediaItem(I)Lcom/oplus/gallery/business_lib/model/data/base/item/MediaItem;", 0);
        }

        public final qlc invoke(int i) {
            vtk vtk = ((SlidingShowViewModel) this.receiver).e;
            int i2 = i - vtk.f.f11210a;
            if (i2 < 0 || i2 >= vtk.h.size()) {
                return null;
            }
            return vtk.h.get(i2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ qlc invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* compiled from: SlidingShowViewModel.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Integer, qlc> {
        public b(Object obj) {
            super(1, obj, SlidingShowViewModel.class, "getMediaItem", "getMediaItem(I)Lcom/oplus/gallery/business_lib/model/data/base/item/MediaItem;", 0);
        }

        public final qlc invoke(int i) {
            vtk vtk = ((SlidingShowViewModel) this.receiver).e;
            int i2 = i - vtk.f.f11210a;
            if (i2 < 0 || i2 >= vtk.h.size()) {
                return null;
            }
            return vtk.h.get(i2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ qlc invoke(Integer num) {
            return invoke(num.intValue());
        }
    }
}
