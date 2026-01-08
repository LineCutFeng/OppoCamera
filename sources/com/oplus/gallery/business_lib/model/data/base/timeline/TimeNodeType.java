package com.oplus.gallery.business_lib.model.data.base.timeline;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeNodeType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/business_lib/model/data/base/timeline/TimeNodeType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "YEAR", "MONTH", "DAY", "PICKED_DAY", "PICKED_YEAR", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class TimeNodeType extends Enum<TimeNodeType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TimeNodeType[] $VALUES;
    public static final TimeNodeType YEAR = new TimeNodeType("YEAR", 0);
    public static final TimeNodeType MONTH = new TimeNodeType("MONTH", 1);
    public static final TimeNodeType DAY = new TimeNodeType("DAY", 2);
    public static final TimeNodeType PICKED_DAY = new TimeNodeType("PICKED_DAY", 3);
    public static final TimeNodeType PICKED_YEAR = new TimeNodeType("PICKED_YEAR", 4);
    public static final a Companion = new a();

    /* compiled from: TimeNodeType.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* compiled from: TimeNodeType.kt */
        /* renamed from: com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0663a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f13574a;

            static {
                int[] iArr = new int[TimeNodeType.values().length];
                try {
                    iArr[TimeNodeType.DAY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TimeNodeType.PICKED_DAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TimeNodeType.MONTH.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TimeNodeType.YEAR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TimeNodeType.PICKED_YEAR.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f13574a = iArr;
            }
        }

        @JvmStatic
        public static String a(TimeNodeType timeNodeType) {
            Intrinsics.checkNotNullParameter(timeNodeType, "type");
            int i = C0663a.f13574a[timeNodeType.ordinal()];
            if (i == 1 || i == 2) {
                return "day";
            }
            if (i == 3) {
                return "month";
            }
            if (i == 4 || i == 5) {
                return "year";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    private static final /* synthetic */ TimeNodeType[] $values() {
        return new TimeNodeType[]{YEAR, MONTH, DAY, PICKED_DAY, PICKED_YEAR};
    }

    static {
        TimeNodeType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TimeNodeType(String str, int i) {
    }

    @JvmStatic
    public static final String columnOfType(TimeNodeType timeNodeType) {
        Companion.getClass();
        return a.a(timeNodeType);
    }

    public static EnumEntries<TimeNodeType> getEntries() {
        return $ENTRIES;
    }

    public static TimeNodeType valueOf(String str) {
        return (TimeNodeType) Enum.valueOf(TimeNodeType.class, str);
    }

    public static TimeNodeType[] values() {
        return (TimeNodeType[]) $VALUES.clone();
    }
}
