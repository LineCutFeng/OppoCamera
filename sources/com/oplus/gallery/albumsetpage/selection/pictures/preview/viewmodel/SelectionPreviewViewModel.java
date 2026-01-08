package com.oplus.gallery.albumsetpage.selection.pictures.preview.viewmodel;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.htj;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.vbb;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionPreviewViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/viewmodel/SelectionPreviewViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class SelectionPreviewViewModel extends AlbumViewModel {
    public final htj<fue> u = new htj<>();
    public final MutableLiveData<vbb> v;
    public final MutableLiveData w;
    public Integer x;

    /* compiled from: SelectionPreviewViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.preview.viewmodel.SelectionPreviewViewModel$selectAll$1", f = "SelectionPreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Set<? extends fue>>, Object> {
        int label;
        final /* synthetic */ SelectionPreviewViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionPreviewViewModel selectionPreviewViewModel, Continuation<? super a> continuation) {
            super(1, continuation);
            this.this$0 = selectionPreviewViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends fue>> continuation) {
            return invoke((Continuation<? super Set<fue>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<fue> allPath;
            Set set;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.oplus.gallery.framework.abilities.data.model.a<qlc> model = this.this$0.getModel();
                if (model == null || (allPath = model.getAllPath()) == null || (set = CollectionsKt.toSet(allPath)) == null) {
                    return SetsKt.emptySet();
                }
                return set;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(Continuation<? super Set<fue>> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SelectionPreviewViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.preview.viewmodel.SelectionPreviewViewModel$unselectAll$1", f = "SelectionPreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Set<? extends fue>>, Object> {
        int label;
        final /* synthetic */ SelectionPreviewViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionPreviewViewModel selectionPreviewViewModel, Continuation<? super b> continuation) {
            super(1, continuation);
            this.this$0 = selectionPreviewViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends fue>> continuation) {
            return invoke((Continuation<? super Set<fue>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<fue> allPath;
            Set set;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.oplus.gallery.framework.abilities.data.model.a<qlc> model = this.this$0.getModel();
                if (model == null || (allPath = model.getAllPath()) == null || (set = CollectionsKt.toSet(allPath)) == null) {
                    return SetsKt.emptySet();
                }
                return set;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(Continuation<? super Set<fue>> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionPreviewViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<vbb> mutableLiveData = new MutableLiveData<>();
        this.v = mutableLiveData;
        this.w = mutableLiveData;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    /* renamed from: O */
    public final void onLoadingFinished(vbb[] vbbArr, Integer num) {
        super.onLoadingFinished(vbbArr, num);
        V();
    }

    public final void V() {
        Integer num;
        if (getReloadInfo().n > 0 && (num = this.x) != null) {
            int intValue = num.intValue();
            int i = getReloadInfo().n;
            int i2 = intValue % i;
            vbb vbb = (vbb) ArraysKt.getOrNull(getReloadInfo().b, i2 + (i & (((i2 ^ i) & ((-i2) | i2)) >> 31)));
            if (vbb != null) {
                MutableLiveData<vbb> mutableLiveData = this.v;
                if (!Intrinsics.areEqual(mutableLiveData.getValue(), vbb)) {
                    mutableLiveData.postValue(vbb);
                }
            }
        }
    }

    public final void W(int i) {
        Integer num = this.x;
        if (num == null || num.intValue() != i) {
            this.x = Integer.valueOf(i);
            V();
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final int getSelectedItemCount() {
        return sla.a.b(this.u, 0, false, 3);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla getSelectionModel() {
        return this.u;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "SelectionPreviewViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void selectAll() {
        this.u.t(new a(this, null));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void unselectAll() {
        this.u.A(new b(this, null));
    }
}
