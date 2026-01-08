package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.j62;
import kotlin.Pair;

/* compiled from: ICachingAbility.kt */
/* loaded from: classes9.dex */
public interface g5a extends AutoCloseable {

    /* compiled from: ICachingAbility.kt */
    /* loaded from: classes9.dex */
    public interface a {
        bv2 a(gic gic, zu2 zu2, ai2 ai2);

        boolean b(gic gic);

        bv2 c(gic gic, byte[] bArr, zu2 zu2);

        bv2 d(gic gic, zu2 zu2);
    }

    /* compiled from: ICachingAbility.kt */
    /* loaded from: classes9.dex */
    public interface b {
        Bitmap a(lu2 lu2, zu2 zu2);

        bv2 b(lu2 lu2, Bitmap bitmap, zu2 zu2);

        Boolean c(cwb cwb, zu2 zu2, ai2 ai2);

        Long d(lu2 lu2, zu2 zu2);
    }

    /* compiled from: ICachingAbility.kt */
    /* loaded from: classes9.dex */
    public interface c {
        void a(lu2 lu2, byte[] bArr);

        Boolean b(lu2 lu2);

        byte[] c(lu2 lu2);

        l8n getUsage();
    }

    /* compiled from: ICachingAbility.kt */
    /* loaded from: classes9.dex */
    public interface d {
        void a(String str);

        uu2 b(String str);

        void clear();
    }

    /* compiled from: ICachingAbility.kt */
    /* loaded from: classes9.dex */
    public interface e {
        Bitmap a(lu2 lu2, zu2 zu2);

        bv2 b(lu2 lu2, Bitmap bitmap, zu2 zu2);

        Boolean c(cwb cwb, zu2 zu2, ai2 ai2);

        Boolean d(mik mik, zu2 zu2);

        bv2 e(mik mik, byte[] bArr, zu2 zu2);
    }

    /* compiled from: ICachingAbility.kt */
    /* loaded from: classes9.dex */
    public interface f {
        void a(lu2 lu2, zu2 zu2);
    }

    /* compiled from: ICachingAbility.kt */
    /* loaded from: classes9.dex */
    public interface g {
        public static final a K = a.f4427a;

        /* compiled from: ICachingAbility.kt */
        /* loaded from: classes9.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ a f4427a = new a();
            public static final b b;
            public static final int c;
            public static final j62.d d;

            static {
                int i = b8o.e;
                int i2 = b8o.f;
                int i3 = (i * 100) + i2;
                int i4 = b8o.d;
                int i5 = b8o.g;
                b = new b(i3, i4, i4, i, i2, i5);
                c = i * i2;
                d = new j62.d(i3, new Pair(Integer.valueOf(i4), Integer.valueOf(i4)), i5, i, i2);
            }
        }

        /* compiled from: ICachingAbility.kt */
        /* loaded from: classes9.dex */
        public static final class b {

            /* renamed from: a  reason: collision with root package name */
            public final int f4428a;
            public final int b;
            public final int c;
            public final int d;
            public final int e;
            public final int f;
            public final int g = 50;

            public b(int i, int i2, int i3, int i4, int i5, int i6) {
                this.f4428a = i;
                this.b = i2;
                this.c = i3;
                this.d = i4;
                this.e = i5;
                this.f = i6;
            }

            public final boolean equals(Object obj) {
                b bVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof b) && this.f4428a == (bVar = (b) obj).f4428a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && this.f == bVar.f && this.g == bVar.g) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.g) + l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f4428a) * 31, 31), 31), 31), 31), 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("XqipBlockCacheConfig(blockIndex=");
                sb.append(this.f4428a);
                sb.append(", slotWith=");
                sb.append(this.b);
                sb.append(", slotHeight=");
                sb.append(this.c);
                sb.append(", columnOfBlock=");
                sb.append(this.d);
                sb.append(", rowOfBlock=");
                sb.append(this.e);
                sb.append(", foregroundCacheSize=");
                sb.append(this.f);
                sb.append(", backgroundCacheSize=");
                return kj1.a(sb, this.g, ')');
            }
        }

        void b(String str, av2 av2);

        Integer c(int i, String str);

        void d(String str);

        void destroy();

        Bitmap f(int i, String str, boolean z);

        Bitmap g(abb abb, boolean z);

        void resume();

        void stop();
    }

    f B8();

    b F3();

    d P5();

    g W0();

    a g6();

    c k1();

    e n8();
}
