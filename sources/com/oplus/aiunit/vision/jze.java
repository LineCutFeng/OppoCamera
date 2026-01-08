package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumSetHeaderViewDataBinding$selectionListener$1$onSelectionChange$1", f = "PersonPetAlbumSetHeaderViewDataBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetHeaderViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetHeaderViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/personpet/PersonPetAlbumSetHeaderViewDataBinding$selectionListener$1$onSelectionChange$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,556:1\n1#2:557\n*E\n"})
/* loaded from: classes8.dex */
public final class jze extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ vye this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jze(vye vye, Continuation<? super jze> continuation) {
        super(2, continuation);
        this.this$0 = vye;
    }

    public static final void invokeSuspend$lambda$1(vye vye) {
        PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1 personPetAlbumSetHeaderViewDataBinding$getAdapter$1 = vye.s;
        personPetAlbumSetHeaderViewDataBinding$getAdapter$1.notifyItemRangeChanged(0, personPetAlbumSetHeaderViewDataBinding$getAdapter$1.f);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jze(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            vye vye = this.this$0;
            int i = vye.A;
            vye.i().post(new krk(this.this$0, 2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jze) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
