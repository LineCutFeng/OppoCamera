package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: OutputVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.output.OutputVM$collectDataForSlowMotion$1", f = "OutputVM.kt", i = {0, 0, 1}, l = {945, 957}, m = "invokeSuspend", n = {"newSlowMotionResult", "startTime", "startTime"}, s = {"L$2", "J$0", "J$0"})
/* loaded from: classes10.dex */
public final class kme extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ t6e $oliveVideoRecord;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ gme this$0;

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "collectDataForSlowMotion slow motion failed, return";
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needGetHighResult;
        final /* synthetic */ ryk $slowMotionResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, ryk ryk) {
            super(0);
            this.$needGetHighResult = z;
            this.$slowMotionResult = ryk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "collectDataForSlowMotion needGetHighResult=" + this.$needGetHighResult + " slowMotionResult=" + this.$slowMotionResult;
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class c<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref.ObjectRef<ryk> f6384a;
        public final /* synthetic */ ryk b;

        public c(Ref.ObjectRef<ryk> objectRef, ryk ryk) {
            this.f6384a = objectRef;
            this.b = ryk;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            T t = (T) ((ryk) obj);
            if (t == null) {
                t = (T) this.b;
            }
            this.f6384a.element = t;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needReapplyEffect;
        final /* synthetic */ String $newVideoHighPath;
        final /* synthetic */ t6e $oliveVideoRecord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, t6e t6e, String str) {
            super(0);
            this.$needReapplyEffect = z;
            this.$oliveVideoRecord = t6e;
            this.$newVideoHighPath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("collectDataForSlowMotion needReapplyEffect=");
            sb.append(this.$needReapplyEffect);
            sb.append(" cur=");
            sb.append(this.$oliveVideoRecord.u);
            sb.append(" high=");
            return q15.a(sb, this.$newVideoHighPath, ' ');
        }
    }

    /* compiled from: OutputVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("collectDataForSlowMotion costTime=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kme(gme gme, t6e t6e, Continuation<? super kme> continuation) {
        super(2, continuation);
        this.this$0 = gme;
        this.$oliveVideoRecord = t6e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kme(this.this$0, this.$oliveVideoRecord, continuation);
    }

    /* JADX WARN: Type inference failed for: r2v16, types: [T, com.oplus.aiunit.vision.ryk] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e0  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r43) {
        /*
        // Method dump skipped, instructions count: 430
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kme.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kme) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
