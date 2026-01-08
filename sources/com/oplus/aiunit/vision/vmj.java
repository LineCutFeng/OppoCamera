package com.oplus.aiunit.vision;

import java.util.List;
import java.util.stream.Collectors;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchUtils.kt */
/* loaded from: classes9.dex */
public final class vmj {

    /* compiled from: SearchUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<jlc, String> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final String invoke(jlc jlc) {
            Intrinsics.checkNotNullParameter(jlc, "mediaIdEntry");
            return String.valueOf(jlc.b);
        }
    }

    /* compiled from: SearchUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<jlc, Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final Boolean invoke(jlc jlc) {
            Intrinsics.checkNotNullParameter(jlc, "mediaIdEntry");
            return Boolean.valueOf(jlc.f5943a > 0);
        }
    }

    /* compiled from: SearchUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<jlc, Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final Boolean invoke(jlc jlc) {
            Intrinsics.checkNotNullParameter(jlc, "mediaIdEntry");
            return Boolean.valueOf(jlc.f5943a > 0);
        }
    }

    /* compiled from: SearchUtils.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<jlc, String> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        public final String invoke(jlc jlc) {
            Intrinsics.checkNotNullParameter(jlc, "mediaIdEntry");
            return String.valueOf(jlc.f5943a);
        }
    }

    @JvmStatic
    public static final String a(List<? extends jlc> list) {
        Intrinsics.checkNotNullParameter(list, "mediaIdEntryList");
        if (t65.b(list)) {
            return "";
        }
        Object collect = list.stream().map(new xe0(a.INSTANCE, 1)).collect(Collectors.joining(","));
        Intrinsics.checkNotNull(collect);
        return (String) collect;
    }

    @JvmStatic
    public static final int b(List<? extends jlc> list) {
        Intrinsics.checkNotNullParameter(list, "mediaIdEntryList");
        return (int) list.stream().filter(new sj0(b.INSTANCE, 1)).count();
    }

    @JvmStatic
    public static final String c(List<? extends jlc> list) {
        Intrinsics.checkNotNullParameter(list, "mediaIdEntryList");
        if (t65.b(list)) {
            return "";
        }
        Object collect = list.stream().filter(new dzj(c.INSTANCE, 3)).map(new kdc(d.INSTANCE, 2)).collect(Collectors.joining(","));
        Intrinsics.checkNotNull(collect);
        return (String) collect;
    }
}
