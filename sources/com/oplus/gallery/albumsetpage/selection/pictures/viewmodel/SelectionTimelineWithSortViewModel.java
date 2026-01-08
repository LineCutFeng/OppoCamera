package com.oplus.gallery.albumsetpage.selection.pictures.viewmodel;

import android.app.Application;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.imd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.tfj;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SelectionTimelineWithSortViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionTimelineWithSortViewModel;", "Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionTimelineTabViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionTimelineWithSortViewModel extends SelectionTimelineTabViewModel {
    public static final /* synthetic */ int e0 = 0;
    public final String c0 = "SelectionTimelineWithSort";
    public final imd d0 = new imd();

    /* compiled from: SelectionTimelineWithSortViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ fue $item;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fue fue) {
            super(0);
            this.$item = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSelectionChange item:" + this.$item + " position is INVALID_INDEX, can not update selected";
        }
    }

    /* compiled from: SelectionTimelineWithSortViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionTimelineWithSortViewModel$onSelectionChange$2", f = "SelectionTimelineWithSortViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $position;
        final /* synthetic */ boolean $selected;
        int label;
        final /* synthetic */ SelectionTimelineWithSortViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectionTimelineWithSortViewModel selectionTimelineWithSortViewModel, int i, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = selectionTimelineWithSortViewModel;
            this.$position = i;
            this.$selected = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$position, this.$selected, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.onSelectItemChange(this.$position, this.$selected);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionTimelineWithSortViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionTimelineTabViewModel, com.oplus.gallery.business_lib.timeline.viewmodel.TimeNodeViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.c0;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionTimelineTabViewModel, com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final sla<fue> getSelectionModel() {
        return this.d0;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public final void onSelectionChange(fue fue, NotifyState notifyState) {
        Intrinsics.checkNotNullParameter(notifyState, "state");
        super.onSelectionChange(fue, notifyState);
        if (isResumed()) {
            int M = M(L(), String.valueOf(fue));
            if (M == -1) {
                kg8.i(this.f13675a, new a(fue), 2);
                return;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new b(this, M, isItemSelected(M), null), 2, null);
        }
    }
}
