package com.oplus.gallery.foundation.util.cpu;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import java.io.File;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* compiled from: CPUPerformanceManager.kt */
@SourceDebugExtension({"SMAP\nCPUPerformanceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CPUPerformanceManager.kt\ncom/oplus/gallery/foundation/util/cpu/CPUPerformanceManager\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,106:1\n107#2:107\n79#2,22:108\n*S KotlinDebug\n*F\n+ 1 CPUPerformanceManager.kt\ncom/oplus/gallery/foundation/util/cpu/CPUPerformanceManager\n*L\n98#1:107\n98#1:108,22\n*E\n"})
/* loaded from: classes9.dex */
public final class CPUPerformanceManager {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f14057a = LazyKt.lazy(a.INSTANCE);
    public static final Lazy b = LazyKt.lazy(c.INSTANCE);
    public static final Lazy c = LazyKt.lazy(b.INSTANCE);

    /* compiled from: CPUPerformanceManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/util/cpu/CPUPerformanceManager$CPUPerformanceLevel;", "", "(Ljava/lang/String;I)V", "NORMAL", "MEDIUM", "ADVANCED", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class CPUPerformanceLevel extends Enum<CPUPerformanceLevel> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CPUPerformanceLevel[] $VALUES;
        public static final CPUPerformanceLevel NORMAL = new CPUPerformanceLevel("NORMAL", 0);
        public static final CPUPerformanceLevel MEDIUM = new CPUPerformanceLevel("MEDIUM", 1);
        public static final CPUPerformanceLevel ADVANCED = new CPUPerformanceLevel("ADVANCED", 2);

        private static final /* synthetic */ CPUPerformanceLevel[] $values() {
            return new CPUPerformanceLevel[]{NORMAL, MEDIUM, ADVANCED};
        }

        static {
            CPUPerformanceLevel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CPUPerformanceLevel(String str, int i) {
        }

        public static EnumEntries<CPUPerformanceLevel> getEntries() {
            return $ENTRIES;
        }

        public static CPUPerformanceLevel valueOf(String str) {
            return (CPUPerformanceLevel) Enum.valueOf(CPUPerformanceLevel.class, str);
        }

        public static CPUPerformanceLevel[] values() {
            return (CPUPerformanceLevel[]) $VALUES.clone();
        }
    }

    /* compiled from: CPUPerformanceManager.kt */
    @SourceDebugExtension({"SMAP\nCPUPerformanceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CPUPerformanceManager.kt\ncom/oplus/gallery/foundation/util/cpu/CPUPerformanceManager$cpuCoreCount$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,106:1\n3792#2:107\n4307#2,2:108\n*S KotlinDebug\n*F\n+ 1 CPUPerformanceManager.kt\ncom/oplus/gallery/foundation/util/cpu/CPUPerformanceManager$cpuCoreCount$2\n*L\n55#1:107\n55#1:108,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            String[] list = new File("/sys/devices/system/cpu/").list();
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (String str : list) {
                    Intrinsics.checkNotNull(str);
                    if (new Regex("cpu([0-9]+)$").matches(str)) {
                        arrayList.add(str);
                    }
                }
                i = arrayList.size();
            } else {
                i = 1;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: CPUPerformanceManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<CPUPerformanceLevel> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CPUPerformanceLevel invoke() {
            Lazy lazy = CPUPerformanceManager.b;
            if (((Number) lazy.getValue()).intValue() >= 60) {
                return CPUPerformanceLevel.ADVANCED;
            }
            if (((Number) lazy.getValue()).intValue() >= 30) {
                return CPUPerformanceLevel.MEDIUM;
            }
            return CPUPerformanceLevel.NORMAL;
        }
    }

    /* compiled from: CPUPerformanceManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        public static final c INSTANCE = new c();

        /* compiled from: CPUPerformanceManager.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Integer> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r4v8, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r4v9, types: [T, java.lang.String] */
            /* JADX WARNING: Removed duplicated region for block: B:37:0x00d4  */
            /* JADX WARNING: Unknown variable types count: 1 */
            @Override // kotlin.jvm.functions.Function0
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Integer invoke() {
                /*
                // Method dump skipped, instructions count: 239
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.util.cpu.CPUPerformanceManager.c.a.invoke():java.lang.Integer");
            }
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int intValue = ((Number) qi8.b("cpuPerformanceLevel", a.INSTANCE)).intValue();
            kg8.b("CPUPerformanceManager", 3, "cpuPerformanceScore = " + intValue);
            return Integer.valueOf(intValue);
        }
    }
}
