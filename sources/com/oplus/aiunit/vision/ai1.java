package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvSinkManager.kt */
/* loaded from: classes9.dex */
public final class ai1 {

    /* renamed from: a  reason: collision with root package name */
    public final c3b f1938a;
    public final ozj b;
    public final IAvSink c;
    public IAvSink e;
    public Function2<? super Integer, ? super String, Unit> d = l.INSTANCE;
    public final Lazy f = LazyKt.lazy(e.INSTANCE);
    public final Lazy g = LazyKt.lazy(d.INSTANCE);
    public final Lazy h = LazyKt.lazy(b.INSTANCE);
    public final Lazy i = LazyKt.lazy(new c(this));

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1939a;

        static {
            int[] iArr = new int[IAvSink.AvSinkType.values().length];
            try {
                iArr[IAvSink.AvSinkType.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAvSink.AvSinkType.OUTPUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IAvSink.AvSinkType.BITMAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IAvSink.AvSinkType.EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1939a = iArr;
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ConcurrentHashMap<String, IAvSink>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, IAvSink> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ConcurrentHashMap<String, IAvSink>> {
        final /* synthetic */ ai1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ai1 ai1) {
            super(0);
            this.this$0 = ai1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, IAvSink> invoke() {
            ConcurrentHashMap<String, IAvSink> concurrentHashMap = new ConcurrentHashMap<>();
            ai1 ai1 = this.this$0;
            concurrentHashMap.put(ai1.c.b(), ai1.c);
            return concurrentHashMap;
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<ConcurrentHashMap<String, IAvSink>> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, IAvSink> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<ConcurrentHashMap<String, IAvSink>> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, IAvSink> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $asDefaultSink;
        final /* synthetic */ IAvSink $sink;
        final /* synthetic */ IAvSink.AvSinkType $sinkType;
        final /* synthetic */ ai1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ai1 ai1, boolean z, IAvSink.AvSinkType avSinkType, IAvSink iAvSink) {
            super(0);
            this.this$0 = ai1;
            this.$asDefaultSink = z;
            this.$sinkType = avSinkType;
            this.$sink = iAvSink;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addSink], sessionName = " + this.this$0.b.f8285a + ", asDefaultSink = " + this.$asDefaultSink + ", sinkType = " + this.$sinkType + " sink = " + this.$sink;
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ IAvSink $sink;
        final /* synthetic */ IAvSink.AvSinkType $sinkType;
        final /* synthetic */ ai1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ai1 ai1, IAvSink.AvSinkType avSinkType, IAvSink iAvSink) {
            super(0);
            this.this$0 = ai1;
            this.$sinkType = avSinkType;
            this.$sink = iAvSink;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeSink], sessionName = " + this.this$0.b.f8285a + ", sinkType = " + this.$sinkType + " sink = " + this.$sink;
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function1<Map.Entry<String, IAvSink>, Boolean> {
        final /* synthetic */ IAvSink $sink;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(IAvSink iAvSink) {
            super(1);
            this.$sink = iAvSink;
        }

        public final Boolean invoke(Map.Entry<String, IAvSink> entry) {
            Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
            return Boolean.valueOf(entry.getValue() == this.$sink);
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function1<Map.Entry<String, IAvSink>, Boolean> {
        final /* synthetic */ IAvSink $sink;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(IAvSink iAvSink) {
            super(1);
            this.$sink = iAvSink;
        }

        public final Boolean invoke(Map.Entry<String, IAvSink> entry) {
            Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
            return Boolean.valueOf(entry.getValue() == this.$sink);
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function1<Map.Entry<String, IAvSink>, Boolean> {
        final /* synthetic */ IAvSink $sink;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(IAvSink iAvSink) {
            super(1);
            this.$sink = iAvSink;
        }

        public final Boolean invoke(Map.Entry<String, IAvSink> entry) {
            Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
            return Boolean.valueOf(entry.getValue() == this.$sink);
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function1<Map.Entry<String, IAvSink>, Boolean> {
        final /* synthetic */ IAvSink $sink;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(IAvSink iAvSink) {
            super(1);
            this.$sink = iAvSink;
        }

        public final Boolean invoke(Map.Entry<String, IAvSink> entry) {
            Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
            return Boolean.valueOf(entry.getValue() == this.$sink);
        }
    }

    /* compiled from: AvSinkManager.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function2<Integer, String, Unit> {
        public static final l INSTANCE = new l();

        public l() {
            super(2);
        }

        public final void invoke(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }
    }

    public ai1(c3b c3b, ozj ozj) {
        Intrinsics.checkNotNullParameter(c3b, "requestCodeIdGenerator");
        Intrinsics.checkNotNullParameter(ozj, "sessionConfig");
        this.f1938a = c3b;
        this.b = ozj;
        IAvSink iAvSink = ozj.e.c;
        this.c = iAvSink;
        this.e = iAvSink;
    }

    public final int a(IAvSink.AvSinkType avSinkType, IAvSink iAvSink, boolean z) {
        Intrinsics.checkNotNullParameter(avSinkType, "sinkType");
        Intrinsics.checkNotNullParameter(iAvSink, "sink");
        return c(avSinkType, true, iAvSink, z);
    }

    public final int b(IAvSink.AvSinkType avSinkType, IAvSink iAvSink) {
        Intrinsics.checkNotNullParameter(avSinkType, "sinkType");
        Intrinsics.checkNotNullParameter(iAvSink, "sink");
        return c(avSinkType, false, iAvSink, true);
    }

    public final int c(IAvSink.AvSinkType avSinkType, boolean z, IAvSink iAvSink, boolean z2) {
        int intValue = this.f1938a.a().intValue();
        String b2 = iAvSink.b();
        f96.a(kg8.f6299a, "AvSinkManager", new f(this, z, avSinkType, iAvSink));
        int i2 = a.f1939a[avSinkType.ordinal()];
        if (i2 == 1) {
            Lazy lazy = this.f;
            if (!((ConcurrentHashMap) lazy.getValue()).containsKey(b2)) {
                ((ConcurrentHashMap) lazy.getValue()).put(b2, iAvSink);
            }
        } else if (i2 == 2) {
            Lazy lazy2 = this.g;
            if (!((ConcurrentHashMap) lazy2.getValue()).containsKey(b2)) {
                ((ConcurrentHashMap) lazy2.getValue()).put(b2, iAvSink);
            }
        } else if (i2 == 3) {
            Lazy lazy3 = this.h;
            if (!((ConcurrentHashMap) lazy3.getValue()).containsKey(b2)) {
                ((ConcurrentHashMap) lazy3.getValue()).put(b2, iAvSink);
            }
        } else if (i2 == 4) {
            Lazy lazy4 = this.i;
            if (!((ConcurrentHashMap) lazy4.getValue()).containsKey(b2)) {
                ((ConcurrentHashMap) lazy4.getValue()).put(b2, iAvSink);
            }
        }
        if (z) {
            this.e = iAvSink;
        }
        if (z2) {
            this.d.invoke(Integer.valueOf(intValue), b2);
        }
        return intValue;
    }

    public final int d(IAvSink.AvSinkType avSinkType, IAvSink iAvSink) {
        Intrinsics.checkNotNullParameter(avSinkType, "sinkType");
        Intrinsics.checkNotNullParameter(iAvSink, "sink");
        f96.a(kg8.f6299a, "AvSinkManager", new g(this, avSinkType, iAvSink));
        int i2 = a.f1939a[avSinkType.ordinal()];
        if (i2 == 1) {
            ((ConcurrentHashMap) this.f.getValue()).entrySet().removeIf(new h5l(new h(iAvSink), 4));
        } else if (i2 == 2) {
            ((ConcurrentHashMap) this.g.getValue()).entrySet().removeIf(new xh1(new i(iAvSink), 0));
        } else if (i2 == 3) {
            ((ConcurrentHashMap) this.h.getValue()).entrySet().removeIf(new Predicate(new j(iAvSink)) { // from class: com.oplus.aiunit.vision.yh1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function1 f12555a;

                {
                    this.f12555a = r1;
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    Function1 function1 = this.f12555a;
                    Intrinsics.checkNotNullParameter(function1, "$tmp0");
                    return ((Boolean) function1.invoke(obj)).booleanValue();
                }
            });
        } else if (i2 == 4) {
            ((ConcurrentHashMap) this.i.getValue()).entrySet().removeIf(new Predicate(new k(iAvSink)) { // from class: com.oplus.aiunit.vision.zh1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function1 f12996a;

                {
                    this.f12996a = r1;
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    Function1 function1 = this.f12996a;
                    Intrinsics.checkNotNullParameter(function1, "$tmp0");
                    return ((Boolean) function1.invoke(obj)).booleanValue();
                }
            });
        }
        if (iAvSink == this.e) {
            this.e = this.c;
        }
        return this.f1938a.a().intValue();
    }
}
