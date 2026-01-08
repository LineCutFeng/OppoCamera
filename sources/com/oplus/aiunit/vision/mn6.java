package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import com.oplus.gallery.pictureeditorpage.app.olive.OLiveEditViewModel;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorOliveUIController.kt */
/* loaded from: classes10.dex */
public final class mn6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ EditorOliveUIController this$0;

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* compiled from: EditorOliveUIController.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController$updateCurrentCover$1$1$1$1", f = "EditorOliveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.mn6$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0335a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EditorOliveUIController this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0335a(EditorOliveUIController editorOliveUIController, Continuation<? super C0335a> continuation) {
                super(2, continuation);
                this.this$0 = editorOliveUIController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0335a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    EditorOliveUIController editorOliveUIController = this.this$0;
                    editorOliveUIController.H0(editorOliveUIController.Z);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0335a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), tfj.i(Dispatchers.INSTANCE), null, new C0335a(this.this$0, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mn6(EditorOliveUIController editorOliveUIController) {
        super(0);
        this.this$0 = editorOliveUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Unit unit;
        EditorOliveUIController editorOliveUIController = this.this$0;
        if (editorOliveUIController.f0 != editorOliveUIController.Z) {
            x63.b(new StringBuilder("[updateCurrentCover] new coverPhotoTimeMs: "), this.this$0.f0, "EditorOliveUIController", null);
            EditorOliveUIController editorOliveUIController2 = this.this$0;
            if (editorOliveUIController2.Z == -1) {
                editorOliveUIController2.z0(editorOliveUIController2.b0, new nn6(editorOliveUIController2));
            }
            EditorOliveUIController editorOliveUIController3 = this.this$0;
            long j = editorOliveUIController3.f0;
            editorOliveUIController3.Z = j;
            editorOliveUIController3.z0(j, new ln6(editorOliveUIController3));
            Bitmap bitmap = this.this$0.D0().e;
            if (bitmap != null) {
                EditorOliveUIController editorOliveUIController4 = this.this$0;
                OLiveEditViewModel B0 = editorOliveUIController4.B0();
                long j2 = editorOliveUIController4.Z;
                Bitmap bitmap2 = editorOliveUIController4.a0;
                int width = bitmap2 != null ? bitmap2.getWidth() : 0;
                Bitmap bitmap3 = editorOliveUIController4.a0;
                int height = bitmap3 != null ? bitmap3.getHeight() : 0;
                a aVar = new a(editorOliveUIController4);
                B0.getClass();
                Intrinsics.checkNotNullParameter(bitmap, "coverBitmap");
                Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(B0), Dispatchers.getIO(), null, new apd(j2, B0, width, height, bitmap, aVar, null), 2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.K("EditorOliveUIController", "[updateCurrentCover] currentCoverBitmap is null", null);
            }
        }
    }
}
