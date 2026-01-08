package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.abilities.editing.sink.d;
import com.oplus.gallery.photoeditor.editingvvm.output.ContentEditFileProcessType;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class gne extends Lambda implements Function3<Bitmap, rba, Integer, Unit> {
    final /* synthetic */ ContentEditFileProcessType $contentEditFileProcessType;
    final /* synthetic */ int $editorSaveStatus;
    final /* synthetic */ boolean $isTransformTag;
    final /* synthetic */ Ref.IntRef $requestCode;
    final /* synthetic */ gme this$0;

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Ref.IntRef $requestCode;
        final /* synthetic */ int $responseCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, int i, Bitmap bitmap) {
            super(0);
            this.$requestCode = intRef;
            this.$responseCode = i;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[notifySaveFile] outputSink onFrameReceived, requestCode:");
            sb.append(this.$requestCode.element);
            sb.append(" responseCode:");
            sb.append(this.$responseCode);
            sb.append(" bitmap:");
            zgl.a(this.$bitmap, sb, '*');
            sb.append(this.$bitmap.getHeight());
            return sb.toString();
        }
    }

    /* compiled from: OutputVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.output.OutputVM$notifySaveFile$3$2", f = "OutputVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ ContentEditFileProcessType $contentEditFileProcessType;
        final /* synthetic */ int $editorSaveStatus;
        final /* synthetic */ rba $hdrImageContent;
        final /* synthetic */ boolean $isTransformTag;
        final /* synthetic */ Ref.IntRef $requestCode;
        int label;
        final /* synthetic */ gme this$0;

        /* compiled from: OutputVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<laj, Unit> {
            final /* synthetic */ ContentEditFileProcessType $contentEditFileProcessType;
            final /* synthetic */ boolean $isTransformTag;
            final /* synthetic */ Ref.IntRef $requestCode;
            final /* synthetic */ gme this$0;

            /* compiled from: OutputVM.kt */
            /* renamed from: com.oplus.aiunit.vision.gne$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0216a extends Lambda implements Function0<String> {
                public static final C0216a INSTANCE = new C0216a();

                public C0216a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[outputSink] onFrameReceived, PARAMETRIC_ONLY";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(gme gme, boolean z, ContentEditFileProcessType contentEditFileProcessType, Ref.IntRef intRef) {
                super(1);
                this.this$0 = gme;
                this.$isTransformTag = z;
                this.$contentEditFileProcessType = contentEditFileProcessType;
                this.$requestCode = intRef;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(laj laj) {
                invoke(laj);
                return Unit.INSTANCE;
            }

            public final void invoke(laj laj) {
                Intrinsics.checkNotNullParameter(laj, "saveData");
                this.this$0.j = laj;
                if (this.$isTransformTag || this.$contentEditFileProcessType != ContentEditFileProcessType.UPDATE) {
                    kg8.c("OutputVM", 3, C0216a.INSTANCE);
                    gme.p(this.this$0, laj);
                    return;
                }
                xpa xpa = this.this$0.c;
                if (xpa != null) {
                    Unit unit = (Unit) han.d(xpa, "OperatingVM/CollectContentEdit", Boolean.TRUE, Boolean.FALSE);
                }
                gme gme = this.this$0;
                d dVar = gme.i;
                if (dVar != null) {
                    Ref.IntRef intRef = this.$requestCode;
                    Integer b = gme.f9810a.b.b(IAvSink.AvSinkType.OUTPUT, dVar, true);
                    intRef.element = b != null ? b.intValue() : 0;
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gme gme, rba rba, Bitmap bitmap, ContentEditFileProcessType contentEditFileProcessType, int i, boolean z, Ref.IntRef intRef, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = gme;
            this.$hdrImageContent = rba;
            this.$bitmap = bitmap;
            this.$contentEditFileProcessType = contentEditFileProcessType;
            this.$editorSaveStatus = i;
            this.$isTransformTag = z;
            this.$requestCode = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$hdrImageContent, this.$bitmap, this.$contentEditFileProcessType, this.$editorSaveStatus, this.$isTransformTag, this.$requestCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                gme gme = this.this$0;
                rba rba = this.$hdrImageContent;
                Bitmap bitmap = this.$bitmap;
                ContentEditFileProcessType contentEditFileProcessType = this.$contentEditFileProcessType;
                gme.o(gme, rba, bitmap, contentEditFileProcessType, this.$editorSaveStatus, new a(gme, this.$isTransformTag, contentEditFileProcessType, this.$requestCode));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gne(gme gme, Ref.IntRef intRef, ContentEditFileProcessType contentEditFileProcessType, int i, boolean z) {
        super(3);
        this.this$0 = gme;
        this.$requestCode = intRef;
        this.$contentEditFileProcessType = contentEditFileProcessType;
        this.$editorSaveStatus = i;
        this.$isTransformTag = z;
    }

    public final void invoke(Bitmap bitmap, rba rba, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("OutputVM", 3, new a(this.$requestCode, i, bitmap));
        gme gme = this.this$0;
        d dVar = gme.h;
        if (dVar != null) {
            gme.f9810a.b.K(IAvSink.AvSinkType.OUTPUT, dVar);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getIO(), null, new b(this.this$0, rba, bitmap, this.$contentEditFileProcessType, this.$editorSaveStatus, this.$isTransformTag, this.$requestCode, null), 2, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba, Integer num) {
        invoke(bitmap, rba, num.intValue());
        return Unit.INSTANCE;
    }
}
