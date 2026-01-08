package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.fbe;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PersonPetGroupAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel$updateAllViewDataSelection$1", f = "PersonPetGroupAlbumSetViewModel.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_AC4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class n1f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PersonPetGroupAlbumSetViewModel this$0;

    /* compiled from: PersonPetGroupAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel$updateAllViewDataSelection$1$1", f = "PersonPetGroupAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PersonPetGroupAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = personPetGroupAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel = this.this$0;
                int i = PersonPetGroupAlbumSetViewModel.e;
                hbe<fue> onSelectionListener = personPetGroupAlbumSetViewModel.getOnSelectionListener();
                if (onSelectionListener != null) {
                    fbe.a.a(onSelectionListener, null, null, 3);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n1f(PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel, Continuation<? super n1f> continuation) {
        super(2, continuation);
        this.this$0 = personPetGroupAlbumSetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n1f(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bundle supportedAbilities;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AlbumViewData[] albumViewDataArr = this.this$0.getReloadInfo().b;
            for (AlbumViewData albumViewData : albumViewDataArr) {
                if (!(albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null)) {
                    sue sue = this.this$0.d;
                    fue b = fue.b(albumViewData.getId());
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    supportedAbilities.putBoolean("isSelected", sue.i(b));
                }
            }
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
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
        return ((n1f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
