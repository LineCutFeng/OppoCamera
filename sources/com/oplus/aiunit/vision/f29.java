package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.mtb;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GifPhotoAddEditorUIController.kt */
/* loaded from: classes10.dex */
public final class f29 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ GifPhotoAddEditorUIController this$0;

    /* compiled from: GifPhotoAddEditorUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.GifPhotoAddEditorUIController$addModelObserve$1$1$1", f = "GifPhotoAddEditorUIController.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $dialogMessage;
        int label;
        final /* synthetic */ GifPhotoAddEditorUIController this$0;

        /* compiled from: GifPhotoAddEditorUIController.kt */
        /* renamed from: com.oplus.aiunit.vision.f29$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0175a extends Lambda implements Function0<String> {
            public static final C0175a INSTANCE = new C0175a();

            public C0175a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[addModelObserve] show loading dialog.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GifPhotoAddEditorUIController gifPhotoAddEditorUIController, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gifPhotoAddEditorUIController;
            this.$dialogMessage = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$dialogMessage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.i("GifPhotoAddEditorUIController", C0175a.INSTANCE, 2);
                BaseActivity r0 = this.this$0.d.r0();
                String str = this.$dialogMessage;
                Intrinsics.checkNotNullExpressionValue(str, "$dialogMessage");
                this.label = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                mtb.a aVar = new mtb.a((Context) r0, false);
                aVar.e = str;
                aVar.e(false);
                mtb mtb = (mtb) aVar.a();
                cancellableContinuationImpl.invokeOnCancellation(new ntb(mtb));
                mtb.k();
                otb.f8219a = mtb;
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f29(GifPhotoAddEditorUIController gifPhotoAddEditorUIController) {
        super(1);
        this.this$0 = gifPhotoAddEditorUIController;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0.d.r0()), Dispatchers.getMain(), null, new a(this.this$0, str, null), 2, null);
    }
}
