package com.oplus.aiunit.vision;

import com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFace;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GPExpressionOptEngine.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.engine.face.GPExpressionOptEngine$optimizeExpression$2$1$1$genBestFaceList$2", f = "GPExpressionOptEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class th8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<GroupPhotoBestFace>>, Object> {
    final /* synthetic */ GroupPhotoBestFaceClient $genBestFaceDetector;
    final /* synthetic */ long $start;
    final /* synthetic */ Ref.LongRef $takeBestFaceCostTime;
    final /* synthetic */ List<GroupPhotoFace> $validClosedFaceList;
    int label;

    /* compiled from: GPExpressionOptEngine.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.LongRef $takeBestFaceCostTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.LongRef longRef) {
            super(0);
            this.$takeBestFaceCostTime = longRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<optimizeExpression> takeBestFace cost time=" + this.$takeBestFaceCostTime.element;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public th8(GroupPhotoBestFaceClient groupPhotoBestFaceClient, List<GroupPhotoFace> list, Ref.LongRef longRef, long j, Continuation<? super th8> continuation) {
        super(2, continuation);
        this.$genBestFaceDetector = groupPhotoBestFaceClient;
        this.$validClosedFaceList = list;
        this.$takeBestFaceCostTime = longRef;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new th8(this.$genBestFaceDetector, this.$validClosedFaceList, this.$takeBestFaceCostTime, this.$start, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<GroupPhotoBestFace> takeBestFace = this.$genBestFaceDetector.takeBestFace(this.$validClosedFaceList);
            Ref.LongRef longRef = this.$takeBestFaceCostTime;
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            longRef.element = System.currentTimeMillis() - j;
            kg8.c("GPExpressionOptEngine", 3, new a(longRef));
            return takeBestFace;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<GroupPhotoBestFace>> continuation) {
        return ((th8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
