package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.uij;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: PhotoFrequencyCalculator.kt */
/* loaded from: classes7.dex */
public final class e2 {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f14582a;
    public final a b;
    public final MutableSharedFlow<a.d> c = SharedFlowKt.MutableSharedFlow$default(1, 1, null, 4, null);
    public long d = 350;
    public b e = b.ALLOW_FREQUENCY;
    public Job f;

    /* compiled from: PhotoFrequencyCalculator.kt */
    /* loaded from: classes7.dex */
    public interface a {
    }

    /* compiled from: PhotoFrequencyCalculator.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes7.dex */
    public static final class b extends Enum<b> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ALLOW_FREQUENCY = new b("ALLOW_FREQUENCY", 0);
        public static final b FORBID_FREQUENCY_BY_TIME = new b("FORBID_FREQUENCY_BY_TIME", 1);
        public static final b FORBID_FREQUENCY_FOREVER = new b("FORBID_FREQUENCY_FOREVER", 2);

        private static final /* synthetic */ b[] $values() {
            return new b[]{ALLOW_FREQUENCY, FORBID_FREQUENCY_BY_TIME, FORBID_FREQUENCY_FOREVER};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoFrequencyCalculator.kt */
    /* loaded from: classes7.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14583a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.FORBID_FREQUENCY_BY_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.FORBID_FREQUENCY_FOREVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14583a = iArr;
        }
    }

    /* compiled from: PhotoFrequencyCalculator.kt */
    /* loaded from: classes7.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ a.e $stateEvent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a.e eVar) {
            super(0);
            this.$stateEvent = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyStateEvent]  stateEvent:" + this.$stateEvent;
        }
    }

    /* compiled from: PhotoFrequencyCalculator.kt */
    /* loaded from: classes7.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $frequencyTime;
        final /* synthetic */ b $newFrequencyState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(b bVar, long j) {
            super(0);
            this.$newFrequencyState = bVar;
            this.$frequencyTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateStateByChainFrom] FrequencyState: " + this.$newFrequencyState + " frequencyTime：" + this.$frequencyTime;
        }
    }

    /* compiled from: PhotoFrequencyCalculator.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoFrequencyCalculator$realChangeFrequencyState$2", f = "PhotoFrequencyCalculator.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $frequencyTime;
        int label;
        final /* synthetic */ e2 this$0;

        /* compiled from: PhotoFrequencyCalculator.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ e2 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(e2 e2Var) {
                super(0);
                this.this$0 = e2Var;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateStateByChainFrom] changeFrequencyStateByJob: " + this.this$0.e;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j, e2 e2Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$frequencyTime = j;
            this.this$0 = e2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$frequencyTime, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$frequencyTime;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e2 e2Var = this.this$0;
            e2Var.e = b.ALLOW_FREQUENCY;
            kg8.x("FrequencyCalculator", 3, new a(e2Var));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public e2(CoroutineScope coroutineScope, uij uij) {
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        this.f14582a = coroutineScope;
        this.b = uij;
        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new h2(this, null), 3, null);
    }

    public final void a(a.e eVar) {
        long j;
        Intrinsics.checkNotNullParameter(eVar, "stateEvent");
        kg8.x("FrequencyCalculator", 3, new d(eVar));
        kg8.x("FrequencyCalculator", 3, new k2(eVar));
        if (eVar instanceof a.e.C0874a) {
            a.e.C0874a aVar = (a.e.C0874a) eVar;
            kg8.x("FrequencyCalculator", 3, new f2(aVar));
            if (Intrinsics.areEqual(aVar.f14572a, "camera")) {
                b(b.FORBID_FREQUENCY_FOREVER, Long.MAX_VALUE);
            } else {
                b(b.FORBID_FREQUENCY_BY_TIME, 5000);
            }
        }
        boolean z = eVar instanceof a.e.h;
        if (z) {
            if (((a.e.h) eVar).f14579a.a() || this.e != b.ALLOW_FREQUENCY) {
                j = 0;
            } else {
                j = 350;
            }
            this.d = j;
        }
        kg8.x("FrequencyCalculator", 3, new j2(eVar, this));
        if (z) {
            a.d dVar = ((a.e.h) eVar).f14579a;
            kg8.x("FrequencyCalculator", 3, new g2(dVar));
            a aVar2 = this.b;
            if (aVar2 != null) {
                ((uij) aVar2).a(dVar);
            }
        }
    }

    public final void b(b bVar, long j) {
        Job job;
        kg8.x("FrequencyCalculator", 3, new e(bVar, j));
        this.e = bVar;
        int i = c.f14583a[bVar.ordinal()];
        if (i == 1) {
            Job job2 = this.f;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.f = BuildersKt__Builders_commonKt.launch$default(this.f14582a, null, null, new f(j, this, null), 3, null);
        } else if (i == 2 && (job = this.f) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }
}
