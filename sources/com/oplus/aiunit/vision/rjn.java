package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* compiled from: VideoTransformChannel.kt */
@SourceDebugExtension({"SMAP\nVideoTransformChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoTransformChannel.kt\ncom/oplus/gallery/abilities/transform/channel/video/VideoTransformChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
/* loaded from: classes6.dex */
public final class rjn implements uoa {

    /* renamed from: a  reason: collision with root package name */
    public final z1a f9513a;
    public final TransformMode b;
    public final LinkedHashMap c = new LinkedHashMap();
    public z9a d;
    public opm e;
    public ein f;
    public Job g;
    public ExecutorCoroutineDispatcher h;

    /* compiled from: VideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ rjn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rjn rjn) {
            super(0);
            this.this$0 = rjn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            rjn rjn = this.this$0;
            z9a z9a = rjn.d;
            if (z9a != null) {
                z9a.h8();
                z9a.close();
                rjn.d = null;
            }
        }
    }

    /* compiled from: VideoTransformChannel.kt */
    @DebugMetadata(c = "com.oplus.gallery.abilities.transform.channel.video.VideoTransformChannel$runOnMainThread$1", f = "VideoTransformChannel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes6.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$block.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: VideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDataSource: single video transform channel only accept single video.";
        }
    }

    /* compiled from: VideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDataSource: olive video exceeds specification, using OriginExportVideoEngine";
        }
    }

    /* compiled from: VideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDataSource: datasource empty.";
        }
    }

    /* compiled from: VideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ opm $callback;
        final /* synthetic */ rjn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(rjn rjn, opm opm) {
            super(0);
            this.this$0 = rjn;
            this.$callback = opm;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v4 */
        /* JADX WARNING: Code restructure failed: missing block: B:129:0x0203, code lost:
            if (r0 == null) goto L_0x0205;
         */
        /* JADX WARNING: Removed duplicated region for block: B:138:0x0259  */
        /* JADX WARNING: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:59:0x0136  */
        /* JADX WARNING: Removed duplicated region for block: B:69:0x0153  */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x016e  */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 660
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rjn.f.invoke():void");
        }
    }

    public rjn(Context context, z1a z1a, t5o t5o, TransformMode transformMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(t5o, "workerSession");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
        this.f9513a = z1a;
        this.b = transformMode;
    }

    public static Job f(ExecutorCoroutineDispatcher executorCoroutineDispatcher, Function0 function0) {
        if (executorCoroutineDispatcher != null) {
            return BuildersKt__Builders_commonKt.launch$default(y41.f12395a, executorCoroutineDispatcher, null, new djn(function0, null), 2, null);
        }
        function0.invoke();
        return null;
    }

    public static void g(Function0 function0) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new b(function0, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void a(opm opm) {
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = f(this.h, new f(this, opm));
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "targetPackageName");
        return false;
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final boolean c() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void cancel() {
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = null;
        opm opm = this.e;
        if (opm != null) {
            opm.b(true);
        }
        z9a z9a = this.d;
        if (z9a != null) {
            z9a.h8();
        }
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void d(HashMap hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "config");
        this.c.putAll(hashMap);
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void e(List<xx1> list) {
        ein ein;
        z9a z9a;
        Intrinsics.checkNotNullParameter(list, "infoList");
        if (list.size() > 2) {
            kg8.H("SingleVideoTransformChannel", 3, c.INSTANCE);
            return;
        }
        Object firstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) list);
        if (firstOrNull instanceof ein) {
            ein = (ein) firstOrNull;
        } else {
            ein = null;
        }
        if (ein == null) {
            kg8.H("SingleVideoTransformChannel", 3, e.INSTANCE);
            return;
        }
        this.f = ein;
        boolean areEqual = Intrinsics.areEqual(ein.i, Boolean.FALSE);
        Context context = ein.b;
        if (areEqual) {
            kg8.c("SingleVideoTransformChannel", 3, d.INSTANCE);
            z9a = new hke(context);
        } else {
            this.h = tfj.e(Dispatchers.INSTANCE);
            z9a = new aqc(context, this.f9513a, ein.h);
        }
        this.d = z9a;
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final TransformType getType() {
        return TransformType.VIDEO;
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void release() {
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = null;
        f(this.h, new a(this));
    }
}
