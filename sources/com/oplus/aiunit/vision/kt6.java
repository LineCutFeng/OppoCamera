package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.backup.sdk.common.utils.ModuleType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: EditorSuperTextState.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextState$executeOcr$2", f = "EditorSuperTextState.kt", i = {}, l = {ModuleType.TYPE_LAUNCHER}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class kt6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $newBitmap;
    final /* synthetic */ oil $newImageInfo;
    final /* synthetic */ int $newWidth;
    final /* synthetic */ float $scaleFactor;
    int label;
    final /* synthetic */ jt6 this$0;

    /* compiled from: EditorSuperTextState.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextState$executeOcr$2$2", f = "EditorSuperTextState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nEditorSuperTextState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorSuperTextState.kt\ncom/oplus/gallery/pictureeditorpage/app/supertext/recognize/EditorSuperTextState$executeOcr$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,586:1\n1#2:587\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ o90 $ocrResult;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ jt6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jt6 jt6, o90 o90, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = jt6;
            this.$ocrResult = o90;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, this.$ocrResult, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:29:0x005f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                if (r0 != 0) goto L_0x0069
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                com.oplus.aiunit.vision.jt6 r6 = r5.this$0
                com.oplus.aiunit.vision.jt6.Y(r6)
                com.oplus.aiunit.vision.o90 r6 = r5.$ocrResult
                r0 = 1
                r1 = 0
                if (r6 == 0) goto L_0x0021
                boolean r2 = r6.b()
                if (r2 != r0) goto L_0x0021
                r2 = r0
                goto L_0x0022
            L_0x0021:
                r2 = r1
            L_0x0022:
                r3 = 0
                if (r2 == 0) goto L_0x0026
                goto L_0x0027
            L_0x0026:
                r6 = r3
            L_0x0027:
                if (r6 == 0) goto L_0x005c
                com.oplus.aiunit.vision.jt6 r5 = r5.this$0
                com.oplus.aiunit.vision.n90 r6 = r6.b
                if (r6 == 0) goto L_0x005c
                com.oplus.aiunit.vision.ohl r2 = r5.O
                r2.getClass()
                java.lang.String r4 = "aiUnitOCRResult"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
                com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout r2 = r2.e
                if (r2 == 0) goto L_0x0044
                com.oplus.aiunit.vision.result.ocr.OCRResult r6 = r6.a()
                r2.setData(r6)
            L_0x0044:
                com.oplus.gallery.photoeditor.base.PhotoEditorView r6 = r5.c
                com.oplus.gallery.photoeditor.base.PhotoEditorView$a r6 = r6.h0
                com.oplus.gallery.photoeditor.base.PhotoEditorView$a r2 = com.oplus.gallery.photoeditor.base.PhotoEditorView.a.ENDED
                if (r6 != r2) goto L_0x004d
                r1 = r0
            L_0x004d:
                if (r1 == 0) goto L_0x0059
                boolean r6 = r5.E
                if (r6 == 0) goto L_0x0054
                goto L_0x0059
            L_0x0054:
                com.oplus.aiunit.vision.ohl r5 = r5.O
                r5.b(r0)
            L_0x0059:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                goto L_0x005d
            L_0x005c:
                r5 = r3
            L_0x005d:
                if (r5 != 0) goto L_0x0066
                java.lang.String r5 = "EditorSuperTextState"
                java.lang.String r6 = "[prepareOcr], can't update ocr result because ocr error"
                com.oplus.aiunit.vision.kg8.K(r5, r6, r3)
            L_0x0066:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L_0x0069:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kt6.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kt6(jt6 jt6, oil oil, Bitmap bitmap, float f, int i, Continuation<? super kt6> continuation) {
        super(2, continuation);
        this.this$0 = jt6;
        this.$newImageInfo = oil;
        this.$newBitmap = bitmap;
        this.$scaleFactor = f;
        this.$newWidth = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kt6(this.this$0, this.$newImageInfo, this.$newBitmap, this.$scaleFactor, this.$newWidth, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            jt6 jt6 = this.this$0;
            oil oil = jt6.y;
            if (oil != null) {
                com.oplus.gallery.business_lib.supertext.a aVar = jt6.v;
                aVar.getClass();
                Intrinsics.checkNotNullParameter(oil, "superTextImageInfo");
                aVar.l(new ihl(aVar, oil));
            }
            jt6 jt62 = this.this$0;
            oil oil2 = this.$newImageInfo;
            jt62.y = oil2;
            o90 h = jt62.v.h(this.$newBitmap, oil2, this.$scaleFactor);
            this.this$0.C = this.$newWidth;
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar2 = new a(this.this$0, h, null);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar2, this) == coroutine_suspended) {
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
        return ((kt6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
