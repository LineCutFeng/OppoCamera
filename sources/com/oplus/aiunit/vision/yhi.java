package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$prepareBitmapTexture$1", f = "RecoverPreviewManager.kt", i = {}, l = {794}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRecoverPreviewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$prepareBitmapTexture$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,998:1\n1#2:999\n*E\n"})
/* loaded from: classes10.dex */
public final class yhi extends SuspendLambda implements Function2<ProducerScope<? super r52>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "prepareBitmapTexture: bitmap is null.";
        }
    }

    /* compiled from: RecoverPreviewManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        /* compiled from: RecoverPreviewManager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[prepareBitmapTexture]: finish";
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("RecoverPreviewManager", 3, a.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yhi(Bitmap bitmap, RecoverPreviewManager recoverPreviewManager, Continuation<? super yhi> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.this$0 = recoverPreviewManager;
    }

    public static final void invokeSuspend$lambda$3(Bitmap bitmap, ProducerScope producerScope) {
        r52 r52;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                try {
                    r52 = new r52(bitmap, true);
                    r52.load();
                } catch (Exception unused) {
                    w52.r(bitmap);
                }
                producerScope.mo1583trySendJP2dKIU(r52);
                SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
            }
        }
        r52 = null;
        producerScope.mo1583trySendJP2dKIU(r52);
        SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        yhi yhi = new yhi(this.$bitmap, this.this$0, continuation);
        yhi.L$0 = obj;
        return yhi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            if (a42.n(this.$bitmap)) {
                kg8.H("RecoverPreviewManager", 3, a.INSTANCE);
                producerScope.mo1583trySendJP2dKIU(null);
                SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
            }
            this.this$0.b.B(new g9n(5, w52.f(this.$bitmap, null), producerScope));
            b bVar = b.INSTANCE;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, bVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(ProducerScope<? super r52> producerScope, Continuation<? super Unit> continuation) {
        return ((yhi) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
