package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.glh;
import com.oplus.gallery.basebiz.transition.AnimateStyle;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.b;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: PrePhotoPageTransitionAdapter.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.transition.PrePhotoPageTransitionAdapter$refreshExitTransitionBeforeExitTransitionStarting$1", f = "PrePhotoPageTransitionAdapter.kt", i = {}, l = {AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class nlh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoPageTransitionManager.ExitTransitionFromType $exitTransitionFromType;
    final /* synthetic */ Rect $overrideEndPosition;
    final /* synthetic */ Rect $overrideStartPosition;
    final /* synthetic */ PhotoPageTransitionManager.TransitionType $suggestingTransitionType;
    int label;
    final /* synthetic */ glh this$0;

    /* compiled from: PrePhotoPageTransitionAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPageTransitionManager.TransitionType $correctedTransitionType;
        final /* synthetic */ PhotoPageTransitionManager.TransitionType $suggestingTransitionType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPageTransitionManager.TransitionType transitionType, PhotoPageTransitionManager.TransitionType transitionType2) {
            super(0);
            this.$suggestingTransitionType = transitionType;
            this.$correctedTransitionType = transitionType2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[refreshExitTransitionBeforeExitTransitionStarting] transitionType=[" + this.$suggestingTransitionType + " -> " + this.$correctedTransitionType + ']';
        }
    }

    /* compiled from: PrePhotoPageTransitionAdapter.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.transition.PrePhotoPageTransitionAdapter$refreshExitTransitionBeforeExitTransitionStarting$1$exitActivityTransition$1", f = "PrePhotoPageTransitionAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super b.a>, Object> {
        int label;
        final /* synthetic */ glh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(glh glh, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = glh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.oplus.gallery.basebiz.transition.b bVar = this.this$0.C().h;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                return bVar.c(context, context2.getDisplay().getRotation(), null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super b.a> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nlh(glh glh, PhotoPageTransitionManager.TransitionType transitionType, Rect rect, Rect rect2, PhotoPageTransitionManager.ExitTransitionFromType exitTransitionFromType, Continuation<? super nlh> continuation) {
        super(2, continuation);
        this.this$0 = glh;
        this.$suggestingTransitionType = transitionType;
        this.$overrideStartPosition = rect;
        this.$overrideEndPosition = rect2;
        this.$exitTransitionFromType = exitTransitionFromType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new nlh(this.this$0, this.$suggestingTransitionType, this.$overrideStartPosition, this.$overrideEndPosition, this.$exitTransitionFromType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        boolean z;
        boolean z2;
        boolean z3;
        AnimateStyle animateStyle;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Intent intent = null;
        boolean z4 = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            b bVar = new b(this.this$0, null);
            this.label = 1;
            obj2 = TimeoutKt.withTimeoutOrNull(300, bVar, this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.a aVar = (b.a) obj2;
        this.this$0.getClass();
        PhotoPageTransitionManager.TransitionType transitionType = this.$suggestingTransitionType;
        kg8.c("PrePhotoPageTransitionAdapter", 3, new a(transitionType, transitionType));
        glh glh = this.this$0;
        Rect rect = this.$overrideStartPosition;
        Rect rect2 = this.$overrideEndPosition;
        PhotoPageTransitionManager.ExitTransitionFromType exitTransitionFromType = this.$exitTransitionFromType;
        glh.getClass();
        int i2 = glh.a.f4632a[transitionType.ordinal()];
        int i3 = 0;
        if (i2 == 1) {
            glh.h = new PhotoPageTransitionManager.b.a(0);
            kg8.c("PrePhotoPageTransitionAdapter", 3, klh.INSTANCE);
        } else if (i2 == 2) {
            Intent intent2 = glh.f;
            if (intent2 != null) {
                intent = intent2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mIntent");
            }
            boolean areEqual = Intrinsics.areEqual("com.coloros.gallery.action.INNER_ALBUM", intent.getAction());
            if (aVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (aVar == null || aVar.b != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z || areEqual) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z || z2) {
                animateStyle = AnimateStyle.NONE;
            } else {
                animateStyle = AnimateStyle.FADE;
            }
            if (z && !z2) {
                z4 = false;
            }
            glh.h = new PhotoPageTransitionManager.b.C0640b(z3, animateStyle, glh.E(z4), glh.F(aVar, rect, rect2), exitTransitionFromType);
            kg8.c("PrePhotoPageTransitionAdapter", 3, mlh.INSTANCE);
        } else if (i2 == 3) {
            if (aVar != null) {
                i3 = aVar.b;
            }
            glh.h = new PhotoPageTransitionManager.b.a(i3);
            kg8.c("PrePhotoPageTransitionAdapter", 3, llh.INSTANCE);
        } else if (i2 == 4) {
            if (aVar != null) {
                int i4 = aVar.b;
                if (i4 == 0) {
                    kg8.c("PrePhotoPageTransitionAdapter", 3, hlh.INSTANCE);
                    glh.h = new PhotoPageTransitionManager.b.C0640b(true, glh.E(true), glh.F(aVar, rect, rect2), exitTransitionFromType);
                } else {
                    glh.h = new PhotoPageTransitionManager.b.a(i4);
                }
                kg8.c("PrePhotoPageTransitionAdapter", 3, ilh.INSTANCE);
            } else {
                Intent intent3 = glh.f;
                if (intent3 != null) {
                    intent = intent3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("mIntent");
                }
                glh.h = new PhotoPageTransitionManager.b.C0640b(Intrinsics.areEqual("com.coloros.gallery.action.INNER_ALBUM", intent.getAction()), glh.E(true), glh.F(aVar, rect, rect2), exitTransitionFromType);
                kg8.c("PrePhotoPageTransitionAdapter", 3, jlh.INSTANCE);
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((nlh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
