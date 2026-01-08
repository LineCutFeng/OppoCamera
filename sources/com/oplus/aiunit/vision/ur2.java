package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.cshot_page.viewmodel.CShotViewModel$initPhotoData$1", f = "CShotViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCShotViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotViewModel.kt\ncom/oplus/gallery/cshot_page/viewmodel/CShotViewModel$initPhotoData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
/* loaded from: classes8.dex */
public final class ur2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $dataSetPath;
    final /* synthetic */ int $focusSlot;
    final /* synthetic */ String $modelType;
    int label;
    final /* synthetic */ CShotViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ur2(String str, int i, String str2, CShotViewModel cShotViewModel, Continuation<? super ur2> continuation) {
        super(2, continuation);
        this.$dataSetPath = str;
        this.$focusSlot = i;
        this.$modelType = str2;
        this.this$0 = cShotViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ur2(this.$dataSetPath, this.$focusSlot, this.$modelType, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ListViewModel.setViewData$default(this.this$0, new AlbumViewData(this.$dataSetPath, this.$focusSlot, this.$modelType, true, 0, 0, null, null, null, null, null, null, 0, 8128, null), null, 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ur2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
