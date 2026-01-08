package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$applyEffectsToExportedImage$2$3", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class e4e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $requestCode;
    final /* synthetic */ Function3<Bitmap, Bitmap, Object, Unit> $resultCallback;
    int label;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<mp6, Boolean> {
        final /* synthetic */ int $requestCode;
        final /* synthetic */ Function3<Bitmap, Bitmap, Object, Unit> $resultCallback;
        final /* synthetic */ h this$0;

        /* compiled from: OliveVM.kt */
        /* renamed from: com.oplus.aiunit.vision.e4e$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0161a extends Lambda implements Function0<String> {
            final /* synthetic */ mp6 $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0161a(mp6 mp6) {
                super(0);
                this.$result = mp6;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[applyEffectsToExportedImage] failed code: " + this.$result.f7270a + ", msg:" + this.$result.d;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function3<? super android.graphics.Bitmap, ? super android.graphics.Bitmap, java.lang.Object, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, h hVar, Function3<? super Bitmap, ? super Bitmap, Object, Unit> function3) {
            super(1);
            this.$requestCode = i;
            this.this$0 = hVar;
            this.$resultCallback = function3;
        }

        public final Boolean invoke(mp6 mp6) {
            boolean z;
            Intrinsics.checkNotNullParameter(mp6, "result");
            int i = this.$requestCode;
            int i2 = mp6.f7270a;
            if (i < i2) {
                z = false;
            } else {
                if (i > i2) {
                    h hVar = this.this$0;
                    List<String> list = h.Q;
                    hVar.K(true);
                } else if (mp6.c == -1) {
                    kg8.s("OliveVM", 3, null, new C0161a(mp6), 4);
                    this.$resultCallback.invoke(null, null, null);
                }
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function3<? super android.graphics.Bitmap, ? super android.graphics.Bitmap, java.lang.Object, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e4e(h hVar, int i, Function3<? super Bitmap, ? super Bitmap, Object, Unit> function3, Continuation<? super e4e> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$requestCode = i;
        this.$resultCallback = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e4e(this.this$0, this.$requestCode, this.$resultCallback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            h hVar = this.this$0;
            List<String> list = h.Q;
            xpa xpa = hVar.c;
            if (xpa != null) {
                han.m(xpa, "Pipeline/EditorResultState", false, new a(this.$requestCode, hVar, this.$resultCallback));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e4e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
