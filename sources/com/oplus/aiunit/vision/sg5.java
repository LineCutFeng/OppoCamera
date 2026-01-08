package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DetectingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.detect.DetectingVM$detectFaceByIpuBeauty$1", f = "DetectingVM.kt", i = {}, l = {467}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class sg5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;
    final /* synthetic */ Ref.LongRef $startTime;
    int label;
    final /* synthetic */ vg5 this$0;

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Ref.LongRef $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, Ref.LongRef longRef) {
            super(0);
            this.$bitmap = bitmap;
            this.$startTime = longRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[detectFaceByIpuBeauty], getDefaultBitmap passedBitmap wh=");
            zgl.a(this.$bitmap, sb, FileHighlighter.PARAMS_DIVIDER);
            rpb.a(this.$bitmap, sb, ", cost time= ");
            long j = this.$startTime.element;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ m9b $data;
        final /* synthetic */ Ref.LongRef $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(m9b m9b, Ref.LongRef longRef) {
            super(0);
            this.$data = m9b;
            this.$startTime = longRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[detectFaceByIpuBeauty], parseExtBeautyInfo data=");
            sb.append(this.$data);
            sb.append(", cost time= ");
            long j = this.$startTime.element;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasFace;
        final /* synthetic */ Ref.LongRef $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, Ref.LongRef longRef) {
            super(0);
            this.$hasFace = z;
            this.$startTime = longRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[detectFaceByIpuBeauty], detectFace hasFace= ");
            sb.append(this.$hasFace);
            sb.append(" , cost time= ");
            long j = this.$startTime.element;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sg5(vg5 vg5, Ref.LongRef longRef, Function1<? super Boolean, Unit> function1, Continuation<? super sg5> continuation) {
        super(2, continuation);
        this.this$0 = vg5;
        this.$startTime = longRef;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sg5(this.this$0, this.$startTime, this.$callback, continuation);
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for r13v8, resolved type: com.oplus.aiunit.vision.a0k */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, com.oplus.gallery.framework.abilities.editing.sink.IAvSink, com.oplus.gallery.framework.abilities.editing.sink.a] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
        // Method dump skipped, instructions count: 243
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sg5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((sg5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
