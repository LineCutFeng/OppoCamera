package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.explorepage.memories.MemoriesDetailsViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: MemoriesDetailsViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.explorepage.memories.MemoriesDetailsViewModel$setViewDataWithoutPathAsync$1", f = "MemoriesDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class stc extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $modelBundle;
    final /* synthetic */ AlbumViewData $viewData;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MemoriesDetailsViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public stc(Bundle bundle, MemoriesDetailsViewModel memoriesDetailsViewModel, AlbumViewData albumViewData, Continuation<? super stc> continuation) {
        super(2, continuation);
        this.$modelBundle = bundle;
        this.this$0 = memoriesDetailsViewModel;
        this.$viewData = albumViewData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        stc stc = new stc(this.$modelBundle, this.this$0, this.$viewData, continuation);
        stc.L$0 = obj;
        return stc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String str;
        dh0 dh0;
        Unit unit;
        wmc packedMediaSet;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!CoroutineScopeKt.isActive((CoroutineScope) this.L$0)) {
                return Unit.INSTANCE;
            }
            int i = this.$modelBundle.getInt("memories_id", -1);
            MemoriesDetailsViewModel memoriesDetailsViewModel = this.this$0;
            AlbumViewData albumViewData = this.$viewData;
            Bundle bundle = this.$modelBundle;
            try {
                Result.Companion companion = Result.Companion;
                Bundle bundle2 = new Bundle(bundle);
                bundle2.putInt("memories_id", i);
                Unit unit2 = Unit.INSTANCE;
                stc.super.setViewData(albumViewData, bundle2);
                String fue = t1l.N0.c(i).toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                albumViewData.setId(fue);
                a<qlc> aVar = memoriesDetailsViewModel.n;
                if (aVar != null) {
                    str = aVar.getName();
                } else {
                    str = null;
                }
                albumViewData.setTitle(str);
                a<qlc> aVar2 = memoriesDetailsViewModel.n;
                if (aVar2 instanceof dh0) {
                    dh0 = (dh0) aVar2;
                } else {
                    dh0 = null;
                }
                if (dh0 == null || (packedMediaSet = dh0.getPackedMediaSet()) == null) {
                    unit = null;
                } else {
                    if ((packedMediaSet instanceof ssc) && utc.h(((ssc) packedMediaSet).A)) {
                        utc.m(((ssc) packedMediaSet).A, false);
                    }
                    unit = Unit.INSTANCE;
                }
                obj2 = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            MemoriesDetailsViewModel memoriesDetailsViewModel2 = this.this$0;
            if (Result.m102exceptionOrNullimpl(obj2) != null) {
                kg8.e("MemoriesDetailsViewModel", "setViewDataWithoutPathAsync memoriesEntry is null", null);
                memoriesDetailsViewModel2.y.postValue(Boxing.boxBoolean(true));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((stc) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
