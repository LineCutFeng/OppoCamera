package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.oplus.aiunit.vision.b65;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$parseExtendData$2", f = "RecoverPreviewManager.kt", i = {0, 1}, l = {252, 258, 263}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nRecoverPreviewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$parseExtendData$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,998:1\n21#2:999\n23#2:1003\n50#3:1000\n55#3:1002\n107#4:1001\n*S KotlinDebug\n*F\n+ 1 RecoverPreviewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/RecoverPreviewManager$parseExtendData$2\n*L\n247#1:999\n247#1:1003\n247#1:1000\n247#1:1002\n247#1:1001\n*E\n"})
/* loaded from: classes10.dex */
public final class RecoverPreviewManager$parseExtendData$2 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
    final /* synthetic */ b65 $dataSource;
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
            return "Session not created yet, waiting...";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RecoverPreviewManager$parseExtendData$2(RecoverPreviewManager recoverPreviewManager, b65 b65, Continuation<? super RecoverPreviewManager$parseExtendData$2> continuation) {
        super(2, continuation);
        this.this$0 = recoverPreviewManager;
        this.$dataSource = b65;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecoverPreviewManager$parseExtendData$2 recoverPreviewManager$parseExtendData$2 = new RecoverPreviewManager$parseExtendData$2(this.this$0, this.$dataSource, continuation);
        recoverPreviewManager$parseExtendData$2.L$0 = obj;
        return recoverPreviewManager$parseExtendData$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x015d A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
        // Method dump skipped, instructions count: 353
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager$parseExtendData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
        return ((RecoverPreviewManager$parseExtendData$2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
