package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.aiunit.vision.ecn;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.wc3;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoClipExtractView.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\u001b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0007\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/track/view/VideoClipExtractView;", "Landroid/view/View;", "Lcom/meicam/sdk/NvsIconGenerator;", "x", "Lkotlin/Lazy;", "getNvsIconGenerator", "()Lcom/meicam/sdk/NvsIconGenerator;", "nvsIconGenerator", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "b", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class VideoClipExtractView extends View {
    public static final int y = ogj.a(2);
    public static final int z = wc3.a(true);

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f15823a = new Matrix();
    public final Paint b = new Paint();
    public final Rect c = new Rect();
    public final boolean d;
    public final long e;
    public final HashMap<Long, b> f;
    public String g;
    public float h;
    public long i;
    public long j;
    public Bitmap k;
    public boolean l;
    public long m;
    public int n;
    public final ArrayList o;
    public Bitmap p;
    public int q;
    public int r;
    public int s;
    public int t;
    public long u;
    public float v;
    public float w;
    public final Lazy x;

    /* compiled from: VideoClipExtractView.kt */
    /* loaded from: classes11.dex */
    public static final class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        public final float f15824a;

        public a(float f) {
            this.f15824a = f;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f15824a);
        }
    }

    /* compiled from: VideoClipExtractView.kt */
    /* loaded from: classes11.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public long f15825a;
        public Bitmap b;

        public b() {
            this(0, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f15825a == bVar.f15825a && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = Long.hashCode(this.f15825a) * 31;
            Bitmap bitmap = this.b;
            if (bitmap == null) {
                i = 0;
            } else {
                i = bitmap.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ThumbnailTaskInfo(taskId=");
            sb.append(this.f15825a);
            sb.append(", bitmap=");
            return lg2.b(sb, this.b, ')');
        }

        public b(long j, Bitmap bitmap) {
            this.f15825a = j;
            this.b = bitmap;
        }
    }

    /* compiled from: VideoClipExtractView.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<NvsIconGenerator> {
        final /* synthetic */ VideoClipExtractView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(VideoClipExtractView videoClipExtractView) {
            super(0);
            this.this$0 = videoClipExtractView;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$2$lambda$1(VideoClipExtractView videoClipExtractView, Bitmap bitmap, long j, long j2) {
            boolean z;
            Intrinsics.checkNotNullParameter(videoClipExtractView, "this$0");
            kg8.b("VideoClipExtractView", 3, "[setIconGenerator] onIconReady: position = " + j + ", taskId = " + j2);
            if (bitmap != null) {
                boolean z2 = true;
                if (j == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    videoClipExtractView.k = bitmap;
                    videoClipExtractView.p = bitmap;
                }
                videoClipExtractView.f.put(Long.valueOf(j), videoClipExtractView.b(j2, bitmap));
                if (!z) {
                    if (j < videoClipExtractView.i || j > videoClipExtractView.j) {
                        z2 = false;
                    }
                    if (!z2) {
                        return;
                    }
                }
                videoClipExtractView.invalidate();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final NvsIconGenerator invoke() {
            NvsIconGenerator nvsIconGenerator = new NvsIconGenerator();
            nvsIconGenerator.setIconCallback(new ecn(this.this$0));
            return nvsIconGenerator;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VideoClipExtractView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        this.d = ResourceUtils.e(context2);
        xmm.f12190a.getClass();
        this.e = xmm.d((long) z, context);
        this.f = new HashMap<>();
        this.h = 1.0f;
        this.i = -1;
        this.j = -1;
        this.m = 1;
        this.n = 1;
        this.o = new ArrayList();
        com.oplus.gallery.videoeditorpage.video.business.replace.a.f15779a.getClass();
        this.p = com.oplus.gallery.videoeditorpage.video.business.replace.a.c;
        this.s = 10;
        this.w = 1.0f;
        this.x = LazyKt.lazy(new c(this));
        setOutlineProvider(new a((float) y));
        setClipToOutline(true);
    }

    private final NvsIconGenerator getNvsIconGenerator() {
        return (NvsIconGenerator) this.x.getValue();
    }

    public final long a(long j) {
        xmm xmm = xmm.f12190a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        xmm.getClass();
        return (long) (((float) xmm.d(j, context)) * this.h);
    }

    public final b b(long j, Bitmap bitmap) {
        ArrayList arrayList = this.o;
        if (!(!arrayList.isEmpty())) {
            return new b(j, bitmap);
        }
        b bVar = (b) arrayList.remove(arrayList.size() - 1);
        bVar.f15825a = j;
        bVar.b = bitmap;
        return bVar;
    }

    public final void c(boolean z2) {
        boolean z3;
        Iterator<Map.Entry<Long, b>> it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Long, b> next = it.next();
            if (z2 || next.getKey().longValue() != 0) {
                if (!z2) {
                    long longValue = next.getKey().longValue();
                    if (longValue < this.i || longValue > this.j) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                    }
                }
                if (this.v < 2.0f) {
                    b value = next.getValue();
                    if (value != null) {
                        getNvsIconGenerator().cancelTask(value.f15825a);
                    }
                    b value2 = next.getValue();
                    if (value2 != null) {
                        value2.f15825a = 0;
                        value2.b = null;
                        ArrayList arrayList = this.o;
                        if (arrayList.size() <= this.s) {
                            arrayList.add(value2);
                        }
                    }
                    it.remove();
                    kg8.b("VideoClipExtractView", 3, "[removeThumbnailTask] position = " + next.getKey().longValue() + ", taskId = " + next.getValue());
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(float f, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.g = str;
        this.h = f;
        this.l = z2;
        if (this.k == null) {
            Bitmap iconFromCache = getNvsIconGenerator().getIconFromCache(str, 0, z2 ? 1 : 0);
            this.k = iconFromCache;
            if (iconFromCache == null) {
                long icon = getNvsIconGenerator().getIcon(str, 0, z2);
                HashMap<Long, b> hashMap = this.f;
                if (hashMap.get(0L) == null) {
                    hashMap.put(0L, b(icon, null));
                }
                vp1.d("[setClipInfo] getIcon: position = 0, taskId = ", icon, "VideoClipExtractView", 3);
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v = 0.0f;
        c(true);
        getNvsIconGenerator().cancelTask(0);
        getNvsIconGenerator().setIconCallback(null);
        if (!getNvsIconGenerator().isReleased()) {
            getNvsIconGenerator().release();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x019e A[LOOP:0: B:26:0x00cc->B:65:0x019e, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01a6 A[EDGE_INSN: B:69:0x01a6->B:66:0x01a6 ?: BREAK  , SYNTHETIC] */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r19) {
        /*
        // Method dump skipped, instructions count: 427
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.VideoClipExtractView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        float f = (float) z;
        float f2 = 1.0f * f;
        float width = f2 / ((float) getWidth());
        float height = f2 / ((float) getHeight());
        this.w = (float) Math.max((double) height, (double) width);
        if (width > height) {
            i5 = (int) (((((float) getHeight()) * width) - f) / ((float) 2));
        } else {
            i5 = 0;
        }
        this.q = i5;
    }
}
