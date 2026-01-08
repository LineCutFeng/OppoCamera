package com.oplus.gallery.foundation.util.cpu;

import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.fo7;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zt4;
import com.oplus.util.OplusPlatformLevelUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PerformanceLevelUtils.kt */
/* loaded from: classes9.dex */
public final class PerformanceLevelUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f14058a = LazyKt.lazy(c.INSTANCE);
    public static final Lazy b = LazyKt.lazy(f.INSTANCE);
    public static final Lazy c = LazyKt.lazy(e.INSTANCE);
    public static final Lazy d = LazyKt.lazy(a.INSTANCE);
    public static final Lazy e = LazyKt.lazy(b.INSTANCE);
    public static final Lazy f = LazyKt.lazy(d.INSTANCE);

    /* compiled from: PerformanceLevelUtils.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/util/cpu/PerformanceLevelUtils$PerformanceLevel;", "", "(Ljava/lang/String;I)V", "LOWER", "LOW", "MIDDLE", "HIGH", "UNDEF", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class PerformanceLevel extends Enum<PerformanceLevel> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PerformanceLevel[] $VALUES;
        public static final PerformanceLevel LOWER = new PerformanceLevel("LOWER", 0);
        public static final PerformanceLevel LOW = new PerformanceLevel("LOW", 1);
        public static final PerformanceLevel MIDDLE = new PerformanceLevel("MIDDLE", 2);
        public static final PerformanceLevel HIGH = new PerformanceLevel("HIGH", 3);
        public static final PerformanceLevel UNDEF = new PerformanceLevel("UNDEF", 4);

        private static final /* synthetic */ PerformanceLevel[] $values() {
            return new PerformanceLevel[]{LOWER, LOW, MIDDLE, HIGH, UNDEF};
        }

        static {
            PerformanceLevel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PerformanceLevel(String str, int i) {
        }

        public static EnumEntries<PerformanceLevel> getEntries() {
            return $ENTRIES;
        }

        public static PerformanceLevel valueOf(String str) {
            return (PerformanceLevel) Enum.valueOf(PerformanceLevel.class, str);
        }

        public static PerformanceLevel[] values() {
            return (PerformanceLevel[]) $VALUES.clone();
        }
    }

    /* compiled from: PerformanceLevelUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<PerformanceLevel> {
        public static final a INSTANCE = new a();

        /* compiled from: PerformanceLevelUtils.kt */
        /* renamed from: com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0779a extends Lambda implements Function0<String> {
            final /* synthetic */ PerformanceLevel $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0779a(PerformanceLevel performanceLevel) {
                super(0);
                this.$this_apply = performanceLevel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "animationLevel:" + this.$this_apply;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PerformanceLevel invoke() {
            PerformanceLevel a2 = csd.b(26) ? a.a(OplusPlatformLevelUtils.getInstance(zt4.a()).getPlatformAnimationLevel()) : null;
            kg8.i("PerformanceLevelUtils", new C0779a(a2), 2);
            return a2;
        }
    }

    /* compiled from: PerformanceLevelUtils.kt */
    @SourceDebugExtension({"SMAP\nPerformanceLevelUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PerformanceLevelUtils.kt\ncom/oplus/gallery/foundation/util/cpu/PerformanceLevelUtils$animationLevelV2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n1#2:224\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<PerformanceLevel> {
        public static final b INSTANCE = new b();

        /* compiled from: PerformanceLevelUtils.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ PerformanceLevel $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PerformanceLevel performanceLevel) {
                super(0);
                this.$this_apply = performanceLevel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "animationLevelV2:" + this.$this_apply;
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PerformanceLevel invoke() {
            PerformanceLevel performanceLevel;
            if (csd.b(31)) {
                boolean z = false;
                int j = fo7.j("persist.sys.oplus.anim_level", 0);
                if (j == 1) {
                    performanceLevel = PerformanceLevel.HIGH;
                } else if (j == 2) {
                    performanceLevel = PerformanceLevel.MIDDLE;
                } else if (j == 3) {
                    performanceLevel = PerformanceLevel.LOW;
                } else if (j != 4) {
                    performanceLevel = PerformanceLevel.UNDEF;
                } else {
                    performanceLevel = PerformanceLevel.LOWER;
                }
                if (performanceLevel != PerformanceLevel.UNDEF) {
                    z = true;
                }
                if (!z) {
                    performanceLevel = null;
                }
                if (performanceLevel == null) {
                    performanceLevel = (PerformanceLevel) PerformanceLevelUtils.d.getValue();
                }
            } else {
                performanceLevel = (PerformanceLevel) PerformanceLevelUtils.d.getValue();
            }
            kg8.i("PerformanceLevelUtils", new a(performanceLevel), 2);
            return performanceLevel;
        }
    }

    /* compiled from: PerformanceLevelUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<PerformanceLevel> {
        public static final c INSTANCE = new c();

        /* compiled from: PerformanceLevelUtils.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ PerformanceLevel $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PerformanceLevel performanceLevel) {
                super(0);
                this.$this_apply = performanceLevel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "cpuLevel:" + this.$this_apply;
            }
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PerformanceLevel invoke() {
            PerformanceLevel a2 = csd.b(26) ? a.a(OplusPlatformLevelUtils.getInstance(zt4.a()).getPlatformLevel(2)) : null;
            kg8.i("PerformanceLevelUtils", new a(a2), 2);
            return a2;
        }
    }

    /* compiled from: PerformanceLevelUtils.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<PerformanceLevel> {
        public static final d INSTANCE = new d();

        /* compiled from: PerformanceLevelUtils.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ PerformanceLevel $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PerformanceLevel performanceLevel) {
                super(0);
                this.$this_apply = performanceLevel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "gaussianLevel:" + this.$this_apply;
            }
        }

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PerformanceLevel invoke() {
            PerformanceLevel a2 = csd.b(26) ? a.a(OplusPlatformLevelUtils.getInstance(zt4.a()).getPlatformGaussianLevel()) : null;
            kg8.i("PerformanceLevelUtils", new a(a2), 2);
            return a2;
        }
    }

    /* compiled from: PerformanceLevelUtils.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<PerformanceLevel> {
        public static final e INSTANCE = new e();

        /* compiled from: PerformanceLevelUtils.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ PerformanceLevel $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PerformanceLevel performanceLevel) {
                super(0);
                this.$this_apply = performanceLevel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "gpuLevel:" + this.$this_apply;
            }
        }

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PerformanceLevel invoke() {
            PerformanceLevel a2 = csd.b(26) ? a.a(OplusPlatformLevelUtils.getInstance(zt4.a()).getPlatformLevel(3)) : null;
            kg8.i("PerformanceLevelUtils", new a(a2), 2);
            return a2;
        }
    }

    /* compiled from: PerformanceLevelUtils.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<PerformanceLevel> {
        public static final f INSTANCE = new f();

        /* compiled from: PerformanceLevelUtils.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ PerformanceLevel $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(PerformanceLevel performanceLevel) {
                super(0);
                this.$this_apply = performanceLevel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "ramLevel:" + this.$this_apply;
            }
        }

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PerformanceLevel invoke() {
            PerformanceLevel a2 = csd.b(26) ? a.a(OplusPlatformLevelUtils.getInstance(zt4.a()).getPlatformLevel(1)) : null;
            kg8.i("PerformanceLevelUtils", new a(a2), 2);
            return a2;
        }
    }

    public static PerformanceLevel a() {
        return (PerformanceLevel) e.getValue();
    }

    public static PerformanceLevel b() {
        return (PerformanceLevel) f14058a.getValue();
    }
}
