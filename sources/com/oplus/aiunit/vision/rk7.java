package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExportVideoTask.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.ExportVideoTask$removeCoverClip$1", f = "ExportVideoTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class rk7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ qk7 this$0;

    /* compiled from: ExportVideoTask.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qk7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qk7 qk7) {
            super(0);
            this.this$0 = qk7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeCoverClip] timelineLastPosition is " + this.this$0.j;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rk7(qk7 qk7, Continuation<? super rk7> continuation) {
        super(2, continuation);
        this.this$0 = qk7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rk7(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<? extends spa> videoTrackList;
        spa spa;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MeicamTimeline t = this.this$0.e.t();
            if (!(t == null || (videoTrackList = t.getVideoTrackList()) == null || (spa = (spa) CollectionsKt.firstOrNull((List<? extends Object>) videoTrackList)) == null)) {
                qk7 qk7 = this.this$0;
                d6a O3 = spa.O3(0);
                if (O3 != null) {
                    str = O3.getFilePath();
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, qk7.d)) {
                    spa.X(qk7.e.t());
                }
            }
            qk7 qk72 = this.this$0;
            long j = qk72.j;
            if (j > 0) {
                qk72.e.a0(0, j);
                kg8.c("ExportVideoTask", 3, new a(this.this$0));
            }
            this.this$0.j = 0;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rk7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
