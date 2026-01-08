package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalImageRequest.kt */
/* loaded from: classes8.dex */
public final class zvb extends pra {
    public final uvb o;
    public final WeakReference<uvb> p;

    /* compiled from: LocalImageRequest.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<dsa> {
        final /* synthetic */ fcb $jc;
        final /* synthetic */ zvb $this_runCatching;
        final /* synthetic */ zvb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zvb zvb, zvb zvb2, fcb fcb) {
            super(0);
            this.$this_runCatching = zvb;
            this.this$0 = zvb2;
            this.$jc = fcb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dsa invoke() {
            dsa a2;
            if ((!m6m.j(this.$this_runCatching.c.f9686a) && !m6m.h(this.$this_runCatching.c.f9686a)) || !qf0.b(this.$this_runCatching.o.b)) {
                return zvb.super.e(this.$jc);
            }
            fue fue = this.$this_runCatching.o.b;
            Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
            zvb zvb = this.this$0;
            fcb fcb = this.$jc;
            synchronized (fue) {
                a2 = zvb.super.e(fcb);
            }
            return a2;
        }
    }

    /* compiled from: LocalImageRequest.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ zvb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zvb zvb) {
            super(0);
            this.this$0 = zvb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDecodeOriginal. can't decode original. skip. id=" + this.this$0.d.F() + ", requestFlags=" + this.this$0.f;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zvb(Context context, t5o t5o, rxi rxi, uvb uvb) {
        super(context, t5o, rxi, uvb, 0, 48);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(uvb, "localImage");
        this.o = uvb;
        this.p = new WeakReference<>(uvb);
    }

    @Override // com.oplus.aiunit.vision.pra
    /* renamed from: a */
    public final dsa e(fcb fcb) {
        Object obj;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl((dsa) qi8.b("LocalImageRequest " + this.o.b, new a(this, this, fcb)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.o("LocalImageRequest", "call: ", r3);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (dsa) obj;
    }

    @Override // com.oplus.aiunit.vision.pra
    public final dsa c(fcb fcb, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        dsa dsa = null;
        if ((this.f & 8) == 8) {
            kg8.i("LocalImageRequest", new b(this), 2);
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = w85.f11599a;
        String valueOf = String.valueOf(this.o.g);
        int e = m6m.e(i);
        if (this.o.b0 == null) {
            z = true;
        } else {
            z = false;
        }
        uvb uvb = this.p.get();
        if (uvb == null) {
            return null;
        }
        String str = uvb.o;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            if (t0d.f(str)) {
                int i2 = uvb.x;
                int i3 = uvb.y;
                if (i2 <= 0 || i3 <= 0 || i2 * i3 >= 16000000) {
                    w85.k(this.f8626a, this.o.e(), options);
                    i2 = options.outWidth;
                    i3 = options.outHeight;
                }
                if (i2 > 0 && i3 > 0 && i2 * i3 < 16000000) {
                    synchronized (this.p) {
                        if (!fcb.isCancelled()) {
                            dsa = q64.e(fcb, uvb.j, valueOf, options, e, i, this.o.Z(i), uvb.m, z);
                        }
                    }
                    return dsa;
                }
            }
        }
        if (!ps7.g()) {
            return q64.e(fcb, uvb.j, valueOf, options, e, i, this.o.Z(i), uvb.m, z);
        }
        uvb uvb2 = this.o;
        if (q64.l(this.f8626a, (long) uvb2.x, (long) uvb2.y, uvb2.j, valueOf)) {
            kg8.e("LocalImageRequest", "isInterceptDecode so return", null);
            return null;
        } else if (!kni.c(uvb.o)) {
            return q64.e(fcb, uvb.j, valueOf, options, e, i, this.o.Z(i), uvb.m, z);
        } else {
            String str2 = uvb.j;
            boolean Z = this.o.Z(i);
            long j = uvb.m;
            ParcelFileDescriptor i4 = q64.i(str2, valueOf);
            if (i4 == null) {
                return null;
            }
            return q64.c(fcb, i4, options, e, i, str2, true, Z, j, z);
        }
    }
}
