package com.oplus.gallery.business_lib.util;

import android.content.Context;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.zt4;
import java.util.Date;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FastScrollerMessageFormater.kt */
/* loaded from: classes8.dex */
public final class FastScrollerMessageFormater {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f13712a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();

    /* compiled from: FastScrollerMessageFormater.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/util/FastScrollerMessageFormater$Formater;", "", "(Ljava/lang/String;I)V", "YYYY_MM_DD", "YYYY_MM", "YYYY", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Formater extends Enum<Formater> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Formater[] $VALUES;
        public static final Formater YYYY_MM_DD = new Formater("YYYY_MM_DD", 0);
        public static final Formater YYYY_MM = new Formater("YYYY_MM", 1);
        public static final Formater YYYY = new Formater("YYYY", 2);

        private static final /* synthetic */ Formater[] $values() {
            return new Formater[]{YYYY_MM_DD, YYYY_MM, YYYY};
        }

        static {
            Formater[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Formater(String str, int i) {
        }

        public static EnumEntries<Formater> getEntries() {
            return $ENTRIES;
        }

        public static Formater valueOf(String str) {
            return (Formater) Enum.valueOf(Formater.class, str);
        }

        public static Formater[] values() {
            return (Formater[]) $VALUES.clone();
        }
    }

    /* compiled from: FastScrollerMessageFormater.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13713a;

        static {
            int[] iArr = new int[Formater.values().length];
            try {
                iArr[Formater.YYYY_MM_DD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Formater.YYYY_MM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Formater.YYYY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13713a = iArr;
        }
    }

    public static long b(long j, Formater formater) {
        int i = a.f13713a[formater.ordinal()];
        if (i == 1) {
            return uam.g(j);
        }
        if (i == 2) {
            return uam.m(j);
        }
        if (i == 3) {
            return uam.x(j);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String a(long j, Formater formater) {
        String str;
        Intrinsics.checkNotNullParameter(formater, "formater");
        int i = a.f13713a[formater.ordinal()];
        if (i == 1) {
            long b = b(j, Formater.YYYY_MM_DD);
            Long valueOf = Long.valueOf(b);
            LinkedHashMap linkedHashMap = this.c;
            if (linkedHashMap.containsKey(valueOf)) {
                return (String) MapsKt.getValue(linkedHashMap, Long.valueOf(b));
            }
            str = uam.v(new Date(j));
            Long valueOf2 = Long.valueOf(b);
            Intrinsics.checkNotNull(str);
            linkedHashMap.put(valueOf2, str);
        } else if (i == 2) {
            long b2 = b(j, Formater.YYYY_MM);
            Long valueOf3 = Long.valueOf(b2);
            LinkedHashMap linkedHashMap2 = this.b;
            if (linkedHashMap2.containsKey(valueOf3)) {
                return (String) MapsKt.getValue(linkedHashMap2, Long.valueOf(b2));
            }
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            str = uam.k(context, j);
            Long valueOf4 = Long.valueOf(b2);
            Intrinsics.checkNotNull(str);
            linkedHashMap2.put(valueOf4, str);
        } else if (i == 3) {
            long b3 = b(j, Formater.YYYY);
            Long valueOf5 = Long.valueOf(b3);
            LinkedHashMap linkedHashMap3 = this.f13712a;
            if (linkedHashMap3.containsKey(valueOf5)) {
                return (String) MapsKt.getValue(linkedHashMap3, Long.valueOf(b3));
            }
            str = uam.w(new Date(j));
            Long valueOf6 = Long.valueOf(b3);
            Intrinsics.checkNotNull(str);
            linkedHashMap3.put(valueOf6, str);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return str;
    }
}
