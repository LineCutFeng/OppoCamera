package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIEliminateEngine.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.engine.ai.AIEliminateEngine$detectPhoto$1", f = "AIEliminateEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAIEliminateEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateEngine.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/AIEliminateEngine$detectPhoto$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1774#2,4:160\n*S KotlinDebug\n*F\n+ 1 AIEliminateEngine.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/AIEliminateEngine$detectPhoto$1\n*L\n68#1:160,4\n*E\n"})
/* loaded from: classes10.dex */
public final class ja extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Function1<qre, Unit> $callback;
    int label;
    final /* synthetic */ ga this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.qre, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ja(Function1<? super qre, Unit> function1, ga gaVar, Bitmap bitmap, Continuation<? super ja> continuation) {
        super(2, continuation);
        this.$callback = function1;
        this.this$0 = gaVar;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ja(this.$callback, this.this$0, this.$bitmap, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0079 A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:5:0x0034, B:7:0x0042, B:10:0x004c, B:14:0x0067, B:20:0x0079, B:22:0x009b, B:24:0x00af, B:26:0x00bb, B:30:0x00c6, B:31:0x00d5, B:33:0x0102, B:37:0x010d, B:38:0x011b), top: B:71:0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d5 A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:5:0x0034, B:7:0x0042, B:10:0x004c, B:14:0x0067, B:20:0x0079, B:22:0x009b, B:24:0x00af, B:26:0x00bb, B:30:0x00c6, B:31:0x00d5, B:33:0x0102, B:37:0x010d, B:38:0x011b), top: B:71:0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0171  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
        // Method dump skipped, instructions count: 405
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ja.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ja) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
