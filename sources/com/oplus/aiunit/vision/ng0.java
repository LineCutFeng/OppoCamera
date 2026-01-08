package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AlbumGroupSortViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AlbumGroupSortViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AlbumGroupSortViewModel$reloadGroupData$1", f = "AlbumGroupSortViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ng0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $entrance;
    int label;
    final /* synthetic */ AlbumGroupSortViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ng0(AlbumGroupSortViewModel albumGroupSortViewModel, String str, Continuation<? super ng0> continuation) {
        super(2, continuation);
        this.this$0 = albumGroupSortViewModel;
        this.$entrance = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ng0(this.this$0, this.$entrance, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AlbumGroupSortViewModel albumGroupSortViewModel = this.this$0;
            mg0 mg0 = new mg0(albumGroupSortViewModel, this.$entrance, albumGroupSortViewModel.f);
            Boolean bool = null;
            mg0.b = albumGroupSortViewModel.getTaskConfigStrategy().d(albumGroupSortViewModel, null);
            eoa eoa = albumGroupSortViewModel.g;
            if (eoa != null) {
                bool = eoa.D2(mg0);
            }
            if (bi8.F()) {
                kg8.b("AlbumGroupSortViewModel", 3, "submitTask");
            }
            if (bool != null) {
                bool.booleanValue();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ng0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
