package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkInfoEditorUtil.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.watermark.utils.WatermarkInfoEditorUtil$addWatermarkMasterAsync$1", f = "WatermarkInfoEditorUtil.kt", i = {0, 1}, l = {401, 404}, m = "invokeSuspend", n = {"$this$launch", "displayRectFPair"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nWatermarkInfoEditorUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkInfoEditorUtil.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/utils/WatermarkInfoEditorUtil$addWatermarkMasterAsync$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,472:1\n1#2:473\n29#3:474\n81#4:475\n*S KotlinDebug\n*F\n+ 1 WatermarkInfoEditorUtil.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/utils/WatermarkInfoEditorUtil$addWatermarkMasterAsync$1\n*L\n406#1:474\n406#1:475\n*E\n"})
/* loaded from: classes10.dex */
public final class msn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function3<Bitmap, RectF, RectF, Unit> $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ Bitmap $inputBitmap;
    final /* synthetic */ c9a $session;
    final /* synthetic */ Ref.ObjectRef<d4a> $usage;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: WatermarkInfoEditorUtil.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.watermark.utils.WatermarkInfoEditorUtil$addWatermarkMasterAsync$1$bitmap$1$1", f = "WatermarkInfoEditorUtil.kt", i = {}, l = {403}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ Bitmap $inputBitmap;
        final /* synthetic */ c9a $it;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, c9a c9a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$inputBitmap = bitmap;
            this.$it = c9a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$inputBitmap, this.$it, continuation);
        }

        /* JADX WARN: Type inference failed for: r10v0, types: [T, com.oplus.gallery.framework.abilities.editing.sink.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Size size = new Size(this.$inputBitmap.getWidth(), this.$inputBitmap.getHeight());
                c9a c9a = this.$it;
                this.label = 1;
                Lazy lazy = lsn.f6905a;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                long currentTimeMillis = System.currentTimeMillis();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new com.oplus.gallery.framework.abilities.editing.sink.a(size.getWidth(), size.getHeight(), new rsn(cancellableContinuationImpl, objectRef, currentTimeMillis, c9a));
                c9a.X().f12982a.b(IAvSink.AvSinkType.BITMAP, (IAvSink) objectRef.element);
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: WatermarkInfoEditorUtil.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.watermark.utils.WatermarkInfoEditorUtil$addWatermarkMasterAsync$1$displayRectFPair$1$1", f = "WatermarkInfoEditorUtil.kt", i = {}, l = {400}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends RectF, ? extends RectF>>, Object> {
        final /* synthetic */ d4a $it;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(d4a d4a, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$it = d4a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$it, continuation);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: com.oplus.aiunit.vision.d4a */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v0, types: [T, com.oplus.aiunit.vision.d4a$a, com.oplus.aiunit.vision.qsn] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 1
                if (r1 == 0) goto L_0x0017
                if (r1 != r2) goto L_0x000f
                kotlin.ResultKt.throwOnFailure(r11)
                goto L_0x005e
            L_0x000f:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L_0x0017:
                kotlin.ResultKt.throwOnFailure(r11)
                com.oplus.aiunit.vision.d4a r11 = r10.$it
                r10.label = r2
                kotlin.Lazy r1 = com.oplus.aiunit.vision.lsn.f6905a
                kotlinx.coroutines.CancellableContinuationImpl r7 = new kotlinx.coroutines.CancellableContinuationImpl
                kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r10)
                r7.<init>(r1, r2)
                r7.initCancellability()
                long r4 = java.lang.System.currentTimeMillis()
                kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
                r8.<init>()
                com.oplus.aiunit.vision.qsn r9 = new com.oplus.aiunit.vision.qsn
                r1 = r9
                r2 = r7
                r3 = r8
                r6 = r11
                r1.<init>(r2, r3, r4, r6)
                r8.element = r9
                java.lang.String r1 = "key_ai_master_image_display_rect"
                r11.e(r1, r9)
                T r1 = r8.element
                com.oplus.aiunit.vision.d4a$a r1 = (com.oplus.aiunit.vision.d4a.a) r1
                java.lang.String r2 = "key_ai_master_overlay_display_rect"
                r11.e(r2, r1)
                java.lang.Object r11 = r7.getResult()
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r11 != r1) goto L_0x005b
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r10)
            L_0x005b:
                if (r11 != r0) goto L_0x005e
                return r0
            L_0x005e:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.msn.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends RectF, ? extends RectF>> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function3<? super android.graphics.Bitmap, ? super android.graphics.RectF, ? super android.graphics.RectF, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public msn(Ref.ObjectRef<d4a> objectRef, c9a c9a, Function3<? super Bitmap, ? super RectF, ? super RectF, Unit> function3, Bitmap bitmap, Context context, Continuation<? super msn> continuation) {
        super(2, continuation);
        this.$usage = objectRef;
        this.$session = c9a;
        this.$callback = function3;
        this.$inputBitmap = bitmap;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        msn msn = new msn(this.$usage, this.$session, this.$callback, this.$inputBitmap, this.$context, continuation);
        msn.L$0 = obj;
        return msn;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
        // Method dump skipped, instructions count: 200
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.msn.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((msn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
