package com.oplus.gallery.photo_page.viewmodel.dataloading;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.uij;
import com.oplus.aiunit.vision.xrd;
import com.oplus.gallery.foundation.gallerypaging.bean.LoadRequestState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DataLoadingDecider.kt */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f14565a;
    public final c b;
    public final e2 c;
    public final C0871a d = new C0871a(Lifecycle.Event.ON_ANY, DataLoadingMode.ForbiddenForever, IntRange.Companion.getEMPTY(), new b());

    /* compiled from: DataLoadingDecider.kt */
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.a$a  reason: collision with other inner class name */
    /* loaded from: classes7.dex */
    public static final class C0871a {

        /* renamed from: a  reason: collision with root package name */
        public Lifecycle.Event f14566a;
        public DataLoadingMode b;
        public IntRange d;
        public final b f;
        public int c = -1;
        public int e = 0;

        /* compiled from: DataLoadingDecider.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public /* synthetic */ class C0872a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14567a;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_ANY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Lifecycle.Event.ON_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f14567a = iArr;
            }
        }

        public C0871a(Lifecycle.Event event, DataLoadingMode dataLoadingMode, IntRange intRange, b bVar) {
            Intrinsics.checkNotNullParameter(event, "lifecycleEvent");
            Intrinsics.checkNotNullParameter(dataLoadingMode, "dataLoadingMode");
            Intrinsics.checkNotNullParameter(intRange, "dataRange");
            Intrinsics.checkNotNullParameter(bVar, "pendingLoadState");
            this.f14566a = event;
            this.b = dataLoadingMode;
            this.d = intRange;
            this.f = bVar;
        }

        public final String a() {
            return "lifecycle:" + this.f14566a + ",mode:" + this.b + ",focus:" + this.c + ",range:" + this.d + ",total:" + this.e + ",pending:" + this.f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0871a)) {
                return false;
            }
            C0871a aVar = (C0871a) obj;
            if (this.f14566a == aVar.f14566a && this.b == aVar.b && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d) && this.e == aVar.e && Intrinsics.areEqual(this.f, aVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int a2 = l65.a(this.c, (hashCode + (this.f14566a.hashCode() * 31)) * 31, 31);
            return this.f.hashCode() + l65.a(this.e, (this.d.hashCode() + a2) * 31, 31);
        }

        public final String toString() {
            return "DataLoadingState(lifecycleEvent=" + this.f14566a + ", dataLoadingMode=" + this.b + ", focus=" + this.c + ", dataRange=" + this.d + ", totalCount=" + this.e + ", pendingLoadState=" + this.f + ')';
        }
    }

    /* compiled from: DataLoadingDecider.kt */
    /* loaded from: classes7.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f14568a;
        public boolean b;
        public boolean c;

        public final String toString() {
            return "hasPendingCreateFocusHint : " + this.f14568a + " , hasPendingResumeFocusHint : " + this.b + " , hasPendingReload : " + this.c;
        }
    }

    /* compiled from: DataLoadingDecider.kt */
    /* loaded from: classes7.dex */
    public interface c {
    }

    /* compiled from: DataLoadingDecider.kt */
    /* loaded from: classes7.dex */
    public static abstract class d {

        /* compiled from: DataLoadingDecider.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0873a extends d {

            /* renamed from: a  reason: collision with root package name */
            public static final C0873a f14569a = new C0873a();

            @Override // com.oplus.gallery.photo_page.viewmodel.dataloading.a.d
            public final boolean a() {
                return true;
            }

            public final String toString() {
                return "CreateFocusHint";
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* loaded from: classes7.dex */
        public static final class b extends d {

            /* renamed from: a  reason: collision with root package name */
            public static final b f14570a = new b();

            @Override // com.oplus.gallery.photo_page.viewmodel.dataloading.a.d
            public final boolean a() {
                return false;
            }

            public final String toString() {
                return "Normal";
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* loaded from: classes7.dex */
        public static final class c extends d {

            /* renamed from: a  reason: collision with root package name */
            public static final c f14571a = new c();

            @Override // com.oplus.gallery.photo_page.viewmodel.dataloading.a.d
            public final boolean a() {
                return true;
            }

            public final String toString() {
                return "ResumeFocusHint";
            }
        }

        public abstract boolean a();
    }

    /* compiled from: DataLoadingDecider.kt */
    /* loaded from: classes7.dex */
    public static abstract class e {

        /* compiled from: DataLoadingDecider.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.a$e$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0874a extends e {

            /* renamed from: a  reason: collision with root package name */
            public final String f14572a;

            public C0874a(String str) {
                this.f14572a = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0874a) && Intrinsics.areEqual(this.f14572a, ((C0874a) obj).f14572a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                String str = this.f14572a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public final String toString() {
                return q15.a(new StringBuilder("ChainFromEvent(chainFrom="), this.f14572a, ')');
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* loaded from: classes7.dex */
        public static final class b extends e {

            /* renamed from: a  reason: collision with root package name */
            public static final b f14573a = new b();

            public final String toString() {
                return "CreateFocusHintEvent";
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* loaded from: classes7.dex */
        public static final class c extends e {

            /* renamed from: a  reason: collision with root package name */
            public final IntRange f14574a;
            public final int b;
            public final LoadRequestState c;

            public c(IntRange intRange, int i, LoadRequestState loadRequestState) {
                Intrinsics.checkNotNullParameter(intRange, "range");
                Intrinsics.checkNotNullParameter(loadRequestState, "loadRequestState");
                this.f14574a = intRange;
                this.b = i;
                this.c = loadRequestState;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                if (Intrinsics.areEqual(this.f14574a, cVar.f14574a) && this.b == cVar.b && Intrinsics.areEqual(this.c, cVar.c)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.c.hashCode() + l65.a(this.b, this.f14574a.hashCode() * 31, 31);
            }

            public final String toString() {
                return "DataArrivedEvent(range=" + this.f14574a + ", totalCount=" + this.b + ", loadRequestState=" + this.c + ')';
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* loaded from: classes7.dex */
        public static final class d extends e {

            /* renamed from: a  reason: collision with root package name */
            public final DataLoadingMode f14575a;

            public d(DataLoadingMode dataLoadingMode) {
                Intrinsics.checkNotNullParameter(dataLoadingMode, RequestParamConstant.RSP_KEY_MODE);
                this.f14575a = dataLoadingMode;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof d) && this.f14575a == ((d) obj).f14575a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f14575a.hashCode();
            }

            public final String toString() {
                return "DataLoadingModeEvent(mode=" + this.f14575a + ')';
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.a$e$e  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0875e extends e {

            /* renamed from: a  reason: collision with root package name */
            public static final C0875e f14576a = new C0875e();

            public final String toString() {
                return "DataSourceDirtyEvent";
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* loaded from: classes7.dex */
        public static final class f extends e {

            /* renamed from: a  reason: collision with root package name */
            public final int f14577a;

            public f(int i) {
                this.f14577a = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof f) && this.f14577a == ((f) obj).f14577a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f14577a);
            }

            public final String toString() {
                return kj1.a(new StringBuilder("FocusChangeEvent(focus="), this.f14577a, ')');
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* loaded from: classes7.dex */
        public static final class g extends e {

            /* renamed from: a  reason: collision with root package name */
            public final Lifecycle.Event f14578a;

            public g(Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
                this.f14578a = event;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof g) && this.f14578a == ((g) obj).f14578a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f14578a.hashCode();
            }

            public final String toString() {
                return "LifecycleEvent(event=" + this.f14578a + ')';
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* loaded from: classes7.dex */
        public static final class h extends e {

            /* renamed from: a  reason: collision with root package name */
            public final d f14579a;

            public h(d dVar) {
                Intrinsics.checkNotNullParameter(dVar, "reloadType");
                this.f14579a = dVar;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof h) && Intrinsics.areEqual(this.f14579a, ((h) obj).f14579a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f14579a.hashCode();
            }

            public final String toString() {
                return "LoadDataEvent(reloadType=" + this.f14579a + ')';
            }
        }

        /* compiled from: DataLoadingDecider.kt */
        /* loaded from: classes7.dex */
        public static final class i extends e {

            /* renamed from: a  reason: collision with root package name */
            public static final i f14580a = new i();

            public final String toString() {
                return "ResumeFocusHintEvent";
            }
        }
    }

    /* compiled from: DataLoadingDecider.kt */
    /* loaded from: classes7.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ e $stateEvent;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(a aVar, e eVar) {
            super(0);
            this.this$0 = aVar;
            this.$stateEvent = eVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:49:0x0105  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x0107  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x0117  */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x0119  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 561
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.dataloading.a.f.invoke():void");
        }
    }

    public a(CoroutineScope coroutineScope, xrd xrd) {
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        this.f14565a = coroutineScope;
        this.b = xrd;
        this.c = new e2(coroutineScope, new uij(this, 3));
    }

    public static void b(String str, Function0 function0) {
        qi8.b("DataLoadingDecider." + str, function0);
    }

    public final void a(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "stateEvent");
        b("notifyEvent." + eVar, new f(this, eVar));
    }
}
