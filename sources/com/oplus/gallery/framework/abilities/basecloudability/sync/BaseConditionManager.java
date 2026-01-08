package com.oplus.gallery.framework.abilities.basecloudability.sync;

import android.app.job.JobScheduler;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.heytap.addon.app.OplusStatusBarManager;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.fo1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkl;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.oge;
import com.oplus.aiunit.vision.skh;
import com.oplus.aiunit.vision.smb;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.voe;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager;
import com.oplus.gallery.framework.abilities.basecloudability.sync.SyncConditionService;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseConditionManager.kt */
@SourceDebugExtension({"SMAP\nBaseConditionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseConditionManager.kt\ncom/oplus/gallery/framework/abilities/basecloudability/sync/BaseConditionManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,534:1\n1855#2,2:535\n1855#2,2:537\n*S KotlinDebug\n*F\n+ 1 BaseConditionManager.kt\ncom/oplus/gallery/framework/abilities/basecloudability/sync/BaseConditionManager\n*L\n241#1:535,2\n258#1:537,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class BaseConditionManager {
    public static final String[] u = {"com.heytap.browser"};
    public static final String[] v = {y11.f.b()};

    /* renamed from: a  reason: collision with root package name */
    public final Context f14070a;
    public volatile boolean b;
    public volatile Boolean c;
    public volatile Boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile Boolean h;
    public volatile Boolean i;
    public volatile TemperatureState k;
    public volatile a l;
    public volatile boolean j = true;
    public final LinkedHashSet m = new LinkedHashSet();
    public final Lazy n = LazyKt.lazy(k.INSTANCE);
    public final kkl o = new kkl(this, 3);
    public final fo1 p = new fo1(this);
    public final BaseConditionManager$receiver$1 q = new BaseConditionManager$receiver$1(this);
    public final b r = new b(this);
    public final Object s = new Object();
    public final Handler t = new Handler(de3.a("BaseConditionManagerHandlerThread").getLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.go1
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            Object obj;
            BaseConditionManager baseConditionManager = BaseConditionManager.this;
            Intrinsics.checkNotNullParameter(baseConditionManager, "this$0");
            Intrinsics.checkNotNullParameter(message, "it");
            if (message.what != 1) {
                return false;
            }
            Object obj2 = message.obj;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj2).booleanValue();
            synchronized (baseConditionManager.s) {
                if (booleanValue) {
                    if (!baseConditionManager.b) {
                        kg8.b("BaseConditionManager", 3, "[refreshAppState] ConditionManager release, no need to refreshAppState");
                        return true;
                    }
                }
                Unit unit = Unit.INSTANCE;
                kg8.b("BaseConditionManager", 3, "[refreshAppState]");
                long currentTimeMillis = System.currentTimeMillis();
                if (((Handler) baseConditionManager.n.getValue()).hasCallbacks(baseConditionManager.o)) {
                    ((Handler) baseConditionManager.n.getValue()).removeCallbacks(baseConditionManager.o);
                    Object obj3 = LongBgTaskQuotaManager.f13303a;
                    LongBgTaskQuotaManager.d(baseConditionManager.f14070a, "BaseConditionManager.refreshAppState post delayed");
                }
                boolean c2 = nt.c();
                boolean c3 = skh.c();
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                if (!c2 && c3) {
                    try {
                        Result.Companion companion = Result.Companion;
                        List<oge> a2 = new mge().a();
                        booleanRef.element = BaseConditionManager.a(a2);
                        booleanRef2.element = BaseConditionManager.b(a2);
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r13 = Result.m102exceptionOrNullimpl(obj);
                    if (r13 != null) {
                        kg8.l("BaseConditionManager", 3, "refreshAppState error:", r13);
                    }
                }
                if (!Intrinsics.areEqual(Boolean.valueOf(booleanRef.element), baseConditionManager.c)) {
                    baseConditionManager.c = Boolean.valueOf(booleanRef.element);
                    baseConditionManager.f(booleanRef.element);
                }
                if (!Intrinsics.areEqual(Boolean.valueOf(booleanRef2.element), baseConditionManager.d)) {
                    baseConditionManager.d = Boolean.valueOf(booleanRef2.element);
                    baseConditionManager.i();
                }
                if (!c2) {
                    Object obj4 = LongBgTaskQuotaManager.f13303a;
                    LongBgTaskQuotaManager.a(baseConditionManager.f14070a, "BaseConditionManager.refreshAppState post delayed");
                    ((Handler) baseConditionManager.n.getValue()).postDelayed(baseConditionManager.o, SDKConfig.CWR_TIME);
                }
                kg8.c("BaseConditionManager", 3, new ho1(c2, c3, booleanRef, booleanRef2, currentTimeMillis));
                return true;
            }
        }
    });

    /* compiled from: BaseConditionManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/basecloudability/sync/BaseConditionManager$TemperatureLimitPriority;", "", "maxTemperatureAllow", "", "minTemperatureRetry", "(Ljava/lang/String;IFF)V", "getMaxTemperatureAllow", "()F", "getMinTemperatureRetry", "HIGH", "LOW", "basecloudability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class TemperatureLimitPriority extends Enum<TemperatureLimitPriority> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TemperatureLimitPriority[] $VALUES;
        public static final TemperatureLimitPriority HIGH = new TemperatureLimitPriority("HIGH", 0, 45.0f, 41.0f);
        public static final TemperatureLimitPriority LOW = new TemperatureLimitPriority("LOW", 1, 43.0f, 41.0f);
        private final float maxTemperatureAllow;
        private final float minTemperatureRetry;

        private static final /* synthetic */ TemperatureLimitPriority[] $values() {
            return new TemperatureLimitPriority[]{HIGH, LOW};
        }

        static {
            TemperatureLimitPriority[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TemperatureLimitPriority(String str, int i, float f, float f2) {
            this.maxTemperatureAllow = f;
            this.minTemperatureRetry = f2;
        }

        public static EnumEntries<TemperatureLimitPriority> getEntries() {
            return $ENTRIES;
        }

        public static TemperatureLimitPriority valueOf(String str) {
            return (TemperatureLimitPriority) Enum.valueOf(TemperatureLimitPriority.class, str);
        }

        public static TemperatureLimitPriority[] values() {
            return (TemperatureLimitPriority[]) $VALUES.clone();
        }

        public final float getMaxTemperatureAllow() {
            return this.maxTemperatureAllow;
        }

        public final float getMinTemperatureRetry() {
            return this.minTemperatureRetry;
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/framework/abilities/basecloudability/sync/BaseConditionManager$TemperatureState;", "", "allow", "", "showTipsWhenNotAllow", "(Ljava/lang/String;IZZ)V", "getAllow", "()Z", "getShowTipsWhenNotAllow", "ALLOW", "NOT_ALLOW_AND_SHOW", "NOT_ALLOW_AND_HIDE", "basecloudability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @VisibleForTesting
    /* loaded from: classes9.dex */
    public static final class TemperatureState extends Enum<TemperatureState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TemperatureState[] $VALUES;
        private final boolean allow;
        private final boolean showTipsWhenNotAllow;
        public static final TemperatureState ALLOW = new TemperatureState("ALLOW", 0, true, true);
        public static final TemperatureState NOT_ALLOW_AND_SHOW = new TemperatureState("NOT_ALLOW_AND_SHOW", 1, false, true);
        public static final TemperatureState NOT_ALLOW_AND_HIDE = new TemperatureState("NOT_ALLOW_AND_HIDE", 2, false, false);

        private static final /* synthetic */ TemperatureState[] $values() {
            return new TemperatureState[]{ALLOW, NOT_ALLOW_AND_SHOW, NOT_ALLOW_AND_HIDE};
        }

        static {
            TemperatureState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TemperatureState(String str, int i, boolean z, boolean z2) {
            this.allow = z;
            this.showTipsWhenNotAllow = z2;
        }

        public static EnumEntries<TemperatureState> getEntries() {
            return $ENTRIES;
        }

        public static TemperatureState valueOf(String str) {
            return (TemperatureState) Enum.valueOf(TemperatureState.class, str);
        }

        public static TemperatureState[] values() {
            return (TemperatureState[]) $VALUES.clone();
        }

        public final boolean getAllow() {
            return this.allow;
        }

        public final boolean getShowTipsWhenNotAllow() {
            return this.showTipsWhenNotAllow;
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final TemperatureLimitPriority f14071a;
        public final boolean b;

        public a(TemperatureLimitPriority temperatureLimitPriority, boolean z) {
            Intrinsics.checkNotNullParameter(temperatureLimitPriority, IMediaFormat.KEY_PRIORITY);
            this.f14071a = temperatureLimitPriority;
            this.b = z;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14071a == (aVar = (a) obj).f14071a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (this.f14071a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TemperatureLimitConfig(priority=");
            sb.append(this.f14071a);
            sb.append(", showTipsWhenNotAllow=");
            return lg2.c(sb, this.b, ')');
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends smb {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseConditionManager f14072a;

        /* compiled from: BaseConditionManager.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager$activityLifecycleListener$1$onBackground$1", f = "BaseConditionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ BaseConditionManager this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseConditionManager baseConditionManager, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = baseConditionManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    BaseConditionManager baseConditionManager = this.this$0;
                    String[] strArr = BaseConditionManager.u;
                    baseConditionManager.d(2, false);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BaseConditionManager.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager$activityLifecycleListener$1$onForeground$1", f = "BaseConditionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0781b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ BaseConditionManager this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0781b(BaseConditionManager baseConditionManager, Continuation<? super C0781b> continuation) {
                super(2, continuation);
                this.this$0 = baseConditionManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0781b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    BaseConditionManager baseConditionManager = this.this$0;
                    String[] strArr = BaseConditionManager.u;
                    baseConditionManager.d(2, false);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0781b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public b(BaseConditionManager baseConditionManager) {
            this.f14072a = baseConditionManager;
        }

        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void g() {
            kg8.b("BaseConditionManager", 3, "onForeground");
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new C0781b(this.f14072a, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void h() {
            kg8.b("BaseConditionManager", 3, "onBackground");
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this.f14072a, null), 2, null);
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkExternalAppLimitSpeed] third party";
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ oge $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(oge oge) {
            super(0);
            this.$it = oge;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[checkExternalAppLimitSpeed] "), this.$it.b.packageName, " in LIMIT_SPEED_PACKAGE_LIST");
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkExternalAppStopSync] fullscreen third party";
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ oge $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(oge oge) {
            super(0);
            this.$it = oge;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[checkExternalAppStopSync] "), this.$it.b.packageName, " in STOP_SYNC_PACKAGE_LIST");
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $stateFlag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i) {
            super(0);
            this.$stateFlag = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkState] stateFlag: " + this.$stateFlag;
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $batteryLevel;
        final /* synthetic */ boolean $isCharging;
        final /* synthetic */ boolean $littleLowBatteryNotCharging;
        final /* synthetic */ boolean $lowBattery;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z, boolean z2, int i, boolean z3) {
            super(0);
            this.$lowBattery = z;
            this.$littleLowBatteryNotCharging = z2;
            this.$batteryLevel = i;
            this.$isCharging = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkState] lowBattery: " + this.$lowBattery + " littleLowBatteryNotCharging: " + this.$littleLowBatteryNotCharging + " batteryLevel: " + this.$batteryLevel + " isCharging: " + this.$isCharging;
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ TemperatureState $temperatureState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TemperatureState temperatureState) {
            super(0);
            this.$temperatureState = temperatureState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkState] temperatureState: " + this.$temperatureState;
        }
    }

    /* compiled from: BaseConditionManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager$checkState$4", f = "BaseConditionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseConditionManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(BaseConditionManager baseConditionManager, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = baseConditionManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.i();
                TemperatureState temperatureState = this.this$0.k;
                if (temperatureState == null || temperatureState.getAllow()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    Lazy<JobScheduler> lazy = SyncConditionService.c;
                    SyncConditionService.c.b(this.this$0.f14070a, false, 6);
                } else if (Intrinsics.areEqual(this.this$0.i, Boxing.boxBoolean(true)) || Intrinsics.areEqual(this.this$0.h, Boxing.boxBoolean(true))) {
                    Lazy<JobScheduler> lazy2 = SyncConditionService.c;
                    SyncConditionService.c.b(this.this$0.f14070a, true, 4);
                } else {
                    Lazy<JobScheduler> lazy3 = SyncConditionService.c;
                    SyncConditionService.c.a(this.this$0.f14070a);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseConditionManager.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Handler> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    public BaseConditionManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14070a = context;
    }

    public static boolean a(List list) {
        oge oge;
        Iterator it = list.iterator();
        do {
            boolean z = false;
            if (!it.hasNext()) {
                return false;
            }
            oge = (oge) it.next();
            ApplicationInfo applicationInfo = oge.b;
            Lazy lazy = voe.f11360a;
            Intrinsics.checkNotNullParameter(applicationInfo, "appInfo");
            if ((applicationInfo.flags & 1) == 0) {
                z = true;
            }
            if (z) {
                kg8.c("BaseConditionManager", 3, c.INSTANCE);
                return true;
            }
        } while (!ArraysKt.contains(u, oge.b.packageName));
        kg8.c("BaseConditionManager", 3, new d(oge));
        return true;
    }

    public static boolean b(List list) {
        oge oge;
        Iterator it = list.iterator();
        do {
            boolean z = false;
            if (!it.hasNext()) {
                return false;
            }
            oge = (oge) it.next();
            ApplicationInfo applicationInfo = oge.b;
            Lazy lazy = voe.f11360a;
            Intrinsics.checkNotNullParameter(applicationInfo, "appInfo");
            if ((applicationInfo.flags & 1) == 0) {
                z = true;
            }
            if (!z || !new OplusStatusBarManager().getTopIsFullscreen()) {
            } else {
                kg8.c("BaseConditionManager", 3, e.INSTANCE);
                return true;
            }
        } while (!ArraysKt.contains(v, oge.b.packageName));
        kg8.c("BaseConditionManager", 3, new f(oge));
        return true;
    }

    public final void c() {
        synchronized (this.s) {
            kg8.b("BaseConditionManager", 3, "[checkInit] initialized: " + this.b);
            if (!this.b) {
                k();
                g();
                this.b = true;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(int r11, boolean r12) {
        /*
        // Method dump skipped, instructions count: 228
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager.d(int, boolean):void");
    }

    public a e() {
        if (nt.c()) {
            return new a(TemperatureLimitPriority.HIGH, true);
        }
        return new a(TemperatureLimitPriority.LOW, false);
    }

    public abstract void f(boolean z);

    public final void g() {
        boolean z;
        this.e = NetworkMonitor.b();
        this.f = NetworkMonitor.d();
        PowerManager b2 = skh.b();
        if (b2 != null) {
            z = b2.isPowerSaveMode();
        } else {
            z = false;
        }
        this.g = z;
        j(false);
        StringBuilder sb = new StringBuilder("[initState] mobileDataEnable: ");
        sb.append(this.e);
        sb.append(" wifiDataEnable: ");
        sb.append(this.f);
        sb.append(" powerSaveEnable: ");
        al2.b(sb, this.g, "BaseConditionManager", 3);
    }

    public final boolean h() {
        synchronized (this.m) {
            if (!(!this.m.isEmpty())) {
                return false;
            }
            kg8.G(3, "BaseConditionManager", "isInDisallowSyncScene, disallowSyncSceneTags=" + this.m);
            return true;
        }
    }

    @WorkerThread
    public abstract void i();

    public final void j(boolean z) {
        u4c.a("[postRefreshAppState] checkInitialized:", z, "BaseConditionManager", 3);
        Handler handler = this.t;
        if (handler.hasMessages(1)) {
            handler.removeMessages(1);
        }
        handler.sendMessage(handler.obtainMessage(1, Boolean.valueOf(z)));
    }

    public final void k() {
        NetworkMonitor.a(this.p);
        nf2 nf2 = nf2.f7573a;
        IntentFilter intentFilter = new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED");
        nf2.getClass();
        Context context = this.f14070a;
        BaseConditionManager$receiver$1 baseConditionManager$receiver$1 = this.q;
        nf2.h(context, baseConditionManager$receiver$1, intentFilter);
        nf2.h(context, baseConditionManager$receiver$1, new IntentFilter("oplus.intent.action.camerastate"));
        nt ntVar = nt.f7752a;
        nt.a(this.r);
    }

    public final void l() {
        synchronized (this.s) {
            kg8.b("BaseConditionManager", 3, "[release] initialized: " + this.b);
            if (this.b) {
                synchronized (this) {
                    nf2 nf2 = nf2.f7573a;
                    Context context = this.f14070a;
                    BaseConditionManager$receiver$1 baseConditionManager$receiver$1 = this.q;
                    nf2.getClass();
                    nf2.i(context, baseConditionManager$receiver$1);
                    NetworkMonitor.f(this.p);
                    nt ntVar = nt.f7752a;
                    nt.d(this.r);
                }
                if (((Handler) this.n.getValue()).hasCallbacks(this.o)) {
                    ((Handler) this.n.getValue()).removeCallbacks(this.o);
                    Object obj = LongBgTaskQuotaManager.f13303a;
                    LongBgTaskQuotaManager.d(this.f14070a, "BaseConditionManager.release");
                }
                this.h = null;
                this.i = null;
                this.k = null;
                this.l = null;
                this.c = null;
                this.d = null;
                Lazy<JobScheduler> lazy = SyncConditionService.c;
                SyncConditionService.c.a(this.f14070a);
                this.b = false;
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
