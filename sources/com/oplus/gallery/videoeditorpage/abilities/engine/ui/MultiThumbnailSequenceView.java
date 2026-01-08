package com.oplus.gallery.videoeditorpage.abilities.engine.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import com.meicam.sdk.NvsIconGenerator;
import com.meicam.sdk.NvsUtils;
import com.oplus.aiunit.vision.cdd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.x7i;
import com.oplus.aiunit.vision.y76;
import com.oplus.gallery.videoeditorpage.video.business.track.view.EditTimelineTrailView;
import com.oplus.gallery.videoeditorpage.video.business.track.view.PipSelector;
import com.oplus.gallery.videoeditorpage.widget.EditTimelineView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes11.dex */
public class MultiThumbnailSequenceView extends HorizontalScrollView {
    public static final /* synthetic */ int s = 0;

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f15614a;
    public ArrayList<i> d;
    public c q;
    public d r;
    public NvsIconGenerator b = null;
    public boolean c = true;
    public float e = 0.5625f;
    public double f = 7.2E-5d;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public final ArrayList<h> j = new ArrayList<>();
    public final TreeMap<Integer, h> k = new TreeMap<>();
    public int l = 0;
    public final TreeMap<g, f> m = new TreeMap<>();
    public int n = 0;
    public boolean o = false;
    public long p = 0;

    /* loaded from: classes11.dex */
    public class a implements NvsIconGenerator.IconCallback {

        /* renamed from: com.oplus.gallery.videoeditorpage.abilities.engine.ui.MultiThumbnailSequenceView$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public class RunnableC1026a implements Runnable {
            public RunnableC1026a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MultiThumbnailSequenceView multiThumbnailSequenceView = MultiThumbnailSequenceView.this;
                int i = MultiThumbnailSequenceView.s;
                multiThumbnailSequenceView.e(false);
            }
        }

        public a() {
        }

        @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
        public final void onIconReady(Bitmap bitmap, long j, long j2) {
            MultiThumbnailSequenceView multiThumbnailSequenceView = MultiThumbnailSequenceView.this;
            if (!multiThumbnailSequenceView.o) {
                multiThumbnailSequenceView.e(false);
            } else {
                new Handler().post(new RunnableC1026a());
            }
        }
    }

    /* loaded from: classes11.dex */
    public static class b extends AppCompatImageView {

        /* renamed from: a  reason: collision with root package name */
        public float f15617a;
        public float b;
        public final RectF c = new RectF();

        public b(Context context, float f, float f2) {
            super(context);
            this.b = 0.0f;
            this.b = f;
            this.f15617a = f2;
        }

        @Override // android.widget.ImageView, android.view.View
        public final void onDraw(Canvas canvas) {
            RectF rectF = this.c;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = this.f15617a - this.b;
            rectF.bottom = (float) getHeight();
            canvas.clipRect(rectF);
            canvas.translate(-this.b, 0.0f);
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
            int i5 = MultiThumbnailSequenceView.s;
            MultiThumbnailSequenceView.this.e(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            MultiThumbnailSequenceView multiThumbnailSequenceView = MultiThumbnailSequenceView.this;
            int i3 = multiThumbnailSequenceView.l;
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (!(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
                size = multiThumbnailSequenceView.getHeight();
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(i3, getSuggestedMinimumWidth()), i, 0), View.resolveSizeAndState(Math.max(size, getSuggestedMinimumHeight()), i2, 0));
        }

        @Override // android.view.View
        public final void onSizeChanged(int i, int i2, int i3, int i4) {
            if (i2 != i4) {
                int i5 = MultiThumbnailSequenceView.s;
                MultiThumbnailSequenceView multiThumbnailSequenceView = MultiThumbnailSequenceView.this;
                multiThumbnailSequenceView.getClass();
                new Handler().post(new cdd(multiThumbnailSequenceView));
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
    }

    /* loaded from: classes11.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public h f15619a;
        public b c;
        public long b = 0;
        public long d = 0;
        public boolean e = false;
        public boolean f = false;
    }

    /* loaded from: classes11.dex */
    public static class g implements Comparable<g> {

        /* renamed from: a  reason: collision with root package name */
        public final int f15620a;
        public final long b;

        public g(int i, long j) {
            this.f15620a = i;
            this.b = j;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(g gVar) {
            g gVar2 = gVar;
            int i = gVar2.f15620a;
            int i2 = this.f15620a;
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
        public int f15621a = 0;
        public long c = 0;
        public long d = 0;
        public long e = 0;
        public boolean f = false;
        public int g = 0;
        public int h = 0;
        public int i = 0;
        public int j = 0;
    }

    /* loaded from: classes11.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public String f15622a;
        public long b = 0;
        public long c = 4000000;
        public long d = 0;
        public long e = 4000000;
        public boolean f = false;
    }

    public MultiThumbnailSequenceView(Context context) {
        super(context);
        NvsUtils.checkFunctionInMainThread();
        b(context);
    }

    public static boolean c(Bitmap bitmap, f fVar) {
        b bVar;
        if (bitmap == null || (bVar = fVar.c) == null) {
            return false;
        }
        bVar.setImageBitmap(bitmap);
        return true;
    }

    public final void a() {
        TreeMap<g, f> treeMap = this.m;
        for (Map.Entry<g, f> entry : treeMap.entrySet()) {
            this.q.removeView(entry.getValue().c);
        }
        treeMap.clear();
    }

    public final void b(Context context) {
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        c cVar = new c(context);
        this.q = cVar;
        addView(cVar, new FrameLayout.LayoutParams(-2, -1));
    }

    public final void d(boolean z) {
        if (z) {
            NvsIconGenerator nvsIconGenerator = this.b;
            if (nvsIconGenerator != null) {
                nvsIconGenerator.cancelTask(0);
            }
            a();
        }
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (height > 0) {
            TreeMap<Integer, h> treeMap = this.k;
            treeMap.clear();
            int i2 = this.g;
            this.n = 0;
            Iterator<h> it = this.j.iterator();
            while (it.hasNext()) {
                h next = it.next();
                next.g &= -3;
                long j = next.e;
                long j2 = this.p;
                if (j < j2) {
                    j = j2;
                }
                int floor = ((int) Math.floor((((double) j) * this.f) + 0.5d)) + i2;
                if (floor > i2) {
                    next.h = i2;
                    next.i = floor - i2;
                    int floor2 = (int) Math.floor(((double) (((float) height) * this.e)) + 0.5d);
                    next.j = floor2;
                    int max = Math.max(floor2, 1);
                    next.j = max;
                    this.n = Math.max(max, this.n);
                    treeMap.put(Integer.valueOf(i2), next);
                    i2 = floor;
                }
            }
            int i3 = i2 + this.h;
            this.l = i3;
            this.q.layout(0, 0, i3, (getHeight() - getPaddingTop()) - getPaddingBottom());
            this.q.requestLayout();
            if (getScrollX() + getWidth() > this.l) {
                int max2 = Math.max(getScrollX() - ((getScrollX() + getWidth()) - this.l), 0);
                if (max2 != getScrollX()) {
                    scrollTo(max2, 0);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:113:0x02ac, code lost:
        if (r1 == 1) goto L_0x026e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x02d1, code lost:
        if (((double) r12) > (((double) r3) * 0.9d)) goto L_0x02f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x02e2, code lost:
        if (((double) r12) > (((double) r3) * 0.8d)) goto L_0x02f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x02f3, code lost:
        if (((double) r12) > (((double) r3) * 0.7d)) goto L_0x02f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0303, code lost:
        if (((double) r12) > (((double) r3) * 0.5d)) goto L_0x0324;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0324, code lost:
        r1 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0329  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0330  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0344  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0346  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0351  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x036a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(boolean r24) {
        /*
        // Method dump skipped, instructions count: 1020
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.engine.ui.MultiThumbnailSequenceView.e(boolean):void");
    }

    public int getEndPadding() {
        return this.h;
    }

    public double getPixelPerMicrosecond() {
        return this.f;
    }

    public int getStartPadding() {
        return this.g;
    }

    public ArrayList<i> getThumbnailSequenceDescArray() {
        return this.d;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            NvsIconGenerator nvsIconGenerator = new NvsIconGenerator();
            this.b = nvsIconGenerator;
            nvsIconGenerator.setIconCallback(new a());
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        NvsIconGenerator nvsIconGenerator = this.b;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.cancelTask(0);
        }
        this.r = null;
        NvsIconGenerator nvsIconGenerator2 = this.b;
        if (nvsIconGenerator2 != null) {
            nvsIconGenerator2.release();
            this.b = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.c) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onOverScrolled(int i2, int i3, boolean z, boolean z2) {
        super.onOverScrolled(i2, i3, z, z2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        d dVar = this.r;
        if (dVar != null) {
            EditTimelineView editTimelineView = ((y76) dVar).f12440a;
            if (!x7i.b(editTimelineView.j)) {
                EditTimelineView.e(editTimelineView, i2, i4);
                EditTimelineView.a(editTimelineView, i2);
                PipSelector pipSelector = editTimelineView.C;
                if (pipSelector != null) {
                    pipSelector.scrollTo(i2, 0);
                }
                EditTimelineTrailView editTimelineTrailView = editTimelineView.B;
                if (editTimelineTrailView != null) {
                    editTimelineTrailView.scrollTo(i2, 0);
                }
                EditTimelineView.b(editTimelineView);
                editTimelineView.r();
            }
        }
        NvsIconGenerator nvsIconGenerator = this.b;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.cancelTask(0);
        }
        e(true);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.c) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setEndPadding(int i2) {
        NvsUtils.checkFunctionInMainThread();
        if (i2 >= 0 && i2 != this.h) {
            this.h = i2;
            d(true);
        }
    }

    public void setMinSequenceShowDuration(long j) {
        this.p = j;
    }

    public void setOnScrollChangeListenser(d dVar) {
        NvsUtils.checkFunctionInMainThread();
        this.r = dVar;
    }

    public void setPixelPerMicrosecond(double d2) {
        NvsUtils.checkFunctionInMainThread();
        if (d2 > 0.0d && d2 != this.f) {
            this.f = d2;
            d(true);
        }
    }

    public void setScrollEnabled(boolean z) {
        this.c = z;
    }

    public void setStartPadding(int i2) {
        NvsUtils.checkFunctionInMainThread();
        if (i2 >= 0 && i2 != this.g) {
            this.g = i2;
            d(true);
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
            float r0 = r2.e
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            r1 = 981668463(0x3a83126f, float:0.001)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0022
            return
        L_0x0022:
            r2.e = r3
            r3 = 1
            r2.d(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.engine.ui.MultiThumbnailSequenceView.setThumbnailAspectRatio(float):void");
    }

    public void setThumbnailImageFillMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        int i3 = this.i;
        if (!(i3 == 1 || i3 == 0)) {
            this.i = 0;
        }
        if (this.i != i2) {
            this.i = i2;
            d(true);
        }
    }

    public void setThumbnailSequenceDescArray(ArrayList<i> arrayList) {
        NvsUtils.checkFunctionInMainThread();
        if (arrayList != this.d) {
            NvsIconGenerator nvsIconGenerator = this.b;
            long j = 0;
            if (nvsIconGenerator != null) {
                nvsIconGenerator.cancelTask(0);
            }
            a();
            ArrayList<h> arrayList2 = this.j;
            arrayList2.clear();
            this.k.clear();
            int i2 = 0;
            this.l = 0;
            this.f15614a = null;
            this.d = arrayList;
            if (arrayList != null) {
                Iterator<i> it = arrayList.iterator();
                long j2 = 0;
                while (it.hasNext()) {
                    i next = it.next();
                    if (next.f15622a != null) {
                        long j3 = next.b;
                        if (j3 >= j2 && next.c > j3) {
                            long j4 = next.d;
                            if (j4 >= j && next.e > j4) {
                                h hVar = new h();
                                hVar.f15621a = i2;
                                hVar.b = next.f15622a;
                                long j5 = next.b;
                                long j6 = next.c;
                                long j7 = next.d;
                                hVar.c = j7;
                                hVar.d = next.e - j7;
                                hVar.e = j6 - j5;
                                hVar.f = next.f;
                                arrayList2.add(hVar);
                                i2++;
                                j2 = next.c;
                                j = 0;
                            }
                        }
                    }
                    kg8.o("MultiThumbnailSequenceView", "Invalid ThumbnailSequenceDesc!", null);
                    j = 0;
                }
            }
            d(true);
        }
    }

    public MultiThumbnailSequenceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        NvsUtils.checkFunctionInMainThread();
        b(context);
    }

    public MultiThumbnailSequenceView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        NvsUtils.checkFunctionInMainThread();
        b(context);
    }

    public void setOnScrollLoaderData(e eVar) {
    }
}
