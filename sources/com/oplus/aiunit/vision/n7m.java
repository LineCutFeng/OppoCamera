package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import androidx.core.graphics.Insets;
import androidx.core.view.InputDeviceCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDecoder.kt */
/* loaded from: classes8.dex */
public final class n7m {
    public static final Integer[] k;

    /* renamed from: a  reason: collision with root package name */
    public final plc f7480a;
    public final int b;
    public final Insets c;
    public final int d;
    public final Rect e;
    public final boolean h;
    public final o4a i;
    public final boolean f = true;
    public final boolean g = true;
    public final Lazy j = LazyKt.lazy(r7m.INSTANCE);

    /* compiled from: TileDecoder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Tile";
        }
    }

    /* compiled from: TileDecoder.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Tile.decode";
        }
    }

    /* compiled from: TileDecoder.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<dsa> {
        final /* synthetic */ qja $decoder;
        final /* synthetic */ BitmapFactory.Options $options;
        final /* synthetic */ n7m $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(qja qja, n7m n7m, BitmapFactory.Options options) {
            super(0);
            this.$decoder = qja;
            this.$this_runCatching = n7m;
            this.$options = options;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dsa invoke() {
            return this.$decoder.e(this.$this_runCatching.e, this.$options, false);
        }
    }

    /* compiled from: TileDecoder.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ qja $decoder;
        final /* synthetic */ BitmapFactory.Options $options;
        final /* synthetic */ n7m $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(qja qja, n7m n7m, BitmapFactory.Options options) {
            super(0);
            this.$decoder = qja;
            this.$this_runCatching = n7m;
            this.$options = options;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            StringBuilder sb = new StringBuilder("getImageDataFromDecoder: crash file = ");
            que que = que.b;
            ad2 c = this.$decoder.c();
            xr4.c(que, c != null ? c.f1871a : null, sb, " , rect = ");
            sb.append(this.$this_runCatching.e);
            sb.append(" , options = ");
            sb.append(g42.a(this.$options));
            kg8.K("TileDecoder", sb.toString(), null);
        }
    }

    static {
        Integer valueOf = Integer.valueOf((int) InputDeviceCompat.SOURCE_ANY);
        k = new Integer[]{-16776961, -65536, -16711936, -16776961, valueOf, -7829368, -1, valueOf};
    }

    public n7m(plc plc, int i, Insets insets, int i2, Rect rect, boolean z, o4a o4a) {
        Intrinsics.checkNotNullParameter(plc, "mediaInfo");
        Intrinsics.checkNotNullParameter(insets, "tilePadding");
        Intrinsics.checkNotNullParameter(rect, "decodedRegion");
        this.f7480a = plc;
        this.b = i;
        this.c = insets;
        this.d = i2;
        this.e = rect;
        this.h = z;
        this.i = o4a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0114, code lost:
        if (r18 == false) goto L_0x011b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01e6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa a(com.oplus.aiunit.vision.qja r25, com.oplus.aiunit.vision.w42.b r26) {
        /*
        // Method dump skipped, instructions count: 566
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n7m.a(com.oplus.aiunit.vision.qja, com.oplus.aiunit.vision.w42$b):com.oplus.aiunit.vision.dsa");
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00e4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa b(com.oplus.aiunit.vision.qja r8, com.oplus.aiunit.vision.w42.b r9) {
        /*
        // Method dump skipped, instructions count: 261
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n7m.b(com.oplus.aiunit.vision.qja, com.oplus.aiunit.vision.w42$b):com.oplus.aiunit.vision.dsa");
    }

    public final String toString() {
        return "Tile: level=" + this.d + ", rect=" + this.e;
    }
}
