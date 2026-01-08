package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CardCaseAlbumViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel$requestUpdateMovableCardCaseInfo$1", f = "CardCaseAlbumViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class n53 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CardCaseAlbumViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n53(CardCaseAlbumViewModel cardCaseAlbumViewModel, Continuation<? super n53> continuation) {
        super(2, continuation);
        this.this$0 = cardCaseAlbumViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n53(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CardCaseAlbumViewModel cardCaseAlbumViewModel = this.this$0;
            int i = CardCaseAlbumViewModel.x;
            cardCaseAlbumViewModel.getClass();
            b63.f2224a.getClass();
            boolean h = b63.h();
            if (h) {
                b63.i(false);
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                context.getContentResolver().notifyChange(j45.b, null);
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                r8j.h(context2, null, "sp_key_should_show_card_case_view", true);
            } else {
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                h = r8j.b(context3, null, "sp_key_should_show_card_case_view", false);
            }
            g8d g8d = new g8d(h, b63.f());
            if (!Intrinsics.areEqual(g8d, cardCaseAlbumViewModel.u)) {
                kg8.c("CardCaseAlbumViewModel", 3, new p53(g8d, cardCaseAlbumViewModel));
                cardCaseAlbumViewModel.u = g8d;
                Job unused = BuildersKt__Builders_commonKt.launch$default(cardCaseAlbumViewModel, tfj.i(Dispatchers.INSTANCE), null, new q53(cardCaseAlbumViewModel, g8d, null), 2, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n53) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
