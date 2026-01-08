package com.oplus.gallery.business_lib.timeline.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.icu.text.DateFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.format.DateUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.core.util.Pools;
import com.baidu.platform.comapi.map.MapController;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.afi;
import com.oplus.aiunit.vision.c2b;
import com.oplus.aiunit.vision.cdm;
import com.oplus.aiunit.vision.cy2;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.e68;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.gga;
import com.oplus.aiunit.vision.h77;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.im7;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.k5a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkl;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mtk;
import com.oplus.aiunit.vision.nbb;
import com.oplus.aiunit.vision.ntk;
import com.oplus.aiunit.vision.o5o;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r42;
import com.oplus.aiunit.vision.rcm;
import com.oplus.aiunit.vision.rfm;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.t5o;
import com.oplus.aiunit.vision.ttl;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.ub5;
import com.oplus.aiunit.vision.vam;
import com.oplus.aiunit.vision.vln;
import com.oplus.aiunit.vision.w42;
import com.oplus.aiunit.vision.w4m;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.wd8;
import com.oplus.aiunit.vision.x62;
import com.oplus.aiunit.vision.x8j;
import com.oplus.aiunit.vision.ybm;
import com.oplus.aiunit.vision.yqk;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zvk;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

/* compiled from: BaseSlidingWindow.kt */
@SourceDebugExtension({"SMAP\nBaseSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/BaseSlidingWindow\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1010:1\n197#1,2:1017\n197#1,2:1020\n33#2,3:1011\n1#3:1014\n1#3:1019\n1#3:1022\n1855#4,2:1015\n1855#4,2:1023\n*S KotlinDebug\n*F\n+ 1 BaseSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/BaseSlidingWindow\n*L\n568#1:1017,2\n608#1:1020,2\n154#1:1011,3\n568#1:1019\n608#1:1022\n479#1:1015,2\n222#1:1023,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class a {
    public static final /* synthetic */ KProperty<Object>[] A = {it1.a(a.class, "isPositiveOrder", "isPositiveOrder()Z", 0)};
    public static final C0684a z = new C0684a();

    /* renamed from: a  reason: collision with root package name */
    public final x8j f13679a;
    public Function0<? extends com.oplus.gallery.framework.abilities.data.model.a<qlc>> b;
    public com.oplus.gallery.framework.abilities.data.model.a<qlc> c;
    public final String e;
    public mtk g;
    public t5o h;
    public sla<fue> i;
    @ColorInt
    public final int l;
    public final k m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public boolean q;
    public b r;
    public final ttl<e> s;
    public final AtomicReference<vln> t;
    public final Lazy u;
    public final afi v;
    public b w;
    public boolean x;
    public final im7 y;
    public com.oplus.gallery.framework.abilities.data.model.a<qlc> d = com.oplus.gallery.framework.abilities.data.model.b.c;
    public cdm f = new h77();
    public int j = -1;
    public Bundle k = new Bundle();

    /* compiled from: BaseSlidingWindow.kt */
    /* renamed from: com.oplus.gallery.business_lib.timeline.viewmodel.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0684a {

        /* compiled from: BaseSlidingWindow.kt */
        /* renamed from: com.oplus.gallery.business_lib.timeline.viewmodel.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0685a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f13680a;

            static {
                int[] iArr = new int[TimeNodeType.values().length];
                try {
                    iArr[TimeNodeType.YEAR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TimeNodeType.MONTH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TimeNodeType.DAY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f13680a = iArr;
            }
        }

        @JvmStatic
        public static String a(long j, TimeNodeType timeNodeType) {
            String str;
            Intrinsics.checkNotNullParameter(timeNodeType, "type");
            int i = C0685a.f13680a[timeNodeType.ordinal()];
            if (i == 1) {
                String w = uam.w(new Date(j));
                Intrinsics.checkNotNullExpressionValue(w, "getYearDate(...)");
                return w;
            } else if (i == 2) {
                Date date = new Date(j);
                uam.k kVar = uam.f10726a;
                String format = DateFormat.getInstanceForSkeleton("MMM").format(date);
                Intrinsics.checkNotNullExpressionValue(format, "getMDate(...)");
                return format;
            } else if (i != 3) {
                return "";
            } else {
                uam.k kVar2 = uam.f10726a;
                Context context = null;
                if (DateUtils.isToday(j)) {
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    str = context.getResources().getString(R$string.base_today);
                } else if (uam.z(j)) {
                    Context context3 = zt4.f13129a;
                    if (context3 != null) {
                        context = context3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    str = context.getResources().getString(R$string.base_yesterday);
                } else {
                    str = DateFormat.getInstanceForSkeleton("d").format(new Date(j));
                }
                Intrinsics.checkNotNull(str);
                return str;
            }
        }
    }

    /* compiled from: BaseSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public interface b {
        d a(List<String> list, int i, CropRatio cropRatio);

        d b(List<String> list, String str, CropRatio cropRatio);
    }

    /* compiled from: BaseSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public interface c {
        d a(String str, CropRatio cropRatio);

        d b(int i, CropRatio cropRatio);
    }

    /* compiled from: BaseSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f13681a;
        public final Rect b;

        public /* synthetic */ d() {
            throw null;
        }

        public d(Bitmap bitmap, Rect rect) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.f13681a = bitmap;
            this.b = rect;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f13681a, dVar.f13681a) && Intrinsics.areEqual(this.b, dVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f13681a.hashCode() * 31;
            Rect rect = this.b;
            if (rect == null) {
                i = 0;
            } else {
                i = rect.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            return "FakeBitmapWrapper(bitmap=" + this.f13681a + ", cropRect=" + this.b + ')';
        }
    }

    /* compiled from: BaseSlidingWindow.kt */
    @SourceDebugExtension({"SMAP\nBaseSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/BaseSlidingWindow$TimeThumbnailTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1010:1\n1#2:1011\n*E\n"})
    /* loaded from: classes8.dex */
    public class e extends r42 implements IThumbTask, k5a {
        public int d;
        public final qlc e;
        public final int f;
        public final int g;
        public final String i;
        public final int j;
        public final CropRatio l;
        public d m;
        public zvk n;
        public boolean o;
        public boolean p;
        public final /* synthetic */ a q;
        public final /* synthetic */ cy2 h = new cy2();
        public final C0686a k = o();

        /* compiled from: BaseSlidingWindow.kt */
        @SourceDebugExtension({"SMAP\nBaseSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/BaseSlidingWindow$TimeThumbnailTask$BitmapLoaderJob\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1010:1\n17#2,6:1011\n29#3:1017\n81#4:1018\n*S KotlinDebug\n*F\n+ 1 BaseSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/BaseSlidingWindow$TimeThumbnailTask$BitmapLoaderJob\n*L\n831#1:1011,6\n861#1:1017\n861#1:1018\n*E\n"})
        /* renamed from: com.oplus.gallery.business_lib.timeline.viewmodel.a$e$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public class C0686a implements ecb<Bitmap> {

            /* renamed from: a  reason: collision with root package name */
            public final k5a f13682a;
            public final /* synthetic */ e b;

            /* compiled from: BaseSlidingWindow.kt */
            /* renamed from: com.oplus.gallery.business_lib.timeline.viewmodel.a$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0687a extends Lambda implements Function0<String> {
                final /* synthetic */ e this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0687a(e eVar) {
                    super(0);
                    this.this$0 = eVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "BitmapLoaderJob. call bitmap index:" + this.this$0.d + ", item:" + this.this$0.e.b;
                }
            }

            public C0686a(e eVar, k5a k5a) {
                Intrinsics.checkNotNullParameter(k5a, "cancelable");
                this.b = eVar;
                this.f13682a = k5a;
            }

            /* JADX WARNING: Removed duplicated region for block: B:76:0x01e1  */
            /* JADX WARNING: Removed duplicated region for block: B:78:0x0208  */
            /* JADX WARNING: Removed duplicated region for block: B:85:0x026e A[ORIG_RETURN, RETURN] */
            /* renamed from: a */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public android.graphics.Bitmap e(com.oplus.aiunit.vision.fcb r27) {
                /*
                // Method dump skipped, instructions count: 623
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.a.e.C0686a.e(com.oplus.aiunit.vision.fcb):android.graphics.Bitmap");
            }
        }

        /* compiled from: BaseSlidingWindow.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ e this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(e eVar) {
                super(0);
                this.this$0 = eVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "getAvailableDrawable. bitmap is recycled. itemIndex=" + this.this$0.d;
            }
        }

        /* compiled from: BaseSlidingWindow.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ e this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(e eVar) {
                super(0);
                this.this$0 = eVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onLoadComplete bitmap index:" + this.this$0.d + ", item:" + this.this$0.e.b;
            }
        }

        public e(a aVar, int i, qlc qlc, int i2, int i3) {
            rcm.b bVar;
            Bitmap bitmap;
            Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
            this.q = aVar;
            this.d = i;
            this.e = qlc;
            this.f = i2;
            this.g = i3;
            this.i = getClass().getSimpleName() + '{' + qlc.b + '}';
            this.j = m6m.a(i2, i3);
            CropRatio.Companion.getClass();
            this.l = CropRatio.b.a(((float) i2) / ((float) i3));
            Lazy lazy = rcm.f9373a;
            Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
            ConcurrentHashMap<Integer, rcm.b> concurrentHashMap = rcm.b;
            d dVar = null;
            if (concurrentHashMap != null) {
                bVar = concurrentHashMap.get(Integer.valueOf(qlc.F()));
            } else {
                bVar = null;
            }
            if (bVar != null && rcm.e(qlc, i2, i3, bVar)) {
                bitmap = bVar.d;
            } else {
                bitmap = null;
            }
            this.m = bitmap != null ? new d(bitmap, null) : dVar;
        }

        @Override // com.oplus.gallery.basebiz.task.IThumbTask
        public IThumbTask.TaskType b() {
            if (this.e.D() == 1) {
                return IThumbTask.TaskType.CLOUD;
            }
            if (this.o) {
                return IThumbTask.TaskType.LOCAL_RETRY;
            }
            return IThumbTask.TaskType.LOCAL;
        }

        @Override // com.oplus.aiunit.vision.k5a
        public final void c(gga gga) {
            this.h.c(gga);
        }

        @Override // com.oplus.aiunit.vision.coa
        public final String getId() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.r42
        public final void h() {
            if (rfm.f9454a) {
                ij8.b(new StringBuilder("TimeThumbnailTask onCancel, index:"), this.d, this.q.s(), 3);
            }
            this.h.a();
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x003d  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0059  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x006c  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00b5  */
        /* JADX WARNING: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.r42
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void i(android.graphics.Bitmap r7) {
            /*
                r6 = this;
                r0 = 0
                r6.n = r0
                if (r7 == 0) goto L_0x000f
                com.oplus.gallery.business_lib.timeline.viewmodel.a$d r1 = r6.m
                if (r1 == 0) goto L_0x000c
                r6.m = r0
                goto L_0x000f
            L_0x000c:
                android.os.SystemClock.elapsedRealtime()
            L_0x000f:
                com.oplus.gallery.business_lib.timeline.viewmodel.a r1 = r6.q
                boolean r2 = r1.x
                r3 = 3
                r4 = 0
                r5 = 1
                if (r2 != 0) goto L_0x0024
                int r2 = r6.f9270a
                if (r2 != r3) goto L_0x001e
                r2 = r5
                goto L_0x001f
            L_0x001e:
                r2 = r4
            L_0x001f:
                if (r2 == 0) goto L_0x0022
                goto L_0x0024
            L_0x0022:
                r2 = r4
                goto L_0x0025
            L_0x0024:
                r2 = r5
            L_0x0025:
                r1.x = r2
                com.oplus.gallery.business_lib.timeline.viewmodel.a r1 = r6.q
                android.os.Handler r1 = r1.n()
                if (r1 == 0) goto L_0x003a
                com.oplus.gallery.business_lib.timeline.viewmodel.a r2 = r6.q
                com.oplus.aiunit.vision.im7 r2 = r2.y
                boolean r1 = r1.hasCallbacks(r2)
                if (r1 != r5) goto L_0x003a
                goto L_0x003b
            L_0x003a:
                r5 = r4
            L_0x003b:
                if (r5 == 0) goto L_0x0042
                com.oplus.gallery.business_lib.timeline.viewmodel.a r1 = r6.q
                r1.I()
            L_0x0042:
                com.oplus.gallery.business_lib.timeline.viewmodel.a r1 = r6.q
                int r2 = r6.d
                boolean r1 = r1.v(r2)
                if (r1 == 0) goto L_0x0055
                com.oplus.gallery.business_lib.timeline.viewmodel.a r1 = r6.q
                com.oplus.gallery.business_lib.timeline.viewmodel.b r2 = r1.r
                if (r2 == 0) goto L_0x0055
                r2.invoke(r1)
            L_0x0055:
                boolean r1 = com.oplus.aiunit.vision.rfm.f9454a
                if (r1 == 0) goto L_0x0068
                com.oplus.gallery.business_lib.timeline.viewmodel.a r1 = r6.q
                java.lang.String r1 = r1.s()
                com.oplus.gallery.business_lib.timeline.viewmodel.a$e$c r2 = new com.oplus.gallery.business_lib.timeline.viewmodel.a$e$c
                r2.<init>(r6)
                r5 = 2
                com.oplus.aiunit.vision.kg8.i(r1, r2, r5)
            L_0x0068:
                boolean r1 = r6.o
                if (r1 == 0) goto L_0x00b3
                com.oplus.gallery.business_lib.timeline.viewmodel.a r1 = r6.q
                java.lang.String r1 = r1.s()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r5 = "onLoadComplete. low resolution, retry, index: "
                r2.<init>(r5)
                int r5 = r6.d
                r2.append(r5)
                java.lang.String r5 = ", path:"
                r2.append(r5)
                com.oplus.aiunit.vision.qlc r5 = r6.e
                com.oplus.aiunit.vision.fue r5 = r5.b
                r2.append(r5)
                java.lang.String r2 = r2.toString()
                com.oplus.aiunit.vision.kg8.b(r1, r3, r2)
                if (r7 == 0) goto L_0x009a
                com.oplus.gallery.business_lib.timeline.viewmodel.a$d r1 = new com.oplus.gallery.business_lib.timeline.viewmodel.a$d
                r1.<init>(r7, r0)
                r0 = r1
            L_0x009a:
                r6.m = r0
                monitor-enter(r6)
                boolean r0 = r6.g()     // Catch: all -> 0x00b0
                if (r0 == 0) goto L_0x00a5
                r6.f9270a = r4     // Catch: all -> 0x00b0
            L_0x00a5:
                monitor-exit(r6)
                com.oplus.gallery.business_lib.timeline.viewmodel.a r0 = r6.q
                com.oplus.aiunit.vision.ttl<com.oplus.gallery.business_lib.timeline.viewmodel.a$e> r0 = r0.s
                int r1 = r6.d
                r0.a(r1, r6)
                goto L_0x00b3
            L_0x00b0:
                r7 = move-exception
                monitor-exit(r6)
                throw r7
            L_0x00b3:
                if (r7 == 0) goto L_0x00d0
                com.oplus.gallery.business_lib.timeline.viewmodel.a r0 = r6.q
                int r6 = r6.d
                boolean r1 = r0.q()
                if (r1 != 0) goto L_0x00c0
                goto L_0x00d0
            L_0x00c0:
                boolean r6 = r0.v(r6)
                if (r6 == 0) goto L_0x00d0
                boolean r6 = r7.isRecycled()
                if (r6 == 0) goto L_0x00cd
                goto L_0x00d0
            L_0x00cd:
                r7.prepareToDraw()
            L_0x00d0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.a.e.i(android.graphics.Bitmap):void");
        }

        @Override // com.oplus.aiunit.vision.k5a
        public final boolean isCancelled() {
            return this.h.isCancelled();
        }

        @Override // com.oplus.aiunit.vision.r42
        public void k(Bitmap bitmap) {
            w42.g(bitmap);
            this.n = null;
        }

        @Override // com.oplus.aiunit.vision.r42
        public final o5o n(wd8 wd8) {
            Intrinsics.checkNotNullParameter(wd8, "listener");
            t5o t5o = this.q.h;
            if (t5o != null) {
                return t5o.i(this.k, wd8);
            }
            return null;
        }

        public C0686a o() {
            return new C0686a(this, this);
        }

        public final zvk p() {
            zvk zvk;
            if (this.n == null) {
                Bitmap bitmap = this.c;
                if (bitmap != null) {
                    a aVar = this.q;
                    if (bitmap.isRecycled()) {
                        kg8.H(aVar.s(), 3, new b(this));
                    } else {
                        this.n = new ub5(bitmap);
                    }
                } else {
                    d dVar = this.m;
                    if (dVar != null) {
                        if (!(!dVar.f13681a.isRecycled())) {
                            dVar = null;
                        }
                        if (dVar != null) {
                            if (dVar.b != null) {
                                zvk = new yqk(dVar.f13681a, dVar.b);
                            } else {
                                zvk = new ub5(dVar.f13681a);
                            }
                            this.n = zvk;
                        }
                    }
                }
            }
            return this.n;
        }
    }

    /* compiled from: BaseSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<HandlerC0688a> {
        final /* synthetic */ a this$0;

        /* compiled from: BaseSlidingWindow.kt */
        /* renamed from: com.oplus.gallery.business_lib.timeline.viewmodel.a$f$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class HandlerC0688a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ a f13683a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public HandlerC0688a(a aVar, Looper looper) {
                super(looper);
                this.f13683a = aVar;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                this.f13683a.getClass();
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerC0688a invoke() {
            HandlerThread handlerThread = new HandlerThread("Timeline#" + this.this$0.f13679a.f12011a);
            handlerThread.start();
            return new HandlerC0688a(this.this$0, handlerThread.getLooper());
        }
    }

    /* compiled from: BaseSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<e68> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final e68 invoke() {
            e68 e68 = new e68();
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.base_timeline_slot_border_width);
            int i = e68.b;
            Paint paint = e68.f3561a;
            if (i != dimensionPixelSize) {
                e68.b = dimensionPixelSize;
                paint.setStrokeWidth((float) dimensionPixelSize);
            }
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context2 = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            int color = context2.getColor(R$color.common_round_drawable_frame_stroke_color);
            if (e68.c != color) {
                e68.c = color;
                paint.setColor(color);
            }
            return e68;
        }
    }

    /* compiled from: BaseSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $buildCount;
        final /* synthetic */ Ref.IntRef $freeCount;
        final /* synthetic */ IntRange $newRange;
        final /* synthetic */ IntRange $oldRange;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(a aVar, Ref.IntRef intRef, Ref.IntRef intRef2, IntRange intRange, IntRange intRange2) {
            super(0);
            this.this$0 = aVar;
            this.$freeCount = intRef;
            this.$buildCount = intRef2;
            this.$oldRange = intRange;
            this.$newRange = intRange2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeBuildViewData. isForeground:" + this.this$0.q + ", freeCount:" + this.$freeCount.element + ", buildCount:" + this.$buildCount.element + ", oldRange:" + this.$oldRange + ", newRange:" + this.$newRange + ", isActiveRange:" + Intrinsics.areEqual(this.$newRange, this.this$0.v.b);
        }
    }

    /* compiled from: BaseSlidingWindow.kt */
    @SourceDebugExtension({"SMAP\nBaseSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/BaseSlidingWindow$onDestroy$1\n+ 2 BaseSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/BaseSlidingWindow\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1010:1\n197#2,2:1011\n1#3:1013\n*S KotlinDebug\n*F\n+ 1 BaseSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/BaseSlidingWindow$onDestroy$1\n*L\n313#1:1011,2\n313#1:1013\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Object obj;
            vam acquire;
            ij8.b(new StringBuilder("onDestroy.freeSize="), this.this$0.t().d.length, this.this$0.s(), 3);
            int length = this.this$0.t().d.length;
            for (int i = 0; i < length; i++) {
                this.this$0.m(i);
            }
            vln vln = this.this$0.t.get();
            if (vln != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    for (int i2 = 0; i2 < vln.f11321a; i2++) {
                        Pools.SynchronizedPool<vam> synchronizedPool = vln.b;
                        if (!(synchronizedPool == null || (acquire = synchronizedPool.acquire()) == null)) {
                            Intrinsics.checkNotNull(acquire);
                            e eVar = acquire.e;
                            if (eVar != null) {
                                eVar.j();
                            }
                            acquire.e = null;
                            acquire.g = null;
                        }
                    }
                    vln.b = null;
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Result.m105isFailureimpl(obj);
            }
        }
    }

    /* compiled from: BaseSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $block;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Function0<Unit> function0) {
            super(0);
            this.$block = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$block.invoke();
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 BaseSlidingWindow.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/BaseSlidingWindow\n*L\n1#1,73:1\n155#2,2:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class k extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a f13684a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Boolean bool, a aVar) {
            super(bool);
            this.f13684a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            boolean booleanValue = bool2.booleanValue();
            if (bool.booleanValue() != booleanValue) {
                this.f13684a.F(booleanValue);
            }
        }
    }

    /* compiled from: BaseSlidingWindow.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<ybm> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ybm invoke() {
            x8j x8j = this.this$0.f13679a;
            ArrayList arrayList = new ArrayList();
            int i = this.this$0.f13679a.k;
            x62[] x62Arr = new x62[i];
            for (int i2 = 0; i2 < i; i2++) {
                x62Arr[i2] = new x62(this.this$0.f13679a);
            }
            a aVar = this.this$0;
            return new ybm(x8j, arrayList, x62Arr, new vam[aVar.f13679a.h], aVar.w(), 16);
        }
    }

    public a(x8j x8j, Function0<? extends com.oplus.gallery.framework.abilities.data.model.a<qlc>> function0, boolean z2) {
        Intrinsics.checkNotNullParameter(x8j, "swConfig");
        this.f13679a = x8j;
        this.b = function0;
        this.e = "TIMELINE." + getClass().getSimpleName() + '#' + x8j.f12011a;
        Context context = zt4.f13129a;
        vln vln = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.l = context.getColor(R$color.common_transparent);
        Delegates delegates = Delegates.INSTANCE;
        this.m = new k(Boolean.valueOf(z2), this);
        this.n = LazyKt.lazy(g.INSTANCE);
        this.o = LazyKt.lazy(new f(this));
        this.p = true;
        this.s = A();
        this.t = new AtomicReference<>(x8j.t ? new vln(RangesKt.coerceAtMost(RangesKt.coerceAtLeast((int) (((double) x8j.h) * 0.25d), 10), 30)) : vln);
        this.u = LazyKt.lazy(new l(this));
        this.v = new afi();
        this.y = new im7(this, 4);
    }

    public ttl<e> A() {
        return new w4m(this.f13679a.f12011a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0091  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.aiunit.vision.vam B(int r21, com.oplus.aiunit.vision.qlc r22) {
        /*
        // Method dump skipped, instructions count: 225
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.a.B(int, com.oplus.aiunit.vision.qlc):com.oplus.aiunit.vision.vam");
    }

    public void C() {
        fw4.g(null, new i(this), 3);
    }

    public void D() {
        String s = s();
        kg8.b(s, 3, "onForeground. " + this.v);
    }

    public void E(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
    }

    public void F(boolean z2) {
        t().f = z2;
    }

    public void G() {
        String s = s();
        kg8.b(s, 3, "onStop. " + this.v);
    }

    public synchronized void H(int i2, qlc qlc, vam vam) {
        Intrinsics.checkNotNullParameter(vam, "viewData");
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        e eVar = vam.e;
        if (eVar != null) {
            boolean z2 = true;
            if (eVar.f9270a != 1) {
                z2 = false;
            }
            if ((z2 || eVar.g()) && !eVar.p) {
                return;
            }
        }
        e f2 = f(i2, qlc);
        this.s.a(i2, f2);
        vam.e = f2;
    }

    public final void I() {
        Handler n = n();
        if (n != null) {
            im7 im7 = this.y;
            n.removeCallbacks(im7);
            n.postDelayed(im7, 500);
        }
    }

    public final void J(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        if (this.q) {
            fw4.c(new j(function0));
            return;
        }
        Handler n = n();
        if (n != null) {
            n.post(new c2b(function0, 2));
        }
    }

    public void K(IntRange intRange, IntRange intRange2, IntRange intRange3) {
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "nodeRange");
    }

    public abstract void L(IntRange intRange, IntRange intRange2, IntRange intRange3);

    public final void M(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "activeRange");
        afi afi = this.v;
        IntRange b2 = ntk.b(intRange, afi.c, this.f13679a.l, this.j);
        if (w65.i(afi.c, b2)) {
            y(b2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0083, code lost:
        if (r2 == true) goto L_0x0087;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void N(com.oplus.gallery.foundation.util.collections.ExtraMap r3, com.oplus.aiunit.vision.qlc r4) {
        /*
            r2 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 != 0) goto L_0x0008
            return
        L_0x0008:
            int r0 = com.oplus.aiunit.vision.vlc.g(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "thumbRotation"
            r3.put(r1, r0)
            java.lang.String r0 = r4.o()
            if (r0 == 0) goto L_0x0024
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = "cropRectKey"
            r3.put(r1, r0)
        L_0x0024:
            long r0 = com.oplus.aiunit.vision.exk.a(r4)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = "mediaIconType"
            r3.put(r1, r0)
            int r0 = r4.t()
            long r0 = (long) r0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = "videoDurationSeconds"
            r3.put(r1, r0)
            int r0 = r4.G()
            r1 = 3
            if (r0 != r1) goto L_0x0051
            int r0 = r4.t()
            long r0 = (long) r0
            java.lang.String r0 = com.oplus.aiunit.vision.exk.c(r0)
            goto L_0x0053
        L_0x0051:
            java.lang.String r0 = ""
        L_0x0053:
            java.lang.String r1 = "videoDurationText"
            r3.put(r1, r0)
            boolean r0 = r4.U()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "isFavorite"
            r3.put(r1, r0)
            boolean r0 = r4.T()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "isDRM"
            r3.put(r1, r0)
            com.oplus.aiunit.vision.sla<com.oplus.aiunit.vision.fue> r2 = r2.i
            if (r2 == 0) goto L_0x0086
            com.oplus.aiunit.vision.fue r0 = r4.b
            java.lang.String r1 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r2 = r2.i(r0)
            r0 = 1
            if (r2 != r0) goto L_0x0086
            goto L_0x0087
        L_0x0086:
            r0 = 0
        L_0x0087:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "isSelected"
            r3.put(r0, r2)
            long r0 = r4.x()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "fileSize"
            r3.put(r0, r2)
            long r0 = r4.p()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "dateModifiedInSec"
            r3.put(r0, r2)
            int r2 = r4.t()
            long r0 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "videoDurationInSec"
            r3.put(r0, r2)
            long r0 = r4.q()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "dateTakenInMs"
            r3.put(r0, r2)
            r2 = 2
            double[] r2 = new double[r2]
            r4.B(r2)
            java.lang.String r0 = "latLong"
            r3.put(r0, r2)
            int r2 = r4.D()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r4 = "localFileStatus"
            r3.put(r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.a.N(com.oplus.gallery.foundation.util.collections.ExtraMap, com.oplus.aiunit.vision.qlc):void");
    }

    public boolean O() {
        return false;
    }

    public e f(int i2, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        x8j x8j = this.f13679a;
        return new e(this, i2, qlc, x8j.f, x8j.g);
    }

    public final int g(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "range");
        Iterator<Integer> it = intRange.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (h(((IntIterator) it).nextInt())) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:72:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean h(int r10) {
        /*
        // Method dump skipped, instructions count: 435
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.a.h(int):boolean");
    }

    public final void i() {
        cdm cdm = this.f;
        ArraysKt.l(cdm.b, null);
        cdm.f.clear();
    }

    public final void j() {
        Looper looper;
        this.j = -1;
        Handler n = n();
        if (n != null) {
            n.removeCallbacksAndMessages(null);
        }
        Handler n2 = n();
        if (!(n2 == null || (looper = n2.getLooper()) == null)) {
            looper.quitSafely();
        }
        this.g = null;
        this.b = null;
        this.c = null;
        C();
    }

    public abstract void k(PrintWriter printWriter);

    @VisibleForTesting(otherwise = 4)
    public final void l(IntRange intRange, IntRange intRange2) {
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(intRange, "newRange");
        Intrinsics.checkNotNullParameter(intRange2, "oldRange");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        int first = intRange2.getFirst();
        int last = intRange2.getLast();
        if (first <= last) {
            while (true) {
                int first2 = intRange.getFirst();
                if (first > intRange.getLast() || first2 > first) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3 && m(first)) {
                    intRef.element++;
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        int first3 = intRange.getFirst();
        int last2 = intRange.getLast();
        if (first3 <= last2) {
            while (true) {
                int first4 = intRange2.getFirst();
                if (first3 > intRange2.getLast() || first4 > first3) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if ((!z2 || u(first3) == null) && h(first3)) {
                    intRef2.element++;
                }
                if (first3 == last2) {
                    break;
                }
                first3++;
            }
        }
        kg8.c(s(), 3, new h(this, intRef, intRef2, intRange2, intRange));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004e, code lost:
        if (kotlin.Result.m105isFailureimpl(r2) != false) goto L_0x0050;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m(int r7) {
        /*
            r6 = this;
            com.oplus.aiunit.vision.vam r0 = r6.u(r7)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            int r2 = r0.getPosition()
            if (r2 == r7) goto L_0x000f
            return r1
        L_0x000f:
            int r2 = r0.getPosition()
            r3 = 2
            com.oplus.aiunit.vision.ttl<com.oplus.gallery.business_lib.timeline.viewmodel.a$e> r4 = r6.s
            r5 = 0
            com.oplus.aiunit.vision.foa.a.a(r4, r2, r5, r3)
            java.util.concurrent.atomic.AtomicReference<com.oplus.aiunit.vision.vln> r2 = r6.t
            java.lang.Object r2 = r2.get()
            com.oplus.aiunit.vision.vln r2 = (com.oplus.aiunit.vision.vln) r2
            if (r2 == 0) goto L_0x0050
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x003f
            com.oplus.gallery.business_lib.timeline.viewmodel.a$e r3 = r0.e     // Catch: all -> 0x003f
            if (r3 == 0) goto L_0x002d
            r3.j()     // Catch: all -> 0x003f
        L_0x002d:
            r0.e = r5     // Catch: all -> 0x003f
            r0.g = r5     // Catch: all -> 0x003f
            androidx.core.util.Pools$SynchronizedPool<com.oplus.aiunit.vision.vam> r2 = r2.b     // Catch: all -> 0x003f
            if (r2 == 0) goto L_0x0038
            r2.release(r0)     // Catch: all -> 0x003f
        L_0x0038:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: all -> 0x003f
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x003f
            goto L_0x004a
        L_0x003f:
            r2 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x004a:
            boolean r3 = kotlin.Result.m105isFailureimpl(r2)
            if (r3 == 0) goto L_0x0051
        L_0x0050:
            r2 = r5
        L_0x0051:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L_0x0059
            boolean r1 = r2.booleanValue()
        L_0x0059:
            if (r1 != 0) goto L_0x0066
            r0.g = r5
            com.oplus.gallery.business_lib.timeline.viewmodel.a$e r1 = r0.e
            if (r1 == 0) goto L_0x0064
            r1.j()
        L_0x0064:
            r0.e = r5
        L_0x0066:
            com.oplus.aiunit.vision.ybm r6 = r6.t()
            r6.c(r7)
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.a.m(int):boolean");
    }

    public final Handler n() {
        Handler handler = (Handler) this.o.getValue();
        if (handler.getLooper().getThread().isAlive()) {
            return handler;
        }
        return null;
    }

    public final qlc o(int i2) {
        nbb b2 = this.f.b(i2);
        if (b2 != null) {
            return b2.b;
        }
        return null;
    }

    public final com.oplus.gallery.framework.abilities.data.model.a<qlc> p() {
        Function0<? extends com.oplus.gallery.framework.abilities.data.model.a<qlc>> function0;
        if (this.c == null && (function0 = this.b) != null) {
            com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = (com.oplus.gallery.framework.abilities.data.model.a) function0.invoke();
            aVar.setPositiveOrder(false);
            this.d = aVar;
            E(aVar);
            this.c = this.d;
        }
        return this.d;
    }

    public boolean q() {
        return false;
    }

    public int r() {
        return this.l;
    }

    public String s() {
        return this.e;
    }

    public final ybm t() {
        return (ybm) this.u.getValue();
    }

    public final String toString() {
        return this.f13679a.f12011a;
    }

    public final vam u(int i2) {
        return t().e(i2);
    }

    public final boolean v(int i2) {
        if (i2 < 0) {
            return false;
        }
        return this.v.f1913a.contains(i2);
    }

    public final boolean w() {
        return this.m.getValue(this, A[0]).booleanValue();
    }

    public void x(boolean z2) {
        Handler n;
        if (z2 && (n = n()) != null) {
            n.post(new kkl(this, 2));
        }
        String s = s();
        StringBuilder a2 = ddo.a("onBackground. freeInvisible: ", z2, ", ");
        a2.append(this.v);
        kg8.b(s, 3, a2.toString());
    }

    public final void y(IntRange intRange) {
        afi afi = this.v;
        IntRange intRange2 = afi.c;
        Intrinsics.checkNotNullParameter(intRange, "<set-?>");
        afi.c = intRange;
        String s = s();
        kg8.b(s, 3, "onCacheRangeChanged, old:" + intRange2 + ", new:" + intRange);
        mtk mtk = this.g;
        if (mtk != null) {
            mtk.q(this);
        }
    }

    public void z(IntRange intRange) {
        IntRange intRange2;
        Intrinsics.checkNotNullParameter(intRange, "range");
        boolean z2 = this.q;
        afi afi = this.v;
        if (!z2) {
            mtk mtk = this.g;
            boolean z3 = false;
            if (mtk != null && mtk.j(this)) {
                z3 = true;
            }
            if (!z3) {
                intRange2 = w65.h(intRange, afi.f1913a);
                int g2 = g(intRange2);
                I();
                kg8.b(s(), 3, "onContentChanged. buildCount=" + g2 + ", reloadRange=" + intRange);
            }
        }
        intRange2 = w65.h(intRange, afi.b);
        int g2 = g(intRange2);
        I();
        kg8.b(s(), 3, "onContentChanged. buildCount=" + g2 + ", reloadRange=" + intRange);
    }
}
