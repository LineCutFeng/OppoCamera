package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackHorizontalScrollView;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.oplus.tbl.exoplayer2.audio.DefaultAudioSink;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimelineViewModel.java */
/* loaded from: classes11.dex */
public final class igm implements h6a, i9e, u9e, h9e, rae, ebe, f6a {
    public gu A;
    public final TrackLayout b;
    public e6a d;
    public ITimeline e;
    public rae j;
    public CopyOnWriteArrayList<Long> k;
    public CopyOnWriteArrayList<Long> l;
    public ebe m;
    public f6a o;
    public long q;
    public long r;
    public nc3 s;
    public int t;
    public ggm v;
    public i40 w;
    public nc3 x;
    public nc3 y;
    public ClipViewWrapper z;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<nc3, ClipViewWrapper> f5490a = new HashMap<>();
    public SparseArray<ArrayList<nc3>> c = new SparseArray<>();
    public final Vibrator f = (Vibrator) zt4.f13129a.getSystemService("vibrator");
    public boolean g = false;
    public boolean h = false;
    public final CopyOnWriteArrayList<Long> i = new CopyOnWriteArrayList<>();
    public final ArrayList n = new ArrayList();
    public int p = 7;
    public boolean u = false;
    public int B = -1;
    public boolean C = false;

    /* compiled from: TimelineViewModel.java */
    /* loaded from: classes11.dex */
    public class a implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public long f5491a;
        public float b;
        public float c;

        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            e6a e6a;
            int action = motionEvent.getAction();
            if (action != 0) {
                igm igm = igm.this;
                if (action == 1) {
                    igm.b.setIsClipLongPress(false);
                    if (SystemClock.elapsedRealtime() - this.f5491a < 200 && Math.abs(motionEvent.getX() - this.b) < 10.0f && Math.abs(motionEvent.getY() - this.c) < 10.0f) {
                        if (e8k.g()) {
                            return true;
                        }
                        rae rae = igm.j;
                        if ((rae == null || !rae.x()) && (e6a = igm.d) != null) {
                            igm.s = null;
                            e6a.l(null, ClipSelectType.NONE);
                        }
                        return true;
                    }
                } else if (action == 3) {
                    igm.b.setIsClipLongPress(false);
                }
            } else {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.f5491a = SystemClock.elapsedRealtime();
            }
            return false;
        }
    }

    /* compiled from: TimelineViewModel.java */
    /* loaded from: classes11.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ClipViewWrapper f5492a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(ClipViewWrapper clipViewWrapper) {
            this.f5492a = clipViewWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TrackLayout trackLayout = igm.this.b;
            trackLayout.f.smoothScrollTo(0, this.f5492a.getTop());
        }
    }

    /* compiled from: TimelineViewModel.java */
    /* loaded from: classes11.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5493a;

        static {
            int[] iArr = new int[EditorTrackScene.values().length];
            f5493a = iArr;
            try {
                iArr[EditorTrackScene.MUSIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5493a[EditorTrackScene.FILTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5493a[EditorTrackScene.CAPTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5493a[EditorTrackScene.ADJUST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public igm(TrackLayout trackLayout) {
        this.b = trackLayout;
        trackLayout.setVisibility(0);
        trackLayout.setOnTouchListener(new a());
        trackLayout.setOnMainTrackIconClickListener(this);
        trackLayout.setOnScrollingListener(this);
        trackLayout.setClipScaleListener(this);
    }

    @Override // com.oplus.aiunit.vision.ebe
    public final void A(int i, @NonNull ScrollMode scrollMode, boolean z) {
        nc3 nc3;
        J(i, z);
        ArrayList<nc3> arrayList = this.c.get(0);
        if (arrayList != null) {
            arrayList.forEach(new Consumer(new Rect()) { // from class: com.oplus.aiunit.vision.agm
                public final /* synthetic */ Rect b;

                {
                    this.b = r2;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ClipViewWrapper p = igm.this.p((nc3) obj);
                    if (p != null && p.getVisibility() == 0 && p.getLocalVisibleRect(this.b)) {
                        p.b();
                    }
                }
            });
        }
        long c2 = xmm.c((long) i);
        this.r = c2;
        if (c2 > this.e.getDuration()) {
            this.r = this.e.getDuration();
        }
        if (!this.u && (nc3 = this.s) != null && nc3.f7530a == 0 && !nc3.a(this.r)) {
            F(this.s, ClipSelectType.NONE);
            this.s = null;
        }
        ebe ebe = this.m;
        if (ebe != null) {
            ebe.A(i, scrollMode, z);
        } else {
            kg8.b("TimelineViewModel", 3, "[onScrolling] listener is null.");
        }
        ArrayList arrayList2 = this.n;
        if (arrayList2 == null) {
            kg8.b("TimelineViewModel", 3, "[onScrolling] listeners is null.");
        } else if (arrayList2.isEmpty()) {
            kg8.b("TimelineViewModel", 3, "[onScrolling] listeners is empty.");
        } else {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((ebe) it.next()).A(i, scrollMode, z);
            }
        }
    }

    @UiThread
    public final void B(@NonNull ClipViewWrapper clipViewWrapper) {
        if (clipViewWrapper.getParent() != null) {
            TrackLayout trackLayout = this.b;
            trackLayout.e.removeView(clipViewWrapper);
            if (clipViewWrapper.getClipViewDraw() != null && (clipViewWrapper.getClipViewDraw() instanceof com.oplus.gallery.videoeditorpage.video.business.track.view.c)) {
                ((com.oplus.gallery.videoeditorpage.video.business.track.view.c) clipViewWrapper.getClipViewDraw()).c = null;
            }
            trackLayout.g.removeView(clipViewWrapper);
            trackLayout.i();
        }
    }

    public final void C(int i, int i2, ClipSelectType clipSelectType) {
        nc3 k = k(i, i2);
        if (k == null) {
            kg8.j(3, "TimelineViewModel", cfi.a("[selectClip] clipModel is null. trackIndex = ", i, ", clipIndex = ", i2));
        } else {
            E(k, clipSelectType);
        }
    }

    public final void D(int i, long j, ClipSelectType clipSelectType) {
        nc3 l = l(i, j);
        if (l == null) {
            kg8.j(3, "TimelineViewModel", "[selectClip] clipModel is null. trackIndex = " + i + ", position = " + j);
            return;
        }
        E(l, clipSelectType);
    }

    public final void E(@NonNull nc3 nc3, ClipSelectType clipSelectType) {
        nc3 nc32;
        this.u = true;
        if (clipSelectType != ClipSelectType.NONE) {
            nc32 = nc3;
        } else {
            nc32 = null;
        }
        this.s = nc32;
        i40 i40 = this.w;
        TrackLayout trackLayout = this.b;
        if (i40 != null) {
            trackLayout.removeCallbacks(i40);
        }
        i40 i402 = new i40(1, this, nc3, clipSelectType);
        this.w = i402;
        trackLayout.post(i402);
    }

    @Nullable
    public final ClipViewWrapper F(@NonNull nc3 nc3, ClipSelectType clipSelectType) {
        boolean z;
        ClipViewWrapper p = p(nc3);
        if (p == null) {
            kg8.l("TimelineViewModel", 3, "[updateClipSelectState] clipViewWrapper is null. clipModel = " + nc3, null);
            return null;
        }
        boolean z2 = true;
        if (clipSelectType == ClipSelectType.STRONG) {
            if ((p.A & 2) == 2) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                kg8.G(3, "TimelineViewModel", "[updateClipSelectState] clipViewWrapper not support set strong. clipModel = " + nc3);
                return null;
            }
        }
        if (clipSelectType == ClipSelectType.WEAK) {
            if ((p.A & 4) != 4) {
                z2 = false;
            }
            if (!z2) {
                kg8.G(3, "TimelineViewModel", "[updateClipSelectState] clipViewWrapper not support set weak. clipModel = " + nc3);
                return null;
            }
        }
        p.h = clipSelectType;
        p.d();
        if (clipSelectType != ClipSelectType.NONE) {
            p.bringToFront();
        }
        return p;
    }

    public final void G(Bitmap bitmap) {
        TrackLayout trackLayout = this.b;
        trackLayout.getClass();
        trackLayout.post(new mzl(1, trackLayout, bitmap));
    }

    public final void H(int i, boolean z) {
        this.B = i;
        this.C = z;
        ArrayList<nc3> arrayList = this.c.get(0);
        if (arrayList != null) {
            Iterator<nc3> it = arrayList.iterator();
            while (it.hasNext()) {
                ClipViewWrapper p = p(it.next());
                if (p != null) {
                    p.h(i, z);
                }
            }
        }
    }

    public final int I(long j, ClipSelectType clipSelectType, boolean z) {
        nc3 l;
        if ((this.u && !z) || (l = l(0, j)) == null) {
            return -1;
        }
        f(0, l.b);
        ClipViewWrapper F = F(l, clipSelectType);
        if (F == null) {
            return -1;
        }
        this.s = F.getRelativeData();
        return F.getClipInTrackIndex();
    }

    public final void J(int i, boolean z) {
        ArrayList<nc3> arrayList;
        nc3 k;
        ClipViewWrapper p;
        ClipViewWrapper p2;
        nc3 l;
        if (this.x != null && this.y != null && (arrayList = this.c.get(0)) != null) {
            ClipViewWrapper s = s(0);
            if ((s == null || s.getParent() == null) && (l = l(0, Math.min(xmm.c((long) i), this.e.getDuration()))) != null) {
                e(l, 0, l.b, arrayList.size());
                this.x = l;
                this.y = l;
            }
            if (z) {
                if (this.x != null && this.y != null) {
                    int size = arrayList.size();
                    int i2 = this.x.b;
                    int i3 = i2 - 1;
                    int t = t() / 2;
                    if (i3 >= 0 && (p2 = p(this.x)) != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p2.getLayoutParams();
                        if (marginLayoutParams.getMarginStart() + marginLayoutParams.width >= i - t) {
                            kg8.b("TimelineViewModel", 3, "[updateVideoClipViewsAtNegativeScrolling] add clip view. index = " + i3);
                            nc3 nc3 = arrayList.get(i3);
                            e(nc3, 0, i3, size);
                            this.x = nc3;
                        }
                    }
                    int i4 = this.y.b;
                    int i5 = i4 - 1;
                    if (i5 >= i2) {
                        nc3 nc32 = arrayList.get(i5);
                        ClipViewWrapper p3 = p(this.y);
                        ClipViewWrapper p4 = p(nc32);
                        if (p3 != null && p4 != null && p4.getParent() != null && ((ViewGroup.MarginLayoutParams) p3.getLayoutParams()).getMarginStart() >= t() + i + t) {
                            B(p3);
                            this.y = nc32;
                            mq.b("[updateVideoClipViewsAtNegativeScrolling] remove clip view. index = ", i4, "TimelineViewModel", 3);
                        }
                    }
                }
            } else if (this.x != null && this.y != null) {
                int size2 = arrayList.size();
                int i6 = this.y.b;
                int i7 = i6 + 1;
                int t2 = t() / 2;
                if (i7 < size2 && (p = p(this.y)) != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p.getLayoutParams();
                    if (layoutParams.getMarginStart() + layoutParams.width <= t() + i + t2) {
                        kg8.b("TimelineViewModel", 3, "[updateVideoClipViewsAtPositiveScrolling] add clip view. index = " + i7);
                        nc3 nc33 = arrayList.get(i7);
                        e(nc33, 0, i7, size2);
                        this.y = nc33;
                    }
                }
                int i8 = this.x.b;
                int i9 = i8 + 1;
                if (i9 <= i6 && (k = k(0, i9)) != null) {
                    ClipViewWrapper p5 = p(this.x);
                    ClipViewWrapper p6 = p(k);
                    if (p5 != null && p6 != null && p6.getParent() != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) p5.getLayoutParams();
                        if (layoutParams2.getMarginStart() + layoutParams2.width <= i - t2) {
                            B(p5);
                            this.x = k;
                            mq.b("[updateVideoClipViewsAtPositiveScrolling] remove clip view. index = ", i8, "TimelineViewModel", 3);
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rae
    public final void a(boolean z) {
        rae rae = this.j;
        if (rae != null) {
            rae.a(z);
        }
    }

    @Override // com.oplus.aiunit.vision.rae
    public final void b() {
        rae rae = this.j;
        if (rae != null) {
            rae.b();
        }
    }

    @Override // com.oplus.aiunit.vision.u9e
    public final void c(ClipViewWrapper clipViewWrapper, int i, int i2, int i3, int i4, long j) {
        int indexOfKey;
        SparseArray<ArrayList<nc3>> sparseArray = this.c;
        if (this.d != null && (indexOfKey = sparseArray.indexOfKey(i2)) >= 0) {
            ArrayList<nc3> valueAt = sparseArray.valueAt(indexOfKey);
            nc3 v = this.d.v(i, i2, i3, i4, j, clipViewWrapper.getRelativeData());
            if (v == null) {
                kg8.o("TimelineViewModel", "error position", null);
                return;
            }
            v.f = 0;
            v.f7530a = i2;
            valueAt.remove(i4);
            valueAt.add(i4, v);
            if (clipViewWrapper.x != v) {
                clipViewWrapper.x = v;
            }
            this.f5490a.put(v, clipViewWrapper);
            clipViewWrapper.post(new b(clipViewWrapper));
            CopyOnWriteArrayList<Long> copyOnWriteArrayList = this.i;
            copyOnWriteArrayList.add(Long.valueOf(v.e));
            copyOnWriteArrayList.add(Long.valueOf(v.b() + v.e));
            if (this.z == null) {
                kg8.l("TimelineViewModel", 3, "onDragDrop, mAddClipViewWrapper is null", null);
            } else if (this.e == null) {
                kg8.l("TimelineViewModel", 3, "onDragDrop, mTimeline is null", null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.u9e
    public final void d(nc3 nc3) {
        xmm.f12190a.getClass();
        this.t = (int) (100000.0f / xmm.d);
        Vibrator vibrator = this.f;
        if (vibrator.hasVibrator()) {
            vibrator.vibrate(VibrationEffect.createOneShot(100, -1));
        }
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = this.i;
        copyOnWriteArrayList.remove(Long.valueOf(nc3.e));
        copyOnWriteArrayList.remove(Long.valueOf(nc3.b() + nc3.e));
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01d2  */
    @androidx.annotation.NonNull
    @androidx.annotation.UiThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(@androidx.annotation.NonNull com.oplus.aiunit.vision.nc3 r17, int r18, int r19, int r20) {
        /*
        // Method dump skipped, instructions count: 514
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.igm.e(com.oplus.aiunit.vision.nc3, int, int, int):void");
    }

    public final void f(int i, int i2) {
        for (ClipViewWrapper clipViewWrapper : (List) this.f5490a.values().stream().filter(new Predicate(i2, i) { // from class: com.oplus.aiunit.vision.fgm

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f4126a;
            public final /* synthetic */ int b;

            {
                this.f4126a = r1;
                this.b = r2;
            }

            /* JADX WARNING: Removed duplicated region for block: B:16:0x0023  */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x002e  */
            /* JADX WARNING: Removed duplicated region for block: B:21:0x0030  */
            /* JADX WARNING: Removed duplicated region for block: B:24:0x0036  */
            /* JADX WARNING: Removed duplicated region for block: B:26:0x003b  */
            @Override // java.util.function.Predicate
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final boolean test(java.lang.Object r6) {
                /*
                    r5 = this;
                    com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper r6 = (com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper) r6
                    r0 = 0
                    if (r6 == 0) goto L_0x0046
                    boolean r1 = r6.isSelected()
                    r2 = 1
                    if (r1 != 0) goto L_0x0025
                    com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType r1 = r6.h
                    com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType r3 = com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType.WEAK
                    if (r1 != r3) goto L_0x001f
                    int r1 = r6.A
                    r3 = 4
                    r1 = r1 & r3
                    if (r1 != r3) goto L_0x001a
                    r1 = r2
                    goto L_0x001b
                L_0x001a:
                    r1 = r0
                L_0x001b:
                    if (r1 == 0) goto L_0x001f
                    r1 = r2
                    goto L_0x0020
                L_0x001f:
                    r1 = r0
                L_0x0020:
                    if (r1 == 0) goto L_0x0023
                    goto L_0x0025
                L_0x0023:
                    r1 = r0
                    goto L_0x0026
                L_0x0025:
                    r1 = r2
                L_0x0026:
                    int r3 = r6.getClipInTrackIndex()
                    int r4 = r5.f4126a
                    if (r3 == r4) goto L_0x0030
                    r3 = r2
                    goto L_0x0031
                L_0x0030:
                    r3 = r0
                L_0x0031:
                    r4 = -1
                    int r5 = r5.b
                    if (r5 != r4) goto L_0x003b
                    if (r1 == 0) goto L_0x0046
                    if (r3 == 0) goto L_0x0046
                    goto L_0x0045
                L_0x003b:
                    int r6 = r6.getTrackIndex()
                    if (r6 != r5) goto L_0x0046
                    if (r1 == 0) goto L_0x0046
                    if (r3 == 0) goto L_0x0046
                L_0x0045:
                    r0 = r2
                L_0x0046:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fgm.test(java.lang.Object):boolean");
            }
        }).collect(Collectors.toList())) {
            clipViewWrapper.h = ClipSelectType.NONE;
            clipViewWrapper.d();
        }
    }

    public final long g(List list, boolean z, long j, long j2) {
        boolean z2;
        if (z) {
            z2 = this.g;
        } else {
            z2 = this.h;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long longValue = ((Long) it.next()).longValue();
            long j3 = j + j2;
            long j4 = (long) this.t;
            if (j3 <= j4 + longValue && j3 >= longValue - j4) {
                Vibrator vibrator = this.f;
                if (vibrator.hasVibrator() && !z2) {
                    vibrator.vibrate(VibrationEffect.createOneShot(100, -1));
                    if (z) {
                        this.g = true;
                    } else {
                        this.h = true;
                    }
                }
                return longValue - j;
            }
        }
        if (z) {
            this.g = false;
        } else {
            this.h = false;
        }
        return j2;
    }

    @Override // com.oplus.aiunit.vision.ebe
    public final void h(@NonNull ScrollMode scrollMode) {
        this.u = false;
        ClipViewWrapper s = s(0);
        if (!(s == null || s.getParent() == null)) {
            s.b();
        }
        for (ClipViewWrapper clipViewWrapper : this.f5490a.values()) {
            if (!(clipViewWrapper.getParent() == null || clipViewWrapper.getTrackIndex() != 0 || clipViewWrapper == s)) {
                clipViewWrapper.b();
            }
        }
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ebe) it.next()).h(scrollMode);
            }
        }
    }

    public final Rect i(ClipViewWrapper clipViewWrapper, Rect rect, boolean z) {
        int t = t() >> 1;
        int t2 = (t() >> 1) + ((int) xmm.f(this.e.getDuration()));
        int i = rect.left;
        if (i < t) {
            rect.left = t;
            rect.right = clipViewWrapper.getContentWidth() + t;
        } else if (rect.right > t2) {
            rect.right = t2;
            rect.left = t2 - clipViewWrapper.getContentWidth();
        } else {
            xmm xmm = xmm.f12190a;
            Context context = zt4.f13129a;
            xmm.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            long c2 = xmm.c((long) (i - (t() >> 1)));
            long j = clipViewWrapper.getRelativeData().e;
            long b2 = clipViewWrapper.getRelativeData().b();
            long duration = this.e.getDuration() - b2;
            long j2 = c2 - j;
            rect.left = ((int) xmm.f(g(j(0, duration), true, j, j2) + j)) + (t() >> 1);
            long g = g(j(b2 + 0, duration + b2), false, j + b2, j2);
            if (j2 != g) {
                rect.left = ((int) xmm.f(g + j)) + (t() >> 1);
            }
        }
        int a2 = (rect.top + ((wc3.a(false) + wc3.b()) >> 1)) / (wc3.a(false) + wc3.b());
        if (!z) {
            a2 = clipViewWrapper.getTrackIndex() - 1;
        }
        int a3 = (wc3.a(false) + wc3.b()) * a2;
        rect.top = a3;
        rect.bottom = wc3.a(false) + a3;
        int a4 = ((wc3.a(false) + wc3.b()) * this.p) - wc3.b();
        if (rect.top < 0) {
            rect.top = 0;
            rect.bottom = wc3.a(false) + 0;
        } else if (rect.bottom > a4) {
            rect.bottom = a4;
            rect.top = a4 - wc3.a(false);
        }
        return rect;
    }

    public final ArrayList<Long> j(long j, long j2) {
        boolean z;
        long j3 = j - 100000;
        long j4 = j2 + 100000;
        ArrayList<Long> arrayList = new ArrayList<>();
        Iterator<Long> it = this.i.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Long next = it.next();
            if (next.longValue() >= j3 && next.longValue() <= j4) {
                Iterator<Long> it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (Math.abs(it2.next().longValue() - next.longValue()) <= DefaultAudioSink.MIN_AUDIO_UNDERRUN_OFFSET_US) {
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    arrayList.add(next);
                }
            }
        }
        long c2 = xmm.c((long) this.b.getLayoutScrollX());
        if (c2 >= j3 && c2 <= j4) {
            Iterator<Long> it3 = arrayList.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (Math.abs(it3.next().longValue() - c2) <= DefaultAudioSink.MIN_AUDIO_UNDERRUN_OFFSET_US) {
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
            if (z) {
                arrayList.add(Long.valueOf(c2));
            }
        }
        return arrayList;
    }

    @Nullable
    public final nc3 k(int i, int i2) {
        if (i < 0 || i > this.c.size() - 1) {
            StringBuilder a2 = be8.a("[getClipModel] trackIndex is out of size. trackIndex = ", i, ", size = ");
            a2.append(this.c.size());
            kg8.j(3, "TimelineViewModel", a2.toString());
            return null;
        }
        ArrayList<nc3> arrayList = this.c.get(this.c.keyAt(i));
        if (i2 >= 0 && i2 <= arrayList.size() - 1) {
            return arrayList.get(i2);
        }
        StringBuilder a3 = be8.a("[getClipModel] clipIndex is out of size. clipIndex = ", i2, ", size = ");
        a3.append(arrayList.size());
        kg8.j(3, "TimelineViewModel", a3.toString());
        return null;
    }

    @Nullable
    public final nc3 l(int i, long j) {
        if (i < 0 || i > this.c.size() - 1) {
            StringBuilder a2 = be8.a("[getClipModel] trackIndex is out of size. trackIndex = ", i, ", size = ");
            a2.append(this.c.size());
            a2.append(", position = ");
            a2.append(j);
            kg8.j(3, "TimelineViewModel", a2.toString());
            return null;
        }
        ArrayList<nc3> arrayList = this.c.get(this.c.keyAt(i));
        Optional<nc3> findFirst = arrayList.stream().filter(new Predicate(j) { // from class: com.oplus.aiunit.vision.cgm

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ long f2790a;

            {
                this.f2790a = r1;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                if (this.f2790a == ((nc3) obj).e) {
                    return true;
                }
                return false;
            }
        }).findFirst();
        if (findFirst.isPresent()) {
            return findFirst.get();
        }
        Optional<nc3> findFirst2 = arrayList.stream().filter(new Predicate(j) { // from class: com.oplus.aiunit.vision.egm

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ long f3677a;

            {
                this.f3677a = r1;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((nc3) obj).a(this.f3677a);
            }
        }).findFirst();
        if (findFirst2.isPresent()) {
            return findFirst2.get();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.f6a
    public final void m() {
        this.u = true;
        this.q = xmm.c((long) this.b.getLayoutScrollX());
        f6a f6a = this.o;
        if (f6a != null) {
            f6a.m();
        }
    }

    @Override // com.oplus.aiunit.vision.rae
    public final void n(int i, boolean z) {
        this.B = i;
        this.C = z;
        rae rae = this.j;
        if (rae != null) {
            rae.n(i, z);
        }
    }

    @Nullable
    public final ClipViewWrapper o(int i, long j) {
        nc3 l = l(i, j);
        if (l == null) {
            return null;
        }
        return p(l);
    }

    @Override // com.oplus.aiunit.vision.ebe
    public final void onBegin() {
        ebe ebe = this.m;
        if (ebe != null) {
            ebe.onBegin();
        }
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ebe) it.next()).onBegin();
            }
        }
    }

    @Nullable
    public final ClipViewWrapper p(@NonNull nc3 nc3) {
        return this.f5490a.get(nc3);
    }

    @Override // com.oplus.aiunit.vision.rae
    public final void q() {
        rae rae = this.j;
        if (rae != null) {
            rae.q();
        }
    }

    public final int r(long j) {
        if (j > this.e.getDuration()) {
            j = this.e.getDuration();
        }
        ArrayList<nc3> arrayList = this.c.get(1);
        int i = -1;
        if (arrayList == null) {
            return -1;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            nc3 nc3 = arrayList.get(i2);
            if (p(nc3) != null && nc3.a(j)) {
                i = nc3.b;
            }
        }
        return i;
    }

    @Nullable
    public final ClipViewWrapper s(int i) {
        TrackLayout trackLayout = this.b;
        if (trackLayout == null) {
            return null;
        }
        return o(i, xmm.c((long) trackLayout.getLayoutScrollX()));
    }

    public final int t() {
        TrackLayout trackLayout = this.b;
        if (trackLayout.getWidth() > 0) {
            return trackLayout.getWidth();
        }
        return ogj.g;
    }

    public final void u(long j) {
        boolean z;
        TrackLayout trackLayout = this.b;
        int layoutScrollX = trackLayout.getLayoutScrollX();
        int f = (int) xmm.f(j);
        nc3 nc3 = this.y;
        if (nc3 == null || j <= nc3.c()) {
            TrackHorizontalScrollView trackHorizontalScrollView = trackLayout.c;
            if (trackHorizontalScrollView != null) {
                trackHorizontalScrollView.e(f, ScrollMode.PLAY);
                return;
            }
            return;
        }
        boolean z2 = trackLayout.f15819a;
        if (z2) {
            f = trackLayout.j - f;
        }
        if (f <= layoutScrollX) {
            f++;
        }
        StringBuilder a2 = bl2.a("[layoutScrollToXPositionByPlay] will add new clip. startX = ", layoutScrollX, ", scrollX = ", f, ", position = ");
        a2.append(j);
        kg8.b("TimelineViewModel", 3, a2.toString());
        if (f < layoutScrollX) {
            z = true;
        } else {
            z = false;
        }
        J(f, z);
        if (z2) {
            f = trackLayout.j - f;
        }
        trackLayout.post(new dnm(trackLayout, new Runnable(j, f) { // from class: com.oplus.aiunit.vision.hgm
            public final /* synthetic */ long b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long j2 = this.b;
                igm igm = igm.this;
                ClipViewWrapper o = igm.o(0, j2);
                if (o != null) {
                    igm.f(0, o.getClipInTrackIndex());
                }
                TrackHorizontalScrollView trackHorizontalScrollView2 = igm.b.c;
                if (trackHorizontalScrollView2 != null) {
                    trackHorizontalScrollView2.e(this.c, ScrollMode.PLAY);
                }
            }
        }, true));
    }

    public final long v(@NonNull ClipViewWrapper clipViewWrapper, long j, boolean z) {
        ArrayList<nc3> valueAt;
        ArrayList<nc3> valueAt2;
        long j2;
        long j3 = j;
        int i = (j3 > 0 ? 1 : (j3 == 0 ? 0 : -1));
        if (i == 0) {
            return j3;
        }
        nc3 relativeData = clipViewWrapper.getRelativeData();
        if (relativeData == null) {
            return j3;
        }
        long j4 = (long) ((relativeData.j() * ((double) j3)) + ((double) relativeData.s));
        nc3 nc3 = null;
        if (z) {
            if (i < 0) {
                long g = g(this.l, false, relativeData.h(), j);
                long j5 = relativeData.c;
                if ((j4 - j5) - SDKConfig.CWR_TIME <= 100000) {
                    return (long) (((double) ((j5 + 100000) - relativeData.s)) / relativeData.j());
                }
                return g;
            } else if (relativeData.f()) {
                long g2 = g(this.l, false, relativeData.h(), j);
                if (!relativeData.g()) {
                    return g2;
                }
                if (j4 + SDKConfig.CWR_TIME >= relativeData.d()) {
                    return (long) (((double) (relativeData.d() - relativeData.s)) / relativeData.j());
                }
                return g2;
            } else {
                SparseArray<ArrayList<nc3>> sparseArray = this.c;
                int indexOfKey = sparseArray.indexOfKey(relativeData.f7530a);
                if (indexOfKey >= 0 && (valueAt2 = sparseArray.valueAt(indexOfKey)) != null) {
                    int i2 = relativeData.b + 1;
                    if (i2 < valueAt2.size()) {
                        Iterator<nc3> it = valueAt2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            nc3 next = it.next();
                            if (next.b == i2) {
                                nc3 = next;
                                break;
                            }
                        }
                    }
                    long i3 = relativeData.i() - relativeData.d;
                    if (nc3 != null) {
                        j2 = nc3.e;
                    } else {
                        j2 = this.e.getDuration();
                    }
                    long c2 = j2 - relativeData.c();
                    if (Math.abs(i3) >= c2) {
                        if (c2 - j3 <= 0) {
                            return c2;
                        }
                        return g(this.l, false, relativeData.c(), j);
                    } else if (i3 >= 0) {
                        if (j3 > i3) {
                            return i3;
                        }
                        return g(this.l, false, relativeData.c(), j);
                    }
                }
                return j3;
            }
        } else if (i > 0) {
            long g3 = g(this.k, true, relativeData.e, j);
            long j6 = relativeData.d;
            if ((j6 - j4) - SDKConfig.CWR_TIME <= 100000) {
                return (long) (((double) ((j6 - relativeData.s) - 100000)) / relativeData.j());
            }
            return g3;
        } else if (relativeData.f()) {
            long g4 = g(this.k, true, relativeData.e, j);
            if (j4 <= SDKConfig.CWR_TIME) {
                return (long) (((double) (-relativeData.s)) / relativeData.j());
            }
            return g4;
        } else {
            SparseArray<ArrayList<nc3>> sparseArray2 = this.c;
            int indexOfKey2 = sparseArray2.indexOfKey(relativeData.f7530a);
            if (indexOfKey2 >= 0 && (valueAt = sparseArray2.valueAt(indexOfKey2)) != null) {
                int i4 = relativeData.b;
                if (i4 >= 1) {
                    Iterator<nc3> it2 = valueAt.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        nc3 next2 = it2.next();
                        if (next2.b == i4 - 1) {
                            nc3 = next2;
                            break;
                        }
                    }
                }
                long min = Math.min(relativeData.c, relativeData.e);
                if (nc3 != null) {
                    long b2 = relativeData.e - (nc3.b() + nc3.e);
                    if (min >= b2) {
                        if (b2 + j3 <= 0) {
                            return (nc3.b() + nc3.e) - relativeData.e;
                        }
                        return g(this.k, true, relativeData.e, j);
                    } else if (min >= 0) {
                        if (min + j3 <= 0) {
                            return -min;
                        }
                        return g(this.k, true, relativeData.e, j);
                    }
                } else {
                    if (min + j3 <= 0) {
                        j3 = -min;
                    }
                    return g(this.k, true, relativeData.e, j3);
                }
            }
            return j3;
        }
    }

    public final void w(@NonNull ClipViewWrapper clipViewWrapper, ClipSelectType clipSelectType) {
        boolean z;
        if ((clipViewWrapper.A & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.s = clipViewWrapper.getRelativeData();
            e6a e6a = this.d;
            if (e6a != null) {
                e6a.l(clipViewWrapper, clipSelectType);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.rae
    public final boolean x() {
        rae rae = this.j;
        if (rae != null) {
            return rae.x();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.f6a
    public final void y(float f) {
        ITimeline iTimeline = this.e;
        this.e = iTimeline;
        TrackLayout trackLayout = this.b;
        trackLayout.k(iTimeline);
        int f2 = (int) xmm.f(this.q);
        trackLayout.c.e(f2, ScrollMode.SCALE);
        J(f2, false);
        J(f2, true);
        trackLayout.h();
        SparseArray<ArrayList<nc3>> clone = this.c.clone();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < clone.size(); i++) {
            ClipViewWrapper s = s(i);
            if (s != null) {
                arrayList.add(s);
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ClipViewWrapper clipViewWrapper = (ClipViewWrapper) arrayList.get(i2);
            if (clipViewWrapper != null) {
                clipViewWrapper.bringToFront();
            }
        }
        f6a f6a = this.o;
        if (f6a != null) {
            f6a.y(f);
        }
    }

    @Override // com.oplus.aiunit.vision.f6a
    public final void z() {
        this.b.c.e((int) xmm.f(this.q), ScrollMode.SCALE);
        this.u = false;
        f6a f6a = this.o;
        if (f6a != null) {
            f6a.z();
        }
    }
}
