package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PersonPetDetailAlbumFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetDetailAlbumFragment$modifyAlbumCover$2$1$1", f = "PersonPetDetailAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class e0f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ String $pathStr;
    int label;
    final /* synthetic */ PersonPetDetailAlbumFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e0f(PersonPetDetailAlbumFragment personPetDetailAlbumFragment, String str, FragmentActivity fragmentActivity, Continuation<? super e0f> continuation) {
        super(2, continuation);
        this.this$0 = personPetDetailAlbumFragment;
        this.$pathStr = str;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e0f(this.this$0, this.$pathStr, this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PersonPetDetailAlbumFragment personPetDetailAlbumFragment = this.this$0;
            int i = PersonPetDetailAlbumFragment.d2;
            personPetDetailAlbumFragment.getClass();
            String str = fue.b(this.$pathStr).b;
            Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
            e01.i().W(this.$activity, this.this$0.l5(), Long.parseLong(str), PersonPetDetailAlbumFragment.i5(this.this$0));
            fn0.h(null, null, null, "", null, null, 55);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e0f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
