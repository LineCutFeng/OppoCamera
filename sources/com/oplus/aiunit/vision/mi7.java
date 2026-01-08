package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExportOliveTask.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.ExportOliveTask$compileCompleted$1", f = "ExportOliveTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class mi7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isCanceled;
    final /* synthetic */ List<o7h> $itemInfoList;
    final /* synthetic */ IHdrMetadataPack $metadata;
    int label;
    final /* synthetic */ pi7 this$0;

    /* compiled from: ExportOliveTask.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ pi7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(pi7 pi7) {
            super(0);
            this.this$0 = pi7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            pi7.g(this.this$0);
        }
    }

    /* compiled from: ExportOliveTask.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ pi7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(pi7 pi7) {
            super(0);
            this.this$0 = pi7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            pi7.g(this.this$0);
        }
    }

    /* compiled from: ExportOliveTask.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ pi7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(pi7 pi7) {
            super(0);
            this.this$0 = pi7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.j);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mi7(pi7 pi7, boolean z, List<o7h> list, IHdrMetadataPack iHdrMetadataPack, Continuation<? super mi7> continuation) {
        super(2, continuation);
        this.this$0 = pi7;
        this.$isCanceled = z;
        this.$itemInfoList = list;
        this.$metadata = iHdrMetadataPack;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mi7(this.this$0, this.$isCanceled, this.$itemInfoList, this.$metadata, continuation);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0110  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
        // Method dump skipped, instructions count: 437
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mi7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((mi7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
