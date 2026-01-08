package com.oplus.aiunit.vision;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaItemUtils.kt */
/* loaded from: classes8.dex */
public final class xlc {

    /* compiled from: MediaItemUtils.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "is200mImageItem, item == null";
        }
    }

    /* compiled from: MediaItemUtils.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $height;
        final /* synthetic */ boolean $is200mImage;
        final /* synthetic */ long $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, long j2, boolean z) {
            super(0);
            this.$width = j;
            this.$height = j2;
            this.$is200mImage = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("is200mImageItem, width:");
            sb.append(this.$width);
            sb.append(" x height:");
            sb.append(this.$height);
            sb.append(", is200mImage:");
            return lg2.c(sb, this.$is200mImage, ' ');
        }
    }

    /* compiled from: MediaItemUtils.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isLarge;
        final /* synthetic */ qlc $item;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(qlc qlc, boolean z) {
            super(0);
            this.$item = qlc;
            this.$isLarge = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            boolean z;
            StringBuilder sb = new StringBuilder("isLargeItem, FileSize:");
            sb.append(this.$item.x());
            sb.append(" Byte, width:");
            sb.append(this.$item.R());
            sb.append(" x height:");
            sb.append(this.$item.y());
            sb.append(", isLarge:");
            sb.append(this.$isLarge);
            sb.append(" , isLowMem:");
            synchronized (v1c.class) {
                if (v1c.f11066a) {
                    v1c.a();
                    v1c.f11066a = false;
                }
                z = v1c.c;
            }
            return lg2.c(sb, z, ' ');
        }
    }

    @JvmStatic
    public static final boolean a(qlc qlc) {
        boolean z = false;
        if (qlc == null) {
            kg8.u("MediaItemUtils", null, a.INSTANCE, 2);
            return false;
        }
        long R = (long) qlc.R();
        long y = (long) qlc.y();
        if (((long) qlc.R()) * ((long) qlc.y()) > 192000000) {
            z = true;
        }
        kg8.i("MediaItemUtils", new b(R, y, z), 2);
        return z;
    }

    @JvmStatic
    public static final boolean b(long j, qlc qlc) {
        if (qlc == null || qlc.O(j) != j) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean c(long j, String str) {
        if (!t0d.h(str) || j < 104857600) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean d(int i, int i2, long j) {
        int i3 = i * i2;
        if (!v1c.b()) {
            return false;
        }
        if (j > 209715200 || i3 > 400000000 || (i3 > 192000000 && j > 52428800)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean e(qlc qlc) {
        if (qlc == null) {
            kg8.o("MediaItemUtils", "isLargeItem, item == null", null);
            return false;
        }
        boolean d = d(qlc.R(), qlc.y(), qlc.x());
        kg8.i("MediaItemUtils", new c(qlc, d), 2);
        return d;
    }

    @JvmStatic
    public static final boolean f(qlc qlc) {
        if (g(qlc, i7n.class) || g(qlc, uvb.class) || g(qlc, lxb.class)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean g(qlc qlc, Class<? extends qlc> cls) {
        String str;
        Intrinsics.checkNotNullParameter(cls, "dst");
        if (qlc != null) {
            str = qlc.g();
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, cls.getName());
    }
}
