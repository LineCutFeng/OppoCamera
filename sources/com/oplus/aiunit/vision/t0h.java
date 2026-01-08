package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.LongSparseArray;
import com.oplus.aiunit.vision.w42;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoTileAdapter.kt */
@SourceDebugExtension({"SMAP\nPhotoTileAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTileAdapter.kt\ncom/oplus/gallery/business/contentloading/loader/tile/PhotoTileAdapter\n+ 2 LongSparseArray.kt\nandroidx/core/util/LongSparseArrayKt\n*L\n1#1,270:1\n104#2,4:271\n*S KotlinDebug\n*F\n+ 1 PhotoTileAdapter.kt\ncom/oplus/gallery/business/contentloading/loader/tile/PhotoTileAdapter\n*L\n201#1:271,4\n*E\n"})
/* loaded from: classes8.dex */
public final class t0h implements c7m, goa<a9m> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10167a;
    public final plc b;
    public final qja c;
    public Bitmap d;
    public final w42.b e;
    public final boolean f;
    public final o4a g;
    public final t5o h;
    public final CoroutineScope i;
    public final Function0<Unit> j;
    public final boolean k;
    public boolean m;
    public int l = -1;
    public final LinkedBlockingQueue n = new LinkedBlockingQueue();
    public final LongSparseArray<a9m> o = new LongSparseArray<>();
    public final d7m<e7m> p = new d7m<>();

    /* compiled from: PhotoTileAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $this_apply;
        final /* synthetic */ t0h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t0h t0h, int i) {
            super(0);
            this.this$0 = t0h;
            this.$this_apply = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getImageHeight] id=" + this.this$0.b.f8553a + ", imgHeight=" + this.$this_apply;
        }
    }

    /* compiled from: PhotoTileAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $this_apply;
        final /* synthetic */ t0h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(t0h t0h, int i) {
            super(0);
            this.this$0 = t0h;
            this.$this_apply = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getImageWidth] id=" + this.this$0.b.f8553a + ", imgWidth=" + this.$this_apply;
        }
    }

    public t0h(Context context, plc plc, qja qja, Bitmap bitmap, w42.b bVar, boolean z, o4a o4a, iwh iwh, CoroutineScope coroutineScope, c9m c9m) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(plc, "mediaInfo");
        Intrinsics.checkNotNullParameter(qja, "regionDecoder");
        Intrinsics.checkNotNullParameter(bVar, "tileBitmapPool");
        Intrinsics.checkNotNullParameter(iwh, "session");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(c9m, "onTaskChanged");
        this.f10167a = context;
        this.b = plc;
        this.c = qja;
        this.d = bitmap;
        this.e = bVar;
        this.f = z;
        this.g = o4a;
        this.h = iwh;
        this.i = coroutineScope;
        this.j = c9m;
        this.k = plc.e;
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final int a() {
        int height = this.c.getHeight();
        if (height <= 0) {
            kg8.P("PhotoTileAdapter", null, new a(this, height), 2);
        }
        return height;
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final int b() {
        int width = this.c.getWidth();
        if (width <= 0) {
            kg8.P("PhotoTileAdapter", null, new b(this, width), 2);
        }
        return width;
    }

    @Override // com.oplus.aiunit.vision.goa
    public final a9m c() {
        return (a9m) this.n.poll();
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final int d() {
        int i = this.l;
        if (i != -1) {
            return i;
        }
        return this.b.c;
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final d7m<e7m> e() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final int f() {
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            return bitmap.getHeight();
        }
        return 960;
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final int g() {
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            return bitmap.getWidth();
        }
        return 960;
    }

    @Override // com.oplus.aiunit.vision.goa
    public final boolean isEmpty() {
        return this.n.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final void j(n8m n8m) {
        Unit unit;
        double d;
        Intrinsics.checkNotNullParameter(n8m, "holder");
        Rect rect = n8m.f7491a;
        long j = (((((long) rect.left) << 16) | ((long) rect.top)) << 16) | ((long) n8m.b);
        a9m a9m = this.o.get(j);
        if (a9m != null) {
            Bitmap bitmap = a9m.c;
            if (!Intrinsics.areEqual(n8m.f, bitmap)) {
                n8m.f = bitmap;
                Function2<? super Rect, ? super Integer, Unit> function2 = n8m.e;
                if (function2 != null) {
                    function2.invoke(n8m.f7491a, Integer.valueOf(n8m.b));
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            double d2 = 0.0d;
            if (n8m.c == 0) {
                d = 0.0d;
            } else {
                d = ((double) n8m.f7491a.width()) / ((double) n8m.c);
            }
            if (n8m.c != 0) {
                d2 = ((double) n8m.f7491a.height()) / ((double) n8m.c);
            }
            a9m a9m2 = new a9m(this.f10167a, this.c, new n7m(this.b, n8m.c, n8m.d, n8m.b, new Rect(n8m.f7491a.left - MathKt.roundToInt(((double) n8m.d.left) * d), n8m.f7491a.top - MathKt.roundToInt(((double) n8m.d.top) * d2), MathKt.roundToInt(((double) n8m.d.right) * d) + n8m.f7491a.right, MathKt.roundToInt(((double) n8m.d.bottom) * d2) + n8m.f7491a.bottom), this.f, this.g), this.b.f8553a, this.e, this.i, this.h, n8m);
            this.o.put(j, a9m2);
            this.n.offer(a9m2);
            this.j.invoke();
        }
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final void k(n8m n8m) {
        Intrinsics.checkNotNullParameter(n8m, "holder");
        Rect rect = n8m.f7491a;
        long j = (((((long) rect.left) << 16) | ((long) rect.top)) << 16) | ((long) n8m.b);
        LongSparseArray<a9m> longSparseArray = this.o;
        a9m a9m = longSparseArray.get(j);
        if (a9m != null) {
            this.n.remove(a9m);
            longSparseArray.remove(j);
            a9m.j();
        }
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final Bitmap l() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final void m() {
        e().a(b7m.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final void n() {
        e().a(a7m.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final void release() {
        kg8.e("PhotoTileAdapter", "release, id=" + this.b.f8553a, null);
        LongSparseArray<a9m> longSparseArray = this.o;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            longSparseArray.keyAt(i);
            longSparseArray.valueAt(i).j();
        }
        longSparseArray.clear();
        this.n.clear();
        this.c.b();
        w42.g(this.d);
        this.d = null;
        this.m = true;
    }

    public final String toString() {
        return "PhotoTileAdapter@" + hashCode() + "(path=" + this.b.f8553a + ')';
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final void h() {
    }

    @Override // com.oplus.aiunit.vision.c7m
    public final void i() {
    }
}
