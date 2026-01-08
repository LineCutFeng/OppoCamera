package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.HashMap;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* compiled from: MediaItem.java */
/* loaded from: classes8.dex */
public abstract class qlc extends MediaObject {
    public static final a U = new a(MediaObject.k());
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public String F;
    public String G;
    public String H;
    public String O;
    public long P;
    public int Q;
    public int R;
    public boolean S;
    public int f;
    public int g;
    public long h;
    public long i;
    public String j;
    public long k;
    public long l;
    public long m;
    public long n;
    public String o;
    public String p;
    public int q;
    public int r;
    public String s;
    public int t;
    public int u;
    public String v;
    public int w;
    public int x;
    public int y;
    public boolean z;
    public final b e = new b();
    public int T = 8;

    /* compiled from: MediaItem.java */
    /* loaded from: classes8.dex */
    public class a extends qlc {
        @Override // com.oplus.aiunit.vision.qlc
        public final boolean S() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.qlc
        public final boolean W() {
            return true;
        }
    }

    /* compiled from: MediaItem.java */
    /* loaded from: classes8.dex */
    public static class b implements c {

        /* renamed from: a  reason: collision with root package name */
        public String f9047a;
        public HashMap b;

        @Nullable
        public final synchronized String a(String str) {
            String str2;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            synchronized (this) {
                if (this.b == null && !TextUtils.isEmpty(this.f9047a)) {
                    this.b = ydb.e(this.f9047a);
                    str2 = (String) this.b.get(str);
                }
                str2 = (String) this.b.get(str);
            }
            return str2;
        }

        @Nullable
        public final Float b(String str) {
            String a2 = a(str);
            if (a2 == null) {
                return null;
            }
            return StringsKt.toFloatOrNull(a2);
        }

        @Nullable
        public final Integer c(String str) {
            String a2 = a(str);
            if (a2 == null) {
                return null;
            }
            return StringsKt.toIntOrNull(a2);
        }
    }

    /* compiled from: MediaItem.java */
    /* loaded from: classes8.dex */
    public interface c {
    }

    public qlc(long j) {
        super(j);
    }

    public double C() {
        return Double.NaN;
    }

    public int D() {
        return this.T;
    }

    public double E() {
        return Double.NaN;
    }

    public int F() {
        return this.g;
    }

    public int G() {
        return this.w;
    }

    public String H() {
        return this.o;
    }

    public int I() {
        return -1;
    }

    public String J() {
        return this.p;
    }

    public int K() {
        return this.q;
    }

    public int L() {
        return 0;
    }

    public int M() {
        return 0;
    }

    public Bundle N(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle.getInt("key_require_specified_attrs", 0) != 0) {
            bundle2.putBoolean("key_require_param_valid", true);
        }
        bundle2.putLong("key_tag_flags", Q());
        bundle2.putLong("key_ext_tag_flags", u());
        return bundle2;
    }

    public long O(long j) {
        long j2;
        long j3;
        boolean z;
        int G = G();
        if (G == 1) {
            if ((j & 2) != 2 || !qf0.c(this.b)) {
                j3 = 0;
            } else {
                j3 = 2;
            }
            if ((j & 4) == 4 && t0d.i(this.o)) {
                j3 |= 4;
            }
            if ((j & 8) == 8) {
                MediaObject f = this.b.f();
                if (f instanceof qwb) {
                    z = t0d.k(((qwb) f).H());
                } else {
                    z = false;
                }
                if (z) {
                    j3 |= 8;
                }
            }
            if ((j & 64) == 64 && t0d.h(H())) {
                j3 |= 64;
            }
            if ((j & 128) == 128 && qf0.a(this.b)) {
                j3 |= 128;
            }
            if ((j & FileUtils.ONE_GB) == FileUtils.ONE_GB && (this.h & 33554432) != 0) {
                j3 |= FileUtils.ONE_GB;
            }
            if ((j & 1) == 1 && xlc.e(this)) {
                j3 |= 1;
            }
            if ((j & 32) == 32 && (this.h & 4096) != 0) {
                j3 |= 32;
            }
            if ((j & 16) == 16 && (1 & this.i) != 0) {
                j3 |= 16;
            }
            if ((j & 32768) == 32768 && (this.h & 16384) != 0) {
                j3 |= 32768;
            }
            if ((j & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) == PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH && qf0.d(this)) {
                j3 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            }
            if ((j & 262144) == 262144 && a0()) {
                j3 |= 262144;
            }
            if ((j & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) == PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED && (this.h & 8192) != 0) {
                j3 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
            }
            if (!((j & 1048576) != 1048576 || (PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH & this.h) == 0 || (this.i & 2) == 0)) {
                j3 |= 1048576;
            }
            if ((j & 4194304) == 4194304 && (this.h & 131072) != 0) {
                j3 |= 4194304;
            }
            if ((j & 33554432) == 33554432 && (4194304 & this.h) != 0) {
                j3 |= 33554432;
            }
            if ((j & 134217728) == 134217728) {
                long j4 = this.h;
                if (!(j4 == -1 || (j4 & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) == 0)) {
                    j3 |= 134217728;
                }
            }
            if ((j & 256) == 256) {
                long j5 = this.h;
                if (!(j5 == -1 || (j5 & FileUtils.ONE_GB) == 0)) {
                    j3 |= 256;
                }
            }
            if ((j & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) == NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS && (this.h & 262144) == 262144) {
                j3 |= NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS;
            }
            if ((j & 67108864) == 67108864 && (this.h & 2097152) == 2097152) {
                j3 |= 67108864;
            }
            if ((j & 2147483648L) == 2147483648L && (this.h & 536870912) == 536870912) {
                j3 |= 2147483648L;
            }
            if ((j & 16777216) == 16777216 && (this.i & 4) != 0) {
                j3 |= 16777216;
            }
            if ((j & 536870912) != 536870912 || (this.h & 4) == 0) {
                return j3;
            }
            j2 = j3 | 536870912;
        } else if (G != 3) {
            return 0;
        } else {
            long j6 = 1024;
            if ((j & 1024) != 1024 || !this.A) {
                j6 = 0;
            }
            if ((j & 2048) == 2048 && jkn.f(this.p)) {
                j6 |= 2048;
            }
            if ((j & 4096) == 4096 && this.B) {
                j6 |= 4096;
            }
            if ((j & 8192) == 8192 && this.C) {
                j6 |= 8192;
            }
            if ((j & 16384) == 16384 && this.D) {
                j6 |= 16384;
            }
            if ((j & 131072) == 131072 && (this.i & 512) != 0) {
                j6 |= 131072;
            }
            if ((j & 2097152) == 2097152 && ((this.h & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) != 0 || "video/dolby-vision".equals(this.F))) {
                j6 |= 2097152;
            }
            if ((j & 268435456) != 268435456 || (this.i & 64) == 0) {
                return j6;
            }
            j2 = j6 | 268435456;
        }
        return j2;
    }

    public int P() {
        return 0;
    }

    public long Q() {
        return 0;
    }

    public int R() {
        return this.x;
    }

    public abstract boolean S();

    public boolean T() {
        return this.z;
    }

    public boolean U() {
        return false;
    }

    public final boolean V(Long l) {
        if ((l.longValue() & 16) == 16) {
            if ((this.E & 1) != 0) {
                return true;
            }
            return false;
        } else if ((l.longValue() & 16777216) != 16777216 || (this.E & 2) == 0) {
            return false;
        } else {
            return true;
        }
    }

    public abstract boolean W();

    public boolean X() {
        return false;
    }

    public boolean Y() {
        return false;
    }

    public final boolean Z(int i) {
        boolean z;
        boolean z2;
        if (m(i) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (i == m6m.g || i == 5) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public final boolean a0() {
        if (l() == 1) {
            return true;
        }
        return false;
    }

    public final void c0(int i) {
        if (i == 0 || i == 90 || i == 180 || i == 270) {
            this.q = i;
            return;
        }
        kg8.I("MediaItem", "setRotation invalidte rotation : " + i);
    }

    public final synchronized void f0(String str, @Nullable d6n d6n) {
        String str2;
        if (d6n == null) {
            b bVar = this.e;
            synchronized (bVar) {
                if (TextUtils.isEmpty(str) || !str.equals(bVar.f9047a)) {
                    bVar.f9047a = str;
                    bVar.b = null;
                }
            }
        } else {
            b bVar2 = this.e;
            synchronized (bVar2) {
                str2 = bVar2.f9047a;
            }
            b bVar3 = this.e;
            String str3 = (String) d6n.a(str2, str);
            synchronized (bVar3) {
                if (TextUtils.isEmpty(str3) || !str3.equals(bVar3.f9047a)) {
                    bVar3.f9047a = str3;
                    bVar3.b = null;
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public long h() {
        return -1;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final boolean i() {
        return true;
    }

    public int l() {
        return -1;
    }

    public int m(int i) {
        return -1;
    }

    public long n() {
        return 0;
    }

    public String o() {
        return null;
    }

    public long p() {
        return this.m;
    }

    public long q() {
        return this.n;
    }

    public int r() {
        return -1;
    }

    public int s() {
        return this.t;
    }

    public int t() {
        return this.u;
    }

    public long u() {
        return 0;
    }

    @Nullable
    public c v() {
        String str;
        b bVar = this.e;
        synchronized (bVar) {
            str = bVar.f9047a;
        }
        if (!TextUtils.isEmpty(str)) {
            return bVar;
        }
        return null;
    }

    public String w() {
        return this.j;
    }

    public long x() {
        return this.k;
    }

    public int y() {
        return this.y;
    }

    public int z() {
        return this.f;
    }

    public void A() {
    }

    public void B(double[] dArr) {
    }

    public void b0(long j) {
    }

    public void d0(int i) {
    }

    public void e0(long j) {
    }
}
