package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Size;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: VideoSliceRetriever.kt */
@SourceDebugExtension({"SMAP\nVideoSliceRetriever.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoSliceRetriever.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/VideoSliceRetriever\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n17#2,6:168\n1#3:174\n*S KotlinDebug\n*F\n+ 1 VideoSliceRetriever.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/VideoSliceRetriever\n*L\n108#1:168,6\n*E\n"})
/* loaded from: classes8.dex */
public final class xhn implements com.oplus.gallery.photo_page.widget.seekbar.b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12127a;
    public final t5o b;
    public final qwb c;
    public volatile boolean d;
    public final Lazy e = LazyKt.lazy(new zhn(this));
    public final Lazy f = LazyKt.lazy(yhn.INSTANCE);
    public final Lazy g = LazyKt.lazy(new ain(this));

    /* compiled from: VideoSliceRetriever.kt */
    @SourceDebugExtension({"SMAP\nVideoSliceRetriever.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoSliceRetriever.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/VideoSliceRetriever$VideoFrameCacheRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
    /* loaded from: classes8.dex */
    public final class a extends pra {
        public final int o;
        public final long p;
        public final /* synthetic */ xhn q;

        /* compiled from: VideoSliceRetriever.kt */
        /* renamed from: com.oplus.aiunit.vision.xhn$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0563a extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0563a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onDecodeOriginal] decode frame success in " + this.this$0.p + " on " + this.this$0.d.b;
            }
        }

        /* compiled from: VideoSliceRetriever.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onDecodeOriginal] decode frame failed  in " + this.this$0.p + " on " + this.this$0.d.b;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xhn xhn, int i, long j, rxi rxi) {
            super(xhn.f12127a, xhn.b, rxi, xhn.c, ((long) 1000) * j, 32);
            Intrinsics.checkNotNullParameter(rxi, "options");
            this.q = xhn;
            this.o = i;
            this.p = j;
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x0040  */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0043  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x004d  */
        /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.pra
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.dsa c(com.oplus.aiunit.vision.fcb r4, int r5) {
            /*
                r3 = this;
                java.lang.String r5 = "jc"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
                r4 = 1000(0x3e8, float:1.401E-42)
                long r4 = (long) r4
                long r0 = r3.p
                long r0 = r0 * r4
                com.oplus.aiunit.vision.xhn r4 = r3.q
                kotlin.Lazy r4 = r4.g
                java.lang.Object r4 = r4.getValue()
                com.oplus.aiunit.vision.uin r4 = (com.oplus.aiunit.vision.uin) r4
                boolean r5 = r4.m()
                r2 = 0
                if (r5 == 0) goto L_0x001d
                goto L_0x001e
            L_0x001d:
                r4 = r2
            L_0x001e:
                if (r4 == 0) goto L_0x002f
                int r5 = r3.o
                r4.n(r5)
                r5 = -1
                com.oplus.aiunit.vision.dsa r4 = r4.c(r5, r0)
                if (r4 == 0) goto L_0x002f
                android.graphics.Bitmap r4 = r4.f
                goto L_0x0030
            L_0x002f:
                r4 = r2
            L_0x0030:
                r5 = 2
                java.lang.String r0 = "VideoSliceRetriever"
                if (r4 == 0) goto L_0x0040
                com.oplus.aiunit.vision.xhn$a$a r1 = new com.oplus.aiunit.vision.xhn$a$a
                r1.<init>(r3)
                com.oplus.aiunit.vision.kg8.i(r0, r1, r5)
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                goto L_0x0041
            L_0x0040:
                r1 = r2
            L_0x0041:
                if (r1 != 0) goto L_0x004b
                com.oplus.aiunit.vision.xhn$a$b r1 = new com.oplus.aiunit.vision.xhn$a$b
                r1.<init>(r3)
                com.oplus.aiunit.vision.kg8.P(r0, r2, r1, r5)
            L_0x004b:
                if (r4 == 0) goto L_0x0053
                com.oplus.aiunit.vision.dsa r3 = new com.oplus.aiunit.vision.dsa
                r3.<init>(r4, r2)
                r2 = r3
            L_0x0053:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xhn.a.c(com.oplus.aiunit.vision.fcb, int):com.oplus.aiunit.vision.dsa");
        }
    }

    /* compiled from: VideoSliceRetriever.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ float $fraction;
        final /* synthetic */ Size $referSize;
        final /* synthetic */ xhn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(xhn xhn, float f, Size size) {
            super(0);
            this.this$0 = xhn;
            this.$fraction = f;
            this.$referSize = size;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadSlice] isReleased, id=" + ((String) this.this$0.e.getValue()) + ", fraction=" + this.$fraction + ", referSize=" + this.$referSize;
        }
    }

    /* compiled from: VideoSliceRetriever.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ float $fraction;
        final /* synthetic */ Size $referSize;
        final /* synthetic */ xhn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(xhn xhn, float f, Size size) {
            super(0);
            this.this$0 = xhn;
            this.$fraction = f;
            this.$referSize = size;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadSlice] invalid videoFrameMills, id=" + ((String) this.this$0.e.getValue()) + ", fraction=" + this.$fraction + ", referSize=" + this.$referSize;
        }
    }

    /* compiled from: VideoSliceRetriever.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ float $fraction;
        final /* synthetic */ Size $referSize;
        final /* synthetic */ xhn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(xhn xhn, float f, Size size) {
            super(0);
            this.this$0 = xhn;
            this.$fraction = f;
            this.$referSize = size;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadSlice] start: id=" + ((String) this.this$0.e.getValue()) + ", fraction=" + this.$fraction + ", referSize=" + this.$referSize;
        }
    }

    /* compiled from: VideoSliceRetriever.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ float $fraction;
        final /* synthetic */ Size $referSize;
        final /* synthetic */ long $timeSpent;
        final /* synthetic */ xhn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(xhn xhn, float f, Size size, long j) {
            super(0);
            this.this$0 = xhn;
            this.$fraction = f;
            this.$referSize = size;
            this.$timeSpent = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[loadSlice] end:   id=" + ((String) this.this$0.e.getValue()) + ", fraction=" + this.$fraction + ", referSize=" + this.$referSize + ", timeSpent=" + this.$timeSpent;
        }
    }

    public xhn(Context context, iwh iwh, lxb lxb) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(lxb, "mediaItem");
        this.f12127a = context;
        this.b = iwh;
        this.c = lxb;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.b
    public final synchronized Bitmap a(float f, Size size) {
        Intrinsics.checkNotNullParameter(size, "referSize");
        Bitmap bitmap = null;
        if (this.d) {
            kg8.P("VideoSliceRetriever", null, new b(this, f, size), 2);
            return null;
        }
        long roundToLong = MathKt.roundToLong(((float) this.c.s()) * f);
        if (roundToLong < 0) {
            kg8.P("VideoSliceRetriever", null, new c(this, f, size), 2);
            return null;
        }
        kg8.z("VideoSliceRetriever", null, new d(this, f, size));
        long currentTimeMillis = System.currentTimeMillis();
        int max = Math.max(size.getWidth(), size.getHeight());
        dsa a2 = new a(this, max, roundToLong, new rxi(m6m.g(max), 0, 0, null, null, null, 62)).e(gcb.f4527a);
        kg8.z("VideoSliceRetriever", null, new e(this, f, size, System.currentTimeMillis() - currentTimeMillis));
        if (a2 != null) {
            bitmap = a2.f;
        }
        return bitmap;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.b
    public final synchronized void release() {
        this.d = true;
        ((uin) this.g.getValue()).close();
    }
}
