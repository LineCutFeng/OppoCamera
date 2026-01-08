package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuEditActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule$doPrepareEditImageParam$5", f = "PhotoMenuEditActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class h7g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ Ref.ObjectRef<Drawable> $thumbnail;
    int label;
    final /* synthetic */ x6g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h7g(x6g x6g, qlc qlc, Function0<Unit> function0, Ref.ObjectRef<Drawable> objectRef, Continuation<? super h7g> continuation) {
        super(2, continuation);
        this.this$0 = x6g;
        this.$mediaItem = qlc;
        this.$onDone = function0;
        this.$thumbnail = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h7g(this.this$0, this.$mediaItem, this.$onDone, this.$thumbnail, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            VideoEditSpecHelper videoEditSpecHelper = x6g.z;
            this.this$0.x(this.$mediaItem, this.$onDone, this.$thumbnail.element, true);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((h7g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
