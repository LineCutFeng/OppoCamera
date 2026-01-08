package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.OptIn;
import com.oplus.aiunit.vision.q91;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveDrawableLoader.kt */
@SourceDebugExtension({"SMAP\nOliveDrawableLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/OliveDrawableLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,666:1\n1#2:667\n29#3:668\n29#3:670\n81#4:669\n81#4:671\n46#5,3:672\n46#5,3:675\n46#5,3:678\n46#5,3:681\n46#5,3:684\n46#5,3:687\n46#5,3:690\n46#5,3:693\n*S KotlinDebug\n*F\n+ 1 OliveDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/OliveDrawableLoader\n*L\n425#1:668\n433#1:670\n425#1:669\n433#1:671\n488#1:672,3\n489#1:675,3\n495#1:678,3\n498#1:681,3\n516#1:684,3\n517#1:687,3\n518#1:690,3\n519#1:693,3\n*E\n"})
/* loaded from: classes8.dex */
public final class zxd extends ts4<Drawable> {
    public static final List<String> v = CollectionsKt.listOf((Object[]) new String[]{"TBL_CUSTOM_EFFECT_TRANSFORM", "TBL_FRAME_FILL_EFFECT", "TBL_CROP_EFFECT"});
    public final ts4<Drawable> g;
    public final ts4<Drawable> h;
    public final etb i;
    public final Lazy l;
    public final Lazy n;
    public final Lazy p;
    public final Lazy r;
    public final Lazy j = LazyKt.lazy(syd.INSTANCE);
    public final Lazy k = LazyKt.lazy(qyd.INSTANCE);
    public final Lazy m = LazyKt.lazy(new lyd(this));
    public final Lazy o = LazyKt.lazy(new uyd(this));
    public final Lazy q = LazyKt.lazy(new myd(this));
    public final Lazy s = LazyKt.lazy(new nyd(this));
    public final Lazy t = LazyKt.lazy(tyd.INSTANCE);
    public final cy2 u = new cy2();

    /* compiled from: OliveDrawableLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f13177a;
        public final int b;
        public final float c;
        public final String d;

        public a(String str, int i, int i2, float f) {
            Intrinsics.checkNotNullParameter(str, "codecType");
            this.f13177a = i;
            this.b = i2;
            this.c = f;
            this.d = str;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13177a == (aVar = (a) obj).f13177a && this.b == aVar.b && Float.compare(this.c, aVar.c) == 0 && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + ym4.a(this.c, l65.a(this.b, Integer.hashCode(this.f13177a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OliveVideoDependInfo(width=");
            sb.append(this.f13177a);
            sb.append(", height=");
            sb.append(this.b);
            sb.append(", fps=");
            sb.append(this.c);
            sb.append(", codecType=");
            return q15.a(sb, this.d, ')');
        }
    }

    /* compiled from: OliveDrawableLoader.kt */
    @SourceDebugExtension({"SMAP\nOliveDrawableLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/OliveDrawableLoader$onCreateLoadJob$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,666:1\n17#2,6:667\n17#2,6:676\n1#3:673\n29#4:674\n81#5:675\n*S KotlinDebug\n*F\n+ 1 OliveDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/OliveDrawableLoader$onCreateLoadJob$1\n*L\n199#1:667,6\n246#1:676,6\n222#1:674\n222#1:675\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b implements ecb<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final ecb<Drawable> f13178a;
        public final ecb<Drawable> b;
        public final /* synthetic */ zxd c;

        public b(zxd zxd) {
            this.c = zxd;
            this.f13178a = zxd.g.c();
            this.b = zxd.h.c();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Removed duplicated region for block: B:95:0x01b3  */
        /* JADX WARNING: Removed duplicated region for block: B:98:0x01bf  */
        @Override // com.oplus.aiunit.vision.ecb
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final android.graphics.drawable.Drawable e(com.oplus.aiunit.vision.fcb r18) {
            /*
            // Method dump skipped, instructions count: 451
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zxd.b.e(com.oplus.aiunit.vision.fcb):java.lang.Object");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zxd(qlc qlc, iwh iwh, CoroutineScope coroutineScope, ts4 ts4, ts4 ts42, etb etb, q91.d dVar) {
        super(qlc, iwh, coroutineScope, dVar);
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(ts4, "coverLoader");
        Intrinsics.checkNotNullParameter(ts42, "videoLoader");
        Intrinsics.checkNotNullParameter(dVar, "futureListener");
        this.g = ts4;
        this.h = ts42;
        this.i = etb;
        this.l = LazyKt.lazy(new vyd(qlc));
        this.n = LazyKt.lazy(new pyd(this, qlc));
        this.p = LazyKt.lazy(new oyd(this, qlc));
        this.r = LazyKt.lazy(new ryd(this, qlc));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004b, code lost:
        if (r10 != false) goto L_0x004f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void e(com.oplus.aiunit.vision.zxd r16, com.oplus.aiunit.vision.jy6 r17, com.oplus.aiunit.vision.lpd r18, java.lang.String r19, android.graphics.drawable.Drawable r20) {
        /*
        // Method dump skipped, instructions count: 513
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zxd.e(com.oplus.aiunit.vision.zxd, com.oplus.aiunit.vision.jy6, com.oplus.aiunit.vision.lpd, java.lang.String, android.graphics.drawable.Drawable):void");
    }

    public static final boolean f(zxd zxd) {
        return ((Boolean) zxd.k.getValue()).booleanValue();
    }

    public static final boolean g(zxd zxd) {
        return ((Boolean) zxd.l.getValue()).booleanValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00a8, code lost:
        if (r3 != false) goto L_0x00ac;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void h(com.oplus.aiunit.vision.zxd r9, com.oplus.aiunit.vision.lpd r10, java.lang.String r11) {
        /*
            android.graphics.RectF r0 = r10.p()
            android.graphics.RectF r1 = r10.j()
            kotlin.Lazy r2 = r9.s
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r3 = 4
            r4 = 3
            java.lang.String r5 = "OliveDrawableLoader"
            r6 = 0
            r7 = 1
            r8 = 0
            if (r2 != 0) goto L_0x0023
            com.oplus.aiunit.vision.gzd r11 = com.oplus.aiunit.vision.gzd.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r5, r4, r6, r11, r3)
            goto L_0x0047
        L_0x0023:
            if (r11 != 0) goto L_0x002b
            com.oplus.aiunit.vision.hzd r11 = com.oplus.aiunit.vision.hzd.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r5, r4, r6, r11, r3)
            goto L_0x0047
        L_0x002b:
            if (r0 == 0) goto L_0x0035
            boolean r11 = r0.isEmpty()
            if (r11 != 0) goto L_0x0035
            r11 = r7
            goto L_0x0036
        L_0x0035:
            r11 = r8
        L_0x0036:
            if (r11 == 0) goto L_0x0047
            if (r1 == 0) goto L_0x0042
            boolean r11 = r1.isEmpty()
            if (r11 != 0) goto L_0x0042
            r11 = r7
            goto L_0x0043
        L_0x0042:
            r11 = r8
        L_0x0043:
            if (r11 == 0) goto L_0x0047
            r11 = r7
            goto L_0x0048
        L_0x0047:
            r11 = r8
        L_0x0048:
            com.oplus.aiunit.vision.qlc r0 = r9.f10488a
            if (r11 == 0) goto L_0x007f
            int r11 = com.oplus.aiunit.vision.m6m.b()
            android.graphics.RectF r1 = r10.j()
            if (r1 != 0) goto L_0x005b
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
        L_0x005b:
            float r2 = r1.width()
            float r1 = r1.height()
            float r1 = java.lang.Math.min(r2, r1)
            r2 = 1148190720(0x44700000, float:960.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L_0x006e
            r11 = 7
        L_0x006e:
            com.oplus.aiunit.vision.wyd r1 = new com.oplus.aiunit.vision.wyd
            r1.<init>(r0)
            com.oplus.aiunit.vision.xyd r2 = new com.oplus.aiunit.vision.xyd
            r2.<init>(r0, r11, r9)
            java.lang.Object r11 = com.oplus.aiunit.vision.qi8.c(r1, r2)
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            goto L_0x0080
        L_0x007f:
            r11 = r6
        L_0x0080:
            if (r11 != 0) goto L_0x00c3
            android.graphics.RectF r1 = r10.p()
            android.graphics.RectF r2 = r10.j()
            boolean r3 = r10.b()
            if (r1 == 0) goto L_0x0098
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0098
            r1 = r7
            goto L_0x0099
        L_0x0098:
            r1 = r8
        L_0x0099:
            if (r1 == 0) goto L_0x00ab
            if (r2 == 0) goto L_0x00a5
            boolean r1 = r2.isEmpty()
            if (r1 != r7) goto L_0x00a5
            r1 = r7
            goto L_0x00a6
        L_0x00a5:
            r1 = r8
        L_0x00a6:
            if (r1 == 0) goto L_0x00ab
            if (r3 == 0) goto L_0x00ab
            goto L_0x00ac
        L_0x00ab:
            r7 = r8
        L_0x00ac:
            if (r7 == 0) goto L_0x00c3
            int r1 = com.oplus.aiunit.vision.m6m.b()
            com.oplus.aiunit.vision.wyd r2 = new com.oplus.aiunit.vision.wyd
            r2.<init>(r0)
            com.oplus.aiunit.vision.xyd r3 = new com.oplus.aiunit.vision.xyd
            r3.<init>(r0, r1, r9)
            java.lang.Object r9 = com.oplus.aiunit.vision.qi8.c(r2, r3)
            r6 = r9
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
        L_0x00c3:
            r10.e = r11
            r10.d = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zxd.h(com.oplus.aiunit.vision.zxd, com.oplus.aiunit.vision.lpd, java.lang.String):void");
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:139:0x026e */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Boolean] */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005a, code lost:
        if (r4 != null) goto L_0x00a1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0153  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x015b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.lpd i(com.oplus.aiunit.vision.zxd r14, com.oplus.aiunit.vision.qlc r15) {
        /*
        // Method dump skipped, instructions count: 676
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zxd.i(com.oplus.aiunit.vision.zxd, com.oplus.aiunit.vision.qlc):com.oplus.aiunit.vision.lpd");
    }

    @Override // com.oplus.aiunit.vision.ts4
    @OptIn(markerClass = {UnstableApi.class})
    public final ecb<Drawable> c() {
        return new b(this);
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final void d() {
        this.u.a();
    }

    public final boolean j() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }
}
