package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiIDPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class u50 implements q2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m50 f10645a;

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;
        final /* synthetic */ int $testCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.$code = i;
            this.$testCode = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onFailed].requestPortraitArea:code->" + this.$code + ",testCode->" + this.$testCode;
        }
    }

    /* compiled from: AiIDPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;
        final /* synthetic */ int $testCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(0);
            this.$code = i;
            this.$testCode = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onSuccess].requestPortraitArea:code->" + this.$code + ",testCode->" + this.$testCode;
        }
    }

    public u50(m50 m50) {
        this.f10645a = m50;
    }

    @Override // com.oplus.aiunit.vision.q2a
    public final void a(int i) {
        boolean z;
        m50 m50 = this.f10645a;
        long j = m50.D;
        kge<Integer> kge = c9h.f2690a;
        m50.C = String.valueOf(System.currentTimeMillis() - j);
        m50.getClass();
        int j2 = fo7.j("test.aiidphoto.resp.code", -1);
        kg8.c("AiIdPhotoSheet", 3, new t50(i, j2));
        if (j2 == -1) {
            j2 = i;
        }
        kg8.c("AiIdPhotoSheet", 3, new a(i, j2));
        if (!bi8.f2380a || fo7.j("test.aiidphoto.resp.code", -1) == -1) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            m50.f0(i, m50);
        } else if (m50.g0(j2, m50)) {
            t3c.a().post(new tqd(j2, 1, m50));
        } else {
            m50.f0(j2, m50);
        }
    }

    @Override // com.oplus.aiunit.vision.q2a
    public final void b(Bitmap bitmap, vy4 vy4, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(bitmap, "foregroundBitmap");
        Intrinsics.checkNotNullParameter(vy4, "cropRect");
        m50 m50 = this.f10645a;
        long j = m50.D;
        kge<Integer> kge = c9h.f2690a;
        m50.C = String.valueOf(System.currentTimeMillis() - j);
        m50.getClass();
        int j2 = fo7.j("test.aiidphoto.resp.code", -1);
        kg8.c("AiIdPhotoSheet", 3, new t50(i, j2));
        if (j2 == -1) {
            j2 = i;
        }
        kg8.c("AiIdPhotoSheet", 3, new b(i, j2));
        mk4.f7211a.getClass();
        if (mk4.e || mk4.f) {
            mk4.b(ColorSpace.get(ColorSpace.Named.DISPLAY_P3), bitmap);
        }
        if (!bi8.f2380a || fo7.j("test.aiidphoto.resp.code", -1) == -1) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (!m50.g0(j2, m50)) {
                m50.f0(j2, m50);
            } else if (s6o.j()) {
                m50.k0(bitmap, vy4, j2);
            } else {
                t3c.a().post(new k50(m50, bitmap, vy4, j2));
            }
        } else if (s6o.j()) {
            m50.k0(bitmap, vy4, i);
        } else {
            t3c.a().post(new k50(m50, bitmap, vy4, i));
        }
    }
}
