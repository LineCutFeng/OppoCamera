package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.eraser.client.PasserbyRecognitionClient;
import com.oplus.aiunit.eraser.data.PasserbyRecognitionResult;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.gallery.photoeditor.R$id;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIEliminateEngine.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.engine.ai.AIEliminateEngine$detectPasserby$1", f = "AIEliminateEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAIEliminateEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateEngine.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/AIEliminateEngine$detectPasserby$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1774#2,4:160\n*S KotlinDebug\n*F\n+ 1 AIEliminateEngine.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/AIEliminateEngine$detectPasserby$1\n*L\n134#1:160,4\n*E\n"})
/* loaded from: classes10.dex */
public final class ia extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Function1<sqj, Unit> $callback;
    final /* synthetic */ sqj $segmentResult;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ga this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.sqj, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ia(sqj sqj, ga gaVar, Bitmap bitmap, Function1<? super sqj, Unit> function1, Continuation<? super ia> continuation) {
        super(2, continuation);
        this.$segmentResult = sqj;
        this.this$0 = gaVar;
        this.$bitmap = bitmap;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ia iaVar = new ia(this.$segmentResult, this.this$0, this.$bitmap, this.$callback, continuation);
        iaVar.L$0 = obj;
        return iaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        zqj zqj;
        List<yqj> list;
        qlc qlc;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            sqj sqj = this.$segmentResult;
            SegmentData segmentData = sqj.c.b;
            Object obj3 = null;
            if (segmentData != null) {
                ga gaVar = this.this$0;
                Bitmap bitmap = this.$bitmap;
                Function1<sqj, Unit> function1 = this.$callback;
                ste ste = (ste) gaVar.j().h.getValue();
                ste.getClass();
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Bitmap bitmap2 = sqj.f10041a;
                Intrinsics.checkNotNullParameter(bitmap2, "segmentMask");
                Intrinsics.checkNotNullParameter(segmentData, "segmentData");
                try {
                    Result.Companion companion = Result.Companion;
                    long currentTimeMillis = System.currentTimeMillis();
                    PasserbyRecognitionResult processStage = ((PasserbyRecognitionClient) ste.b.getValue()).processStage(bitmap, bitmap2, segmentData);
                    if (!(processStage != null || y37.c == -1 || (qlc = y37.f12385a) == null)) {
                        sh6.a(-1, -1, "", R$id.strategy_ai_eliminate, qlc);
                    }
                    sqj a2 = ste.a(processStage);
                    StringBuilder sb = new StringBuilder("[detect] cost time:");
                    kg8 kg8 = kg8.f6299a;
                    sb.append(System.currentTimeMillis() - currentTimeMillis);
                    sb.append("ms, result:");
                    sb.append(processStage);
                    kg8.e("PasserbyDetectClient", sb.toString(), null);
                    obj2 = Result.m99constructorimpl(a2);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                if (r0 != null) {
                    kg8.o("PasserbyDetectClient", "[detect] error", r0);
                }
                if (!Result.m105isFailureimpl(obj2)) {
                    obj3 = obj2;
                }
                sqj sqj2 = (sqj) obj3;
                function1.invoke(sqj2);
                ArrayList arrayList = y37.n;
                int i = 0;
                if (!(sqj2 == null || (zqj = sqj2.c) == null || (list = zqj.f13104a) == null)) {
                    List<yqj> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        for (yqj yqj : list2) {
                            if ((StringsKt__StringsJVMKt.startsWith$default(yqj.c, "passerby", false, 2, null)) && (i = i + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                Boxing.boxBoolean(arrayList.add(Boxing.boxInt(i)));
            } else {
                Function1<sqj, Unit> function12 = this.$callback;
                kg8.K("AIEliminateEngine", "[detectPasserby] segmentData is null, can't not detect", null);
                function12.invoke(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ia) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
