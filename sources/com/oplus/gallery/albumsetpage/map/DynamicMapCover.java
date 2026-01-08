package com.oplus.gallery.albumsetpage.map;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.hz5;
import com.oplus.aiunit.vision.jz5;
import com.oplus.aiunit.vision.k3a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.lz5;
import com.oplus.aiunit.vision.mz5;
import com.oplus.aiunit.vision.nz5;
import com.oplus.aiunit.vision.oz5;
import com.oplus.aiunit.vision.pz5;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.rz5;
import com.oplus.aiunit.vision.sz5;
import com.oplus.aiunit.vision.tol;
import com.oplus.aiunit.vision.tz5;
import com.oplus.aiunit.vision.z7c;
import com.oplus.aiunit.vision.zm2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DynamicMapCover.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/map/DynamicMapCover;", "Landroidx/lifecycle/LifecycleEventObserver;", com.baidu.mapauto.auth.net.a.b, "b", "DynamicCoverState", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDynamicMapCover.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicMapCover.kt\ncom/oplus/gallery/albumsetpage/map/DynamicMapCover\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,439:1\n1855#2,2:440\n*S KotlinDebug\n*F\n+ 1 DynamicMapCover.kt\ncom/oplus/gallery/albumsetpage/map/DynamicMapCover\n*L\n329#1:440,2\n*E\n"})
/* loaded from: classes8.dex */
public final class DynamicMapCover implements LifecycleEventObserver {
    public static final boolean p = !tol.d;

    /* renamed from: a  reason: collision with root package name */
    public final Lifecycle f13353a;
    public Activity b;
    public volatile k3a h;
    public boolean j;
    public boolean k;
    public volatile boolean l;
    public final ArrayList m;
    public ViewGroup n;
    public final Lazy c = LazyKt.lazy(jz5.INSTANCE);
    public final Lazy d = LazyKt.lazy(lz5.INSTANCE);
    public final Lazy e = LazyKt.lazy(nz5.INSTANCE);
    public final Lazy f = LazyKt.lazy(mz5.INSTANCE);
    public volatile DynamicCoverState g = DynamicCoverState.STATE_DEFAULT;
    public Handler i = new Handler(Looper.getMainLooper(), new hz5(this, 0));
    public final b o = new b(this);

    /* compiled from: DynamicMapCover.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/map/DynamicMapCover$DynamicCoverState;", "", "(Ljava/lang/String;I)V", "STATE_DEFAULT", "STATE_INIT", "STATE_COVER_LOADDING", "STATE_COVER_LOAD_SUC", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class DynamicCoverState extends Enum<DynamicCoverState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DynamicCoverState[] $VALUES;
        public static final DynamicCoverState STATE_DEFAULT = new DynamicCoverState("STATE_DEFAULT", 0);
        public static final DynamicCoverState STATE_INIT = new DynamicCoverState("STATE_INIT", 1);
        public static final DynamicCoverState STATE_COVER_LOADDING = new DynamicCoverState("STATE_COVER_LOADDING", 2);
        public static final DynamicCoverState STATE_COVER_LOAD_SUC = new DynamicCoverState("STATE_COVER_LOAD_SUC", 3);

        private static final /* synthetic */ DynamicCoverState[] $values() {
            return new DynamicCoverState[]{STATE_DEFAULT, STATE_INIT, STATE_COVER_LOADDING, STATE_COVER_LOAD_SUC};
        }

        static {
            DynamicCoverState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private DynamicCoverState(String str, int i) {
        }

        public static EnumEntries<DynamicCoverState> getEntries() {
            return $ENTRIES;
        }

        public static DynamicCoverState valueOf(String str) {
            return (DynamicCoverState) Enum.valueOf(DynamicCoverState.class, str);
        }

        public static DynamicCoverState[] values() {
            return (DynamicCoverState[]) $VALUES.clone();
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(LatLng latLng, Bitmap bitmap);
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final LatLng f13354a = null;
        public final boolean b = false;
        public final boolean c = true;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f13354a, bVar.f13354a) && this.b == bVar.b && this.c == bVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            LatLng latLng = this.f13354a;
            if (latLng == null) {
                i = 0;
            } else {
                i = latLng.hashCode();
            }
            return Boolean.hashCode(this.c) + rd5.a(this.b, i * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DynamicBitmapRequest(latLng=");
            sb.append(this.f13354a);
            sb.append(", onlyFromCache=");
            sb.append(this.b);
            sb.append(", dynamic=");
            return lg2.c(sb, this.c, ')');
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13355a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13355a = iArr;
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $coarseGranted;
        final /* synthetic */ boolean $fineGranted;
        final /* synthetic */ boolean $locationEnabled;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, boolean z2, boolean z3) {
            super(0);
            this.$fineGranted = z;
            this.$coarseGranted = z2;
            this.$locationEnabled = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkPermissionGranted, fineGranted:" + this.$fineGranted + ", coarseGranted:" + this.$coarseGranted + ", locationEnabled:" + this.$locationEnabled;
        }
    }

    /* compiled from: DynamicMapCover.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.map.DynamicMapCover", f = "DynamicMapCover.kt", i = {0, 0, 1}, l = {256, 258}, m = "initSdkAndTriggerCoverLoad", n = {"this", "it", "this"}, s = {"L$0", "L$1", "L$0"})
    /* loaded from: classes8.dex */
    public static final class e extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DynamicMapCover this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(DynamicMapCover dynamicMapCover, Continuation<? super e> continuation) {
            super(continuation);
            this.this$0 = dynamicMapCover;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.e(false, this);
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initSdkAndTriggerCoverLoad, cannot init map sdk";
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $granted;
        final /* synthetic */ boolean $needTriggerCoverLoad;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, boolean z2) {
            super(0);
            this.$granted = z;
            this.$needTriggerCoverLoad = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initSdkAndTriggerCoverLoad, don't load cover, granted: " + this.$granted + ", needTriggerCoverLoad: " + this.$needTriggerCoverLoad;
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initSdkAndTriggerCoverLoad, init map view after a delay";
        }
    }

    /* compiled from: DynamicMapCover.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.map.DynamicMapCover$initSdkAndTriggerCoverLoad$3$3", f = "DynamicMapCover.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ViewGroup $it;
        int label;
        final /* synthetic */ DynamicMapCover this$0;

        /* compiled from: DynamicMapCover.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ ViewGroup $it;
            final /* synthetic */ DynamicMapCover this$0;

            /* compiled from: DynamicMapCover.kt */
            /* renamed from: com.oplus.gallery.albumsetpage.map.DynamicMapCover$i$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0625a extends Lambda implements Function0<String> {
                public static final C0625a INSTANCE = new C0625a();

                public C0625a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "initSdkAndTriggerCoverLoad isPaused, return";
                }
            }

            /* compiled from: DynamicMapCover.kt */
            /* loaded from: classes8.dex */
            public static final class b extends Lambda implements Function0<String> {
                public static final b INSTANCE = new b();

                public b() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "initSdkAndTriggerCoverLoad in aninmate, return";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(DynamicMapCover dynamicMapCover, ViewGroup viewGroup) {
                super(0);
                this.this$0 = dynamicMapCover;
                this.$it = viewGroup;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                if (this.this$0.l) {
                    kg8.H("DynamicMapCover", 3, C0625a.INSTANCE);
                    return;
                }
                k3a k3a = this.this$0.h;
                if ((k3a != null ? k3a.a() : null) == AnimateStatus.ANIMATE) {
                    kg8.H("DynamicMapCover", 3, b.INSTANCE);
                    return;
                }
                z7c d = this.this$0.d();
                ViewGroup viewGroup = this.$it;
                DynamicMapCover dynamicMapCover = this.this$0;
                d.b(viewGroup, dynamicMapCover.o, LifecycleKt.getCoroutineScope(dynamicMapCover.f13353a));
                this.this$0.g = DynamicCoverState.STATE_INIT;
                DynamicMapCover dynamicMapCover2 = this.this$0;
                DynamicCoverState dynamicCoverState = dynamicMapCover2.g;
                DynamicCoverState dynamicCoverState2 = DynamicCoverState.STATE_COVER_LOADDING;
                if (dynamicCoverState == dynamicCoverState2) {
                    kg8.H("DynamicMapCover", 3, rz5.INSTANCE);
                } else if (dynamicMapCover2.g == DynamicCoverState.STATE_COVER_LOAD_SUC) {
                    kg8.c("DynamicMapCover", 3, sz5.INSTANCE);
                } else {
                    kg8.c("DynamicMapCover", 3, tz5.INSTANCE);
                    dynamicMapCover2.g = dynamicCoverState2;
                    z7c d2 = dynamicMapCover2.d();
                    IMapAbility iMapAbility = d2.f12872a;
                    if (iMapAbility != null) {
                        IMapAbility.c.a(iMapAbility, d2.b, true, null, 4);
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(DynamicMapCover dynamicMapCover, ViewGroup viewGroup, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = dynamicMapCover;
            this.$it = viewGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DynamicMapCover dynamicMapCover = this.this$0;
                Activity activity = dynamicMapCover.b;
                if (activity == null) {
                    return null;
                }
                zm2.a(activity, 0, new a(dynamicMapCover, this.$it), 6);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initSdkAndTriggerCoverLoad, mapContainer is null";
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;
        final /* synthetic */ DynamicMapCover this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, DynamicMapCover dynamicMapCover) {
            super(0);
            this.$entrance = str;
            this.this$0 = dynamicMapCover;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy " + this.$entrance + " this " + this.this$0 + ", isOnDestroyCalled " + this.this$0.j + ", DynamicMapCover " + this.this$0;
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ DynamicMapCover this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(DynamicMapCover dynamicMapCover) {
            super(0);
            this.this$0 = dynamicMapCover;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processOnPause this " + this.this$0 + ", isOnResumeCalled:" + this.this$0.k + ", isOnPauseCalled:" + this.this$0.l;
        }
    }

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ DynamicMapCover this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(DynamicMapCover dynamicMapCover) {
            super(0);
            this.this$0 = dynamicMapCover;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processOnResume this " + this.this$0 + ", isOnResumeCalled:" + this.this$0.k + ", isOnPauseCalled:" + this.this$0.l;
        }
    }

    public DynamicMapCover(FragmentActivity fragmentActivity, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f13353a = lifecycle;
        this.b = fragmentActivity;
        lifecycle.addObserver(this);
        Lifecycle.Event.Companion companion = Lifecycle.Event.Companion;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a());
        this.m = arrayList;
    }

    public final boolean b() {
        boolean z;
        boolean z2;
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            z = true;
        } else {
            z = false;
        }
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        if (ContextCompat.checkSelfPermission(context2, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean isLocationEnabled = ((LocationManager) this.f.getValue()).isLocationEnabled();
        kg8.c("DynamicMapCover", 3, new d(z, z2, isLocationEnabled));
        if ((z || z2) && isLocationEnabled) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final z7c d() {
        return (z7c) this.e.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x010e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x013a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(boolean r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
        // Method dump skipped, instructions count: 322
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.map.DynamicMapCover.e(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "entrance");
        kg8.c("DynamicMapCover", 3, new k(str, this));
        if (!this.j) {
            this.j = true;
            kg8.c("DynamicMapCover", 3, new oz5(this));
            d().c();
            this.m.clear();
            this.n = null;
            this.h = null;
            this.f13353a.removeObserver(this);
            kg8.c("DynamicMapCover", 3, pz5.INSTANCE);
            Handler handler = this.i;
            if (handler != null) {
                handler.removeMessages(1);
            }
            this.i = null;
            this.b = null;
        }
    }

    public final void g() {
        kg8.c("DynamicMapCover", 3, new l(this));
        if (!this.l) {
            this.l = true;
            d().d();
            if (((Boolean) this.d.getValue()).booleanValue() && this.g == DynamicCoverState.STATE_COVER_LOADDING) {
                this.g = DynamicCoverState.STATE_INIT;
            }
        }
        this.k = false;
    }

    public final void h() {
        kg8.c("DynamicMapCover", 3, new m(this));
        if (!this.k) {
            this.k = true;
            d().e();
        }
        this.l = false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        int i2 = c.f13355a[event.ordinal()];
        if (i2 == 1) {
            h();
        } else if (i2 == 2) {
            h();
        } else if (i2 == 3) {
            g();
        } else if (i2 == 4) {
            g();
        } else if (i2 == 5) {
            f("onStateChange onDestroy");
        }
    }
}
