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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GPExpressionOptEngine.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.engine.face.GPExpressionOptEngine$initDeferred$1$1", f = "GPExpressionOptEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class eh8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<GroupPhotoBestFace>>, Object> {
    final /* synthetic */ List<GroupPhotoFace> $faces;
    final /* synthetic */ GroupPhotoBestFaceClient $genBestFaceDetector;
    final /* synthetic */ long $start;
    int label;

    /* compiled from: GPExpressionOptEngine.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<optimizeExpression> getBestEyeResult cost time=");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eh8(GroupPhotoBestFaceClient groupPhotoBestFaceClient, List<GroupPhotoFace> list, long j, Continuation<? super eh8> continuation) {
        super(2, continuation);
        this.$genBestFaceDetector = groupPhotoBestFaceClient;
        this.$faces = list;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new eh8(this.$genBestFaceDetector, this.$faces, this.$start, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<GroupPhotoBestFace> takeBestFace = this.$genBestFaceDetector.takeBestFace(this.$faces);
            kg8.c("GPExpressionOptEngine", 3, new a(this.$start));
            return takeBestFace;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<GroupPhotoBestFace>> continuation) {
        return ((eh8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
