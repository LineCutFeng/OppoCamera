package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.c;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: RequestBuilder.java */
/* loaded from: classes5.dex */
public final class qui<TranscodeType> extends su1<qui<TranscodeType>> {
    public final Context A;
    public final fvi B;
    public final Class<TranscodeType> C;
    public final c D;
    @NonNull
    public evm<?, ? super TranscodeType> E;
    @Nullable
    public Object F;
    @Nullable
    public ArrayList G;
    @Nullable
    public qui<TranscodeType> H;
    @Nullable
    public qui<TranscodeType> O;
    public final boolean P = true;
    public boolean Q;
    public boolean R;

    /* compiled from: RequestBuilder.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9177a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Priority.values().length];
            b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f9177a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9177a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9177a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9177a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9177a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9177a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9177a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9177a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        lvi lvi = (lvi) new lvi().e(cl5.b).o(Priority.LOW).u();
    }

    @SuppressLint({"CheckResult"})
    public qui(@NonNull com.bumptech.glide.a aVar, fvi fvi, Class<TranscodeType> cls, Context context) {
        lvi lvi;
        this.B = fvi;
        this.C = cls;
        this.A = context;
        Map<Class<?>, evm<?, ?>> map = fvi.f4297a.c.f;
        aw8 aw8 = map.get(cls);
        if (aw8 == null) {
            for (Map.Entry<Class<?>, evm<?, ?>> entry : map.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    aw8 = (evm<?, ? super TranscodeType>) entry.getValue();
                }
            }
        }
        this.E = (evm<?, ? super TranscodeType>) (aw8 == null ? c.k : aw8);
        this.D = aVar.c;
        Iterator<evi<Object>> it = fvi.i.iterator();
        while (it.hasNext()) {
            z(it.next());
        }
        synchronized (fvi) {
            lvi = fvi.j;
        }
        A(lvi);
    }

    @NonNull
    @CheckResult
    public final qui<TranscodeType> A(@NonNull su1<?> su1) {
        im5.b(su1);
        return (qui) super.a(su1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v0, resolved type: com.bumptech.glide.request.a */
    /* JADX DEBUG: Multi-variable search result rejected for r9v3, resolved type: com.bumptech.glide.request.b */
    /* JADX DEBUG: Multi-variable search result rejected for r14v1, resolved type: com.bumptech.glide.request.a */
    /* JADX DEBUG: Multi-variable search result rejected for r14v2, resolved type: com.bumptech.glide.request.a */
    /* JADX WARN: Multi-variable type inference failed */
    public final mui B(int i, int i2, Priority priority, evm evm, su1 su1, @Nullable RequestCoordinator requestCoordinator, @Nullable dvi dvi, osl osl, Object obj, Executor executor) {
        com.bumptech.glide.request.a aVar;
        RequestCoordinator requestCoordinator2;
        isk isk;
        int i3;
        Priority priority2;
        int i4;
        int i5;
        if (this.O != null) {
            requestCoordinator2 = new com.bumptech.glide.request.a(obj, requestCoordinator);
            aVar = requestCoordinator2;
        } else {
            aVar = 0;
            requestCoordinator2 = requestCoordinator;
        }
        qui<TranscodeType> qui = this.H;
        if (qui == null) {
            isk = G(i, i2, priority, evm, su1, requestCoordinator2, dvi, osl, obj, executor);
        } else if (!this.R) {
            evm<?, ? super TranscodeType> evm2 = qui.P ? evm : qui.E;
            if (su1.i(qui.f10078a, 8)) {
                priority2 = this.H.d;
            } else {
                int i6 = a.b[priority.ordinal()];
                if (i6 == 1) {
                    priority2 = Priority.NORMAL;
                } else if (i6 == 2) {
                    priority2 = Priority.HIGH;
                } else if (i6 == 3 || i6 == 4) {
                    priority2 = Priority.IMMEDIATE;
                } else {
                    throw new IllegalArgumentException("unknown priority: " + this.d);
                }
            }
            qui<TranscodeType> qui2 = this.H;
            int i7 = qui2.k;
            int i8 = qui2.j;
            if (l9n.h(i, i2)) {
                qui<TranscodeType> qui3 = this.H;
                if (!l9n.h(qui3.k, qui3.j)) {
                    int i9 = su1.k;
                    i4 = su1.j;
                    i5 = i9;
                    b bVar = new b(obj, requestCoordinator2);
                    isk G = G(i, i2, priority, evm, su1, bVar, dvi, osl, obj, executor);
                    this.R = true;
                    qui<TranscodeType> qui4 = this.H;
                    mui B = qui4.B(i5, i4, priority2, evm2, qui4, bVar, dvi, osl, obj, executor);
                    this.R = false;
                    bVar.c = G;
                    bVar.d = B;
                    isk = bVar;
                }
            }
            i4 = i8;
            i5 = i7;
            b bVar = new b(obj, requestCoordinator2);
            isk G = G(i, i2, priority, evm, su1, bVar, dvi, osl, obj, executor);
            this.R = true;
            qui<TranscodeType> qui4 = this.H;
            mui B = qui4.B(i5, i4, priority2, evm2, qui4, bVar, dvi, osl, obj, executor);
            this.R = false;
            bVar.c = G;
            bVar.d = B;
            isk = bVar;
        } else {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        if (aVar == 0) {
            return isk;
        }
        qui<TranscodeType> qui5 = this.O;
        int i10 = qui5.k;
        int i11 = qui5.j;
        if (l9n.h(i, i2)) {
            qui<TranscodeType> qui6 = this.O;
            if (!l9n.h(qui6.k, qui6.j)) {
                int i12 = su1.k;
                i3 = su1.j;
                i10 = i12;
                qui<TranscodeType> qui7 = this.O;
                mui B2 = qui7.B(i10, i3, qui7.d, qui7.E, qui7, aVar, dvi, osl, obj, executor);
                aVar.c = isk;
                aVar.d = B2;
                return aVar;
            }
        }
        i3 = i11;
        qui<TranscodeType> qui7 = this.O;
        mui B2 = qui7.B(i10, i3, qui7.d, qui7.E, qui7, aVar, dvi, osl, obj, executor);
        aVar.c = isk;
        aVar.d = B2;
        return aVar;
    }

    @CheckResult
    /* renamed from: C */
    public final qui<TranscodeType> clone() {
        qui<TranscodeType> qui = (qui) super.clone();
        qui.E = qui.E.clone();
        if (qui.G != null) {
            qui.G = new ArrayList(qui.G);
        }
        qui<TranscodeType> qui2 = qui.H;
        if (qui2 != null) {
            qui.H = qui2.clone();
        }
        qui<TranscodeType> qui3 = qui.O;
        if (qui3 != null) {
            qui.O = qui3.clone();
        }
        return qui;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0083  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.vmn<android.widget.ImageView, TranscodeType> D(@androidx.annotation.NonNull android.widget.ImageView r5) {
        /*
            r4 = this;
            com.oplus.aiunit.vision.l9n.a()
            com.oplus.aiunit.vision.im5.b(r5)
            int r0 = r4.f10078a
            r1 = 2048(0x800, float:2.87E-42)
            boolean r0 = com.oplus.aiunit.vision.su1.i(r0, r1)
            if (r0 != 0) goto L_0x006b
            boolean r0 = r4.n
            if (r0 == 0) goto L_0x006b
            android.widget.ImageView$ScaleType r0 = r5.getScaleType()
            if (r0 == 0) goto L_0x006b
            int[] r0 = com.oplus.aiunit.vision.qui.a.f9177a
            android.widget.ImageView$ScaleType r1 = r5.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 0
            switch(r0) {
                case 1: goto L_0x005b;
                case 2: goto L_0x004b;
                case 3: goto L_0x003b;
                case 4: goto L_0x003b;
                case 5: goto L_0x003b;
                case 6: goto L_0x002b;
                default: goto L_0x002a;
            }
        L_0x002a:
            goto L_0x006b
        L_0x002b:
            com.oplus.aiunit.vision.qui r0 = r4.clone()
            com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$c r2 = com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.b
            com.oplus.aiunit.vision.i93 r3 = new com.oplus.aiunit.vision.i93
            r3.<init>()
            com.oplus.aiunit.vision.su1 r0 = r0.p(r2, r3, r1)
            goto L_0x006c
        L_0x003b:
            com.oplus.aiunit.vision.qui r0 = r4.clone()
            com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$e r2 = com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.f1263a
            com.oplus.aiunit.vision.a28 r3 = new com.oplus.aiunit.vision.a28
            r3.<init>()
            com.oplus.aiunit.vision.su1 r0 = r0.p(r2, r3, r1)
            goto L_0x006c
        L_0x004b:
            com.oplus.aiunit.vision.qui r0 = r4.clone()
            com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$c r2 = com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.b
            com.oplus.aiunit.vision.i93 r3 = new com.oplus.aiunit.vision.i93
            r3.<init>()
            com.oplus.aiunit.vision.su1 r0 = r0.p(r2, r3, r1)
            goto L_0x006c
        L_0x005b:
            com.oplus.aiunit.vision.qui r0 = r4.clone()
            com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$d r1 = com.bumptech.glide.load.resource.bitmap.DownsampleStrategy.c
            com.oplus.aiunit.vision.h93 r2 = new com.oplus.aiunit.vision.h93
            r2.<init>()
            com.oplus.aiunit.vision.su1 r0 = r0.j(r1, r2)
            goto L_0x006c
        L_0x006b:
            r0 = r4
        L_0x006c:
            com.bumptech.glide.c r1 = r4.D
            com.oplus.aiunit.vision.vxb r1 = r1.c
            r1.getClass()
            java.lang.Class<android.graphics.Bitmap> r1 = android.graphics.Bitmap.class
            java.lang.Class<TranscodeType> r2 = r4.C
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0083
            com.oplus.aiunit.vision.m42 r1 = new com.oplus.aiunit.vision.m42
            r1.<init>(r5)
            goto L_0x0090
        L_0x0083:
            java.lang.Class<android.graphics.drawable.Drawable> r1 = android.graphics.drawable.Drawable.class
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L_0x0097
            com.oplus.aiunit.vision.yv5 r1 = new com.oplus.aiunit.vision.yv5
            r1.<init>(r5)
        L_0x0090:
            com.oplus.aiunit.vision.nd7$a r5 = com.oplus.aiunit.vision.nd7.f7559a
            r2 = 0
            r4.E(r1, r2, r0, r5)
            return r1
        L_0x0097:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Unhandled class: "
            r5.<init>(r0)
            r5.append(r2)
            java.lang.String r0 = ", try .as*(Class).transcode(ResourceTranscoder)"
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qui.D(android.widget.ImageView):com.oplus.aiunit.vision.vmn");
    }

    public final void E(@NonNull osl osl, @Nullable dvi dvi, su1 su1, Executor executor) {
        boolean z;
        im5.b(osl);
        if (this.Q) {
            Object obj = new Object();
            evm<?, ? super TranscodeType> evm = this.E;
            mui B = B(su1.k, su1.j, su1.d, evm, su1, null, dvi, osl, obj, executor);
            mui a2 = osl.a();
            if (B.f(a2)) {
                if (su1.i || !a2.isComplete()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    im5.b(a2);
                    if (!a2.isRunning()) {
                        a2.i();
                        return;
                    }
                    return;
                }
            }
            this.B.d(osl);
            osl.b(B);
            fvi fvi = this.B;
            synchronized (fvi) {
                fvi.f.f9151a.add(osl);
                nvi nvi = fvi.d;
                nvi.f7794a.add(B);
                if (!nvi.c) {
                    B.i();
                } else {
                    B.clear();
                    if (Log.isLoggable("RequestTracker", 2)) {
                        Log.v("RequestTracker", "Paused, delaying request");
                    }
                    nvi.b.add(B);
                }
            }
            return;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @NonNull
    public final qui<TranscodeType> F(@Nullable Object obj) {
        if (this.v) {
            return clone().F(obj);
        }
        this.F = obj;
        this.Q = true;
        q();
        return this;
    }

    public final isk G(int i, int i2, Priority priority, evm evm, su1 su1, RequestCoordinator requestCoordinator, dvi dvi, osl osl, Object obj, Executor executor) {
        Context context = this.A;
        Object obj2 = this.F;
        Class<TranscodeType> cls = this.C;
        ArrayList arrayList = this.G;
        c cVar = this.D;
        return new isk(context, cVar, obj, obj2, cls, su1, i, i2, priority, osl, dvi, arrayList, requestCoordinator, cVar.g, evm.f3866a, executor);
    }

    @NonNull
    public final void H() {
        dvi dvi = new dvi();
        E(dvi, dvi, this, nd7.b);
    }

    @Override // com.oplus.aiunit.vision.su1
    @NonNull
    @CheckResult
    public final su1 a(@NonNull su1 su1) {
        im5.b(su1);
        return (qui) super.a(su1);
    }

    @Override // com.oplus.aiunit.vision.su1, java.lang.Object
    public final boolean equals(Object obj) {
        if (obj instanceof qui) {
            qui qui = (qui) obj;
            if (super.equals(qui)) {
                if (Objects.equals(this.C, qui.C) && this.E.equals(qui.E) && Objects.equals(this.F, qui.F) && Objects.equals(this.G, qui.G) && Objects.equals(this.H, qui.H) && Objects.equals(this.O, qui.O) && this.P == qui.P && this.Q == qui.Q) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.su1, java.lang.Object
    public final int hashCode() {
        return l9n.g(l9n.g(l9n.f(l9n.f(l9n.f(l9n.f(l9n.f(l9n.f(l9n.f(super.hashCode(), this.C), this.E), this.F), this.G), this.H), this.O), null), this.P), this.Q);
    }

    @NonNull
    @CheckResult
    public final qui<TranscodeType> z(@Nullable evi<TranscodeType> evi) {
        if (this.v) {
            return clone().z(evi);
        }
        if (evi != null) {
            if (this.G == null) {
                this.G = new ArrayList();
            }
            this.G.add(evi);
        }
        q();
        return this;
    }
}
