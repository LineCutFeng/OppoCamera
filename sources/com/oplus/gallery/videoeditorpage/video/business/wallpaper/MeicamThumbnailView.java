package com.oplus.gallery.videoeditorpage.video.business.wallpaper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.meicam.sdk.NvsIconGenerator;
import com.meicam.sdk.NvsUtils;
import com.oplus.aiunit.vision.prc;
import com.oplus.aiunit.vision.qqc;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.b;
import com.oplus.gallery.videoeditorpage.widget.GalleryHorizontalScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes11.dex */
public class MeicamThumbnailView extends GalleryHorizontalScrollView implements NvsIconGenerator.IconCallback {
    public static final /* synthetic */ int k0 = 0;
    public d O;
    public ArrayList<i> P;
    public Bitmap d0;
    public c g0;
    public e h0;
    public int i0;
    public NvsIconGenerator F = null;
    public boolean G = true;
    public float H = -1.0f;
    public float Q = 0.5625f;
    public double R = 7.2E-5d;
    public int S = 0;
    public int T = 0;
    public int U = 0;
    public long V = 0;
    public final ArrayList<h> W = new ArrayList<>();
    public final TreeMap<Integer, h> a0 = new TreeMap<>();
    public int b0 = 0;
    public final TreeMap<g, f> c0 = new TreeMap<>();
    public int e0 = 0;
    public boolean f0 = false;
    public boolean j0 = false;

    /* loaded from: classes11.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MeicamThumbnailView.this.m();
        }
    }

    /* loaded from: classes11.dex */
    public static class b extends AppCompatImageView {

        /* renamed from: a  reason: collision with root package name */
        public final int f15851a;

        public b(Context context, int i) {
            super(context);
            this.f15851a = i;
        }

        @Override // android.widget.ImageView, android.view.View
        public final void onDraw(Canvas canvas) {
            canvas.clipRect(new Rect(0, 0, this.f15851a, getHeight()));
            super.onDraw(canvas);
        }
    }

    /* loaded from: classes11.dex */
    public class c extends ViewGroup {
        public c(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
            MeicamThumbnailView.this.m();
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            MeicamThumbnailView meicamThumbnailView = MeicamThumbnailView.this;
            int i3 = meicamThumbnailView.b0;
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (!(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
                size = meicamThumbnailView.getHeight();
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(i3, getSuggestedMinimumWidth()), i, 0), View.resolveSizeAndState(Math.max(size, getSuggestedMinimumHeight()), i2, 0));
        }

        @Override // android.view.View
        public final void onSizeChanged(int i, int i2, int i3, int i4) {
            if (i2 != i4) {
                int i5 = MeicamThumbnailView.k0;
                MeicamThumbnailView meicamThumbnailView = MeicamThumbnailView.this;
                meicamThumbnailView.getClass();
                new Handler().post(new qqc(meicamThumbnailView));
            }
            super.onSizeChanged(i, i2, i3, i4);
        }

        @Override // android.view.ViewGroup
        public final boolean shouldDelayChildPressedState() {
            return false;
        }
    }

    /* loaded from: classes11.dex */
    public interface d {
    }

    /* loaded from: classes11.dex */
    public interface e {
        void a(int i);
    }

    /* loaded from: classes11.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public h f15853a;
        public ImageView c;
        public long b = 0;
        public long d = 0;
        public boolean e = false;
        public boolean f = false;
    }

    /* loaded from: classes11.dex */
    public static class g implements Comparable<g> {

        /* renamed from: a  reason: collision with root package name */
        public final int f15854a;
        public final long b;

        public g(int i, long j) {
            this.f15854a = i;
            this.b = j;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(g gVar) {
            g gVar2 = gVar;
            int i = gVar2.f15854a;
            int i2 = this.f15854a;
            if (i2 < i) {
                return -1;
            }
            if (i2 <= i) {
                int i3 = (this.b > gVar2.b ? 1 : (this.b == gVar2.b ? 0 : -1));
                if (i3 < 0) {
                    return -1;
                }
                if (i3 <= 0) {
                    return 0;
                }
            }
            return 1;
        }
    }

    /* loaded from: classes11.dex */
    public static class h {
        public String b;

        /* renamed from: a  reason: collision with root package name */
        public int f15855a = 0;
        public long c = 0;
        public long d = 0;
        public long e = 0;
        public long f = 0;
        public boolean g = false;
        public int h = 0;
        public int i = 0;
        public int j = 0;
        public int k = 0;
    }

    /* loaded from: classes11.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public String f15856a;
        public long b = 0;
        public long c = 4000000;
        public long d = 0;
        public long e = 4000000;
        public boolean f = false;
    }

    public MeicamThumbnailView(Context context) {
        super(context);
        NvsUtils.checkFunctionInMainThread();
        j(context);
    }

    public static boolean k(Bitmap bitmap, f fVar) {
        ImageView imageView;
        if (bitmap == null || (imageView = fVar.c) == null) {
            return false;
        }
        imageView.setImageBitmap(bitmap);
        return true;
    }

    public int getEndPadding() {
        return this.T;
    }

    public long getMaxTimelinePosToScroll() {
        return this.V;
    }

    public d getOnScrollChangeListenser() {
        NvsUtils.checkFunctionInMainThread();
        return this.O;
    }

    public double getPixelPerMicrosecond() {
        return this.R;
    }

    public int getStartPadding() {
        return this.S;
    }

    public float getThumbnailAspectRatio() {
        return this.Q;
    }

    public int getThumbnailImageFillMode() {
        return this.U;
    }

    public ArrayList<i> getThumbnailSequenceDescArray() {
        return this.P;
    }

    public final void i() {
        TreeMap<g, f> treeMap = this.c0;
        for (Map.Entry<g, f> entry : treeMap.entrySet()) {
            this.g0.removeView(entry.getValue().c);
        }
        treeMap.clear();
    }

    public final void j(Context context) {
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        c cVar = new c(context);
        this.g0 = cVar;
        addView(cVar, new FrameLayout.LayoutParams(-2, -1));
    }

    public final void l() {
        NvsIconGenerator nvsIconGenerator = this.F;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.cancelTask(0);
        }
        i();
        int height = getHeight();
        if (height != 0) {
            TreeMap<Integer, h> treeMap = this.a0;
            treeMap.clear();
            int i2 = this.S;
            this.e0 = 0;
            Iterator<h> it = this.W.iterator();
            while (it.hasNext()) {
                h next = it.next();
                next.h &= -3;
                int floor = ((int) Math.floor((((double) next.c) * this.R) + 0.5d)) + this.S;
                int floor2 = ((int) Math.floor((((double) next.d) * this.R) + 0.5d)) + this.S;
                if (floor2 > floor) {
                    next.i = floor;
                    next.j = floor2 - floor;
                    int floor3 = (int) Math.floor(((double) (((float) height) * this.Q)) + 0.5d);
                    next.k = floor3;
                    int max = Math.max(floor3, 1);
                    next.k = max;
                    this.e0 = Math.max(max, this.e0);
                    treeMap.put(Integer.valueOf(floor), next);
                    i2 = floor2;
                }
            }
            long j = this.V;
            if (j <= 0) {
                i2 += this.T;
            } else {
                int floor4 = (int) Math.floor((((double) j) * this.R) + ((double) this.S) + 0.5d);
                if (floor4 < i2) {
                    i2 = floor4;
                }
            }
            this.b0 = i2;
            this.g0.layout(0, 0, i2, getHeight());
            this.g0.requestLayout();
            if (getScrollX() + getWidth() > this.b0) {
                int max2 = Math.max(getScrollX() - ((getScrollX() + getWidth()) - this.b0), 0);
                if (max2 != getScrollX()) {
                    scrollTo(max2, 0);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:120:0x029f, code lost:
        if (r12 == 1) goto L_0x030a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x02cb, code lost:
        if (((double) r10) > (((double) r1) * 0.8d)) goto L_0x0308;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x02dc, code lost:
        if (((double) r10) > (((double) r1) * 0.7d)) goto L_0x0308;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x02ea, code lost:
        if (((double) r10) > (((double) r1) * 0.5d)) goto L_0x0308;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0308, code lost:
        r1 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0310  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0317  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x011d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m() {
        /*
        // Method dump skipped, instructions count: 1000
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.wallpaper.MeicamThumbnailView.m():void");
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            NvsIconGenerator nvsIconGenerator = new NvsIconGenerator();
            this.F = nvsIconGenerator;
            nvsIconGenerator.setIconCallback(this);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.GalleryHorizontalScrollView, android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        NvsIconGenerator nvsIconGenerator = this.F;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.cancelTask(0);
        }
        this.O = null;
        NvsIconGenerator nvsIconGenerator2 = this.F;
        if (nvsIconGenerator2 != null) {
            nvsIconGenerator2.release();
            this.F = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
    public final void onIconReady(Bitmap bitmap, long j, long j2) {
        if (!this.f0) {
            m();
        } else {
            new Handler().post(new a());
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.GalleryHorizontalScrollView, android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.G) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x0079  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            if (r9 >= r11) goto L_0x00a3
            if (r10 < r12) goto L_0x0006
            goto L_0x00a3
        L_0x0006:
            r0 = 0
            android.view.View r1 = r7.getChildAt(r0)
            int r2 = r1.getWidth()
            int r3 = r1.getMeasuredWidth()
            r4 = 1
            if (r2 == r3) goto L_0x0018
            r2 = r4
            goto L_0x0019
        L_0x0018:
            r2 = r0
        L_0x0019:
            int r3 = r1.getHeight()
            int r1 = r1.getMeasuredHeight()
            if (r3 == r1) goto L_0x0025
            r1 = r4
            goto L_0x0026
        L_0x0025:
            r1 = r0
        L_0x0026:
            if (r2 != 0) goto L_0x002d
            if (r1 == 0) goto L_0x002b
            goto L_0x002d
        L_0x002b:
            r1 = r0
            goto L_0x002e
        L_0x002d:
            r1 = r4
        L_0x002e:
            if (r8 != 0) goto L_0x0039
            boolean r2 = r7.j0
            if (r2 != 0) goto L_0x0039
            if (r1 == 0) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r1 = r0
            goto L_0x003a
        L_0x0039:
            r1 = r4
        L_0x003a:
            boolean r2 = r7.isLaidOut()
            if (r2 == 0) goto L_0x0070
            int r2 = r7.getChildCount()
            if (r2 > 0) goto L_0x0047
            goto L_0x0070
        L_0x0047:
            android.view.View r2 = r7.getChildAt(r0)
            int r3 = r7.getScrollX()
            if (r3 >= 0) goto L_0x0053
            r3 = r4
            goto L_0x0054
        L_0x0053:
            r3 = r0
        L_0x0054:
            int r5 = r7.getScrollX()
            int r2 = r2.getWidth()
            int r6 = r7.getScrollableRange()
            int r2 = r2 - r6
            int r2 = java.lang.Math.max(r0, r2)
            if (r5 <= r2) goto L_0x0069
            r2 = r4
            goto L_0x006a
        L_0x0069:
            r2 = r0
        L_0x006a:
            if (r3 != 0) goto L_0x006e
            if (r2 == 0) goto L_0x0070
        L_0x006e:
            r2 = r4
            goto L_0x0071
        L_0x0070:
            r2 = r0
        L_0x0071:
            if (r2 == 0) goto L_0x0077
            if (r1 == 0) goto L_0x0076
            goto L_0x0077
        L_0x0076:
            r4 = r0
        L_0x0077:
            if (r4 == 0) goto L_0x007e
            r7.j0 = r0
            super.onLayout(r8, r9, r10, r11, r12)
        L_0x007e:
            com.oplus.gallery.videoeditorpage.video.business.wallpaper.MeicamThumbnailView$e r10 = r7.h0
            if (r10 == 0) goto L_0x00a3
            if (r8 == 0) goto L_0x00a3
            int r8 = r7.i0
            int r11 = r11 - r9
            if (r8 == r11) goto L_0x00a3
            r7.i0 = r11
            r10.a(r11)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "onLayout width changed! width = "
            r8.<init>(r9)
            int r7 = r7.i0
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "MeicamThumbnailView"
            com.oplus.aiunit.vision.kg8.d(r8, r7)
        L_0x00a3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.wallpaper.MeicamThumbnailView.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        b.a aVar;
        super.onScrollChanged(i2, i3, i4, i5);
        d dVar = this.O;
        if (!(dVar == null || (aVar = prc.a.this.b) == null)) {
            aVar.b(i2);
        }
        m();
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.GalleryHorizontalScrollView, android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        boolean z;
        if (i2 == i4 && i3 == i5) {
            z = false;
        } else {
            z = true;
        }
        this.j0 = z;
        super.onSizeChanged(i2, i3, i4, i5);
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.GalleryHorizontalScrollView, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.G) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setEndPadding(int i2) {
        NvsUtils.checkFunctionInMainThread();
        if (i2 >= 0 && i2 != this.T) {
            this.T = i2;
            l();
        }
    }

    public void setMaxTimelinePosToScroll(int i2) {
        NvsUtils.checkFunctionInMainThread();
        long max = (long) Math.max(i2, 0);
        if (max != this.V) {
            this.V = max;
            l();
        }
    }

    public void setOnScrollChangeListenser(d dVar) {
        NvsUtils.checkFunctionInMainThread();
        this.O = dVar;
    }

    public void setOnWidthChangeListener(e eVar) {
        this.h0 = eVar;
    }

    public void setPixelPerMicrosecond(double d2) {
        NvsUtils.checkFunctionInMainThread();
        if (d2 > 0.0d && Double.compare(d2, this.R) != 0) {
            this.R = d2;
            l();
        }
    }

    public void setRoundedRadius(float f2) {
        this.H = f2;
    }

    public void setScrollEnabled(boolean z) {
        this.G = z;
    }

    public void setStartPadding(int i2) {
        NvsUtils.checkFunctionInMainThread();
        if (i2 >= 0 && i2 != this.S) {
            this.S = i2;
            l();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
        if (r3 > 10.0f) goto L_0x000a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setThumbnailAspectRatio(float r3) {
        /*
            r2 = this;
            com.meicam.sdk.NvsUtils.checkFunctionInMainThread()
            r0 = 1036831949(0x3dcccccd, float:0.1)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x000c
        L_0x000a:
            r3 = r0
            goto L_0x0013
        L_0x000c:
            r0 = 1092616192(0x41200000, float:10.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x0013
            goto L_0x000a
        L_0x0013:
            float r0 = r2.Q
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            r1 = 981668463(0x3a83126f, float:0.001)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0022
            return
        L_0x0022:
            r2.Q = r3
            r2.l()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.wallpaper.MeicamThumbnailView.setThumbnailAspectRatio(float):void");
    }

    public void setThumbnailImageFillMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        int i3 = this.U;
        if (!(i3 == 1 || i3 == 0)) {
            this.U = 0;
        }
        if (this.U != i2) {
            this.U = i2;
            l();
        }
    }

    public void setThumbnailSequenceDescArray(ArrayList<i> arrayList) {
        NvsUtils.checkFunctionInMainThread();
        if (arrayList != this.P) {
            NvsIconGenerator nvsIconGenerator = this.F;
            if (nvsIconGenerator != null) {
                nvsIconGenerator.cancelTask(0);
            }
            i();
            ArrayList<h> arrayList2 = this.W;
            arrayList2.clear();
            this.a0.clear();
            int i2 = 0;
            this.b0 = 0;
            this.d0 = null;
            this.P = arrayList;
            if (arrayList != null) {
                Iterator<i> it = arrayList.iterator();
                long j = 0;
                while (it.hasNext()) {
                    i next = it.next();
                    if (next.f15856a != null) {
                        long j2 = next.b;
                        if (j2 >= j && next.c > j2) {
                            long j3 = next.d;
                            if (j3 >= 0 && next.e > j3) {
                                h hVar = new h();
                                hVar.f15855a = i2;
                                hVar.b = next.f15856a;
                                hVar.c = next.b;
                                hVar.d = next.c;
                                long j4 = next.d;
                                hVar.e = j4;
                                hVar.f = next.e - j4;
                                hVar.g = next.f;
                                arrayList2.add(hVar);
                                i2++;
                                j = next.c;
                            }
                        }
                    }
                    Log.e("MeicamThumbnailView", "Invalid ThumbnailSequenceDesc!");
                }
            }
            l();
        }
    }

    public MeicamThumbnailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        NvsUtils.checkFunctionInMainThread();
        j(context);
    }

    public MeicamThumbnailView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        NvsUtils.checkFunctionInMainThread();
        j(context);
    }
}
