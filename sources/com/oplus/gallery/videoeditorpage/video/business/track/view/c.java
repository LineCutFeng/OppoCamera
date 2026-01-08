package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.aiunit.vision.brc;
import com.oplus.aiunit.vision.ewi;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.vnk;
import com.oplus.aiunit.vision.wc3;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.a;
import com.oplus.gallery.videoeditorpage.video.business.track.view.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: VideoClipView.java */
/* loaded from: classes11.dex */
public class c extends a {
    public static final int G;
    public static final int H;
    public static final int I;
    public static final int N;
    public static final long O;
    public NvsIconGenerator h;
    public long i;
    public long j;
    public String k;
    public float l;
    public Matrix m;
    public Bitmap n;
    public Path o;
    public Paint.FontMetrics p;
    public com.oplus.aiunit.vision.c q;
    public nc3 s;
    public boolean v;
    public static final int C = ClipViewWrapper.H;
    public static final int D = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_1_5);
    public static final int E = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_3);
    public static final int F = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_12);
    public static final float J = zt4.f13129a.getResources().getDimension(R$dimen.text_size_9);
    public static final int K = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_track_clip_label_margin);
    public static final int L = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_1);
    public static final float M = zt4.f13129a.getResources().getDimension(R$dimen.text_size_8);
    public static final int P = (int) zt4.f13129a.getResources().getDimension(R$dimen.editor_key_frame_half_width);
    public static final int Q = (int) zt4.f13129a.getResources().getDimension(R$dimen.editor_key_frame_half_height);
    public static final int R = (int) zt4.f13129a.getResources().getDimension(R$dimen.editor_key_frame_select_half_width);
    public static final int S = (int) zt4.f13129a.getResources().getDimension(R$dimen.editor_key_frame_select_half_height);
    public final Bitmap d = BitmapFactory.decodeResource(zt4.f13129a.getResources(), R$drawable.engine_key_frame_icon);
    public final Bitmap e = BitmapFactory.decodeResource(zt4.f13129a.getResources(), R$drawable.engine_key_frame_select_icon);
    public final Rect f = new Rect();
    public final HashMap<Long, Pair<Long, Bitmap>> g = new HashMap<>();
    public boolean r = true;
    public Boolean t = Boolean.FALSE;
    public Bitmap u = null;
    public boolean w = false;
    public int x = 0;
    public long y = -1;
    public long z = -1;
    public boolean A = false;
    public int B = 0;

    static {
        Resources resources = zt4.f13129a.getResources();
        int i = R$dimen.dp_2;
        G = resources.getDimensionPixelSize(i);
        H = zt4.f13129a.getResources().getDimensionPixelSize(i);
        I = zt4.f13129a.getResources().getDimensionPixelSize(i);
        int a2 = wc3.a(true);
        N = a2;
        xmm xmm = xmm.f12190a;
        long j = (long) a2;
        Context context = zt4.f13129a;
        xmm.getClass();
        O = xmm.d(j, context);
    }

    @Override // com.oplus.aiunit.vision.g6a
    public void a() {
        int i;
        nc3 nc3 = this.s;
        if (nc3 != null) {
            i = nc3.b;
        } else {
            i = -1;
        }
        kg8.b("VideoClipView", 3, "[clearDrawData] clipIndex = " + i);
        i(true);
        NvsIconGenerator nvsIconGenerator = this.h;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.cancelTask(0);
            HashMap<Long, Pair<Long, Bitmap>> hashMap = this.g;
            Pair<Long, Bitmap> pair = hashMap.get(0L);
            if (pair != null && pair.second == null) {
                hashMap.remove(0L);
            }
            this.h.setIconCallback(null);
            if (!this.h.isReleased()) {
                this.h.release();
            }
            this.h = null;
        }
    }

    @Override // com.oplus.aiunit.vision.g6a
    public void b(@NonNull ClipViewWrapper clipViewWrapper, String str, long j, long j2) {
        boolean z;
        if (!TextUtils.isEmpty(str)) {
            nc3 relativeData = clipViewWrapper.getRelativeData();
            this.s = relativeData;
            brc brc = (brc) relativeData.i;
            boolean equals = str.equals(this.k);
            HashMap<Long, Pair<Long, Bitmap>> hashMap = this.g;
            boolean z2 = true;
            if (!equals) {
                this.k = str;
                this.A = ewi.f(brc.i1(), ewi.b("2K"));
                i(true);
                hashMap.clear();
                this.n = null;
            }
            StringBuilder sb = new StringBuilder("[refreshUi] clipIndex = ");
            sb.append(clipViewWrapper.getClipInTrackIndex());
            sb.append(", trimIn = ");
            sb.append(j);
            ogc.b(sb, ", trimOut = ", j2, ", is2K = ");
            sb.append(this.A);
            sb.append(", isDolbyVideo = ");
            if ((brc.V & 4) == 4) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", lastThumbnail = ");
            sb.append(this.n);
            kg8.b("VideoClipView", 3, sb.toString());
            boolean z3 = this.A;
            if ((brc.V & 4) != 4) {
                z2 = false;
            }
            if (z2) {
                boolean z4 = z3 ? 1 : 0;
                char c = z3 ? 1 : 0;
                z3 = z4 | true;
            }
            int i = z3 ? 1 : 0;
            int i2 = z3 ? 1 : 0;
            int i3 = z3 ? 1 : 0;
            this.B = i;
            if (this.h == null) {
                NvsIconGenerator nvsIconGenerator = new NvsIconGenerator();
                this.h = nvsIconGenerator;
                nvsIconGenerator.setIconCallback(new NvsIconGenerator.IconCallback(clipViewWrapper, str) { // from class: com.oplus.aiunit.vision.hcn
                    public final /* synthetic */ ClipViewWrapper b;
                    public final /* synthetic */ String c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
                    public final void onIconReady(Bitmap bitmap, long j3, long j4) {
                        String str2;
                        boolean z5;
                        c cVar = c.this;
                        ClipViewWrapper clipViewWrapper2 = this.b;
                        if (bitmap == null) {
                            cVar.getClass();
                            kg8.l("VideoClipView", 3, "[refreshUi] onIconReady: position = " + j3 + ", taskId = " + j4 + ", clipIndex = " + clipViewWrapper2.getClipInTrackIndex(), null);
                            return;
                        }
                        if (j3 == cVar.i) {
                            cVar.n = bitmap;
                            xmm.i(this.c, bitmap, cVar.i, clipViewWrapper2.getClipInTrackIndex());
                        }
                        boolean z6 = true;
                        if (j3 != cVar.i) {
                            if (j3 < cVar.y || j3 > cVar.z) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (!z5) {
                                z6 = false;
                            }
                        }
                        StringBuilder sb2 = new StringBuilder("[refreshUi] ");
                        if (z6) {
                            str2 = "onIconReadyAndDraw:";
                        } else {
                            str2 = "onIconReady:";
                        }
                        sb2.append(str2);
                        sb2.append(" position = ");
                        sb2.append(j3);
                        ogc.b(sb2, ", taskId = ", j4, ", clipIndex = ");
                        sb2.append(clipViewWrapper2.getClipInTrackIndex());
                        kg8.b("VideoClipView", 3, sb2.toString());
                        cVar.g.put(Long.valueOf(j3), new Pair<>(Long.valueOf(j4), bitmap));
                        if (z6) {
                            clipViewWrapper2.b();
                        }
                    }
                });
            }
            if (this.n == null || this.i != j) {
                Bitmap iconFromCache = this.h.getIconFromCache(this.k, j, this.B);
                this.n = iconFromCache;
                if (iconFromCache == null) {
                    Pair<Long, Bitmap> pair = hashMap.get(Long.valueOf(j));
                    if (pair != null) {
                        this.n = (Bitmap) pair.second;
                    } else {
                        long icon = this.h.getIcon(this.k, j, this.B);
                        if (hashMap.get(Long.valueOf(j)) == null) {
                            hashMap.put(Long.valueOf(j), new Pair<>(Long.valueOf(icon), null));
                        }
                        StringBuilder a2 = gq.a("[refreshUi] getIcon: position = ", j, ", taskId = ");
                        a2.append(icon);
                        a2.append(", clipIndex = ");
                        a2.append(clipViewWrapper.getClipInTrackIndex());
                        kg8.b("VideoClipView", 3, a2.toString());
                    }
                }
            }
            this.i = j;
            this.j = j2;
            clipViewWrapper.b();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:79:0x01f6  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x024d  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x025d  */
    @Override // com.oplus.aiunit.vision.g6a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(@androidx.annotation.NonNull android.graphics.Canvas r22, @androidx.annotation.NonNull com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper r23) {
        /*
        // Method dump skipped, instructions count: 1170
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.c.c(android.graphics.Canvas, com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x016d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(@androidx.annotation.NonNull android.graphics.Canvas r20) {
        /*
        // Method dump skipped, instructions count: 382
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.c.d(android.graphics.Canvas):void");
    }

    public final void e(@NonNull Canvas canvas, String str, @NonNull RectF rectF) {
        Paint paint = this.b;
        if (paint == null) {
            kg8.l("VideoClipView", 3, "[drawDurationLabelOnCanvas] paint is null", null);
            return;
        }
        paint.setColor(d.g);
        float f = d.f;
        canvas.drawRoundRect(rectF, f, f, this.b);
        this.b.setStyle(Paint.Style.FILL);
        this.b.setColor(d.d);
        canvas.drawText(str, rectF.left + ((float) E), this.l, this.b);
        a.AbstractC1045a aVar = this.c;
        if (aVar != null && !this.v) {
            ((vnk) aVar).b(VideoLabelType.DURATION, null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        if (r0 > r5) goto L_0x0022;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair<java.lang.Integer, java.lang.Integer> f(int r5) {
        /*
            r4 = this;
            int r0 = com.oplus.aiunit.vision.ogj.g
            boolean r1 = r4.r
            android.graphics.Rect r2 = r4.f
            r3 = 0
            if (r1 == 0) goto L_0x0018
            int r0 = r2.left
            int r1 = com.oplus.gallery.videoeditorpage.video.business.track.view.c.N
            int r0 = r0 - r1
            if (r0 >= 0) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r3 = r0
        L_0x0012:
            int r0 = r2.right
            int r0 = r0 + r1
            if (r0 <= r5) goto L_0x0028
            goto L_0x0022
        L_0x0018:
            int r1 = r2.left
            if (r1 >= 0) goto L_0x0024
            int r0 = java.lang.Math.min(r5, r0)
            int r3 = r5 - r0
        L_0x0022:
            r0 = r5
            goto L_0x0028
        L_0x0024:
            int r0 = java.lang.Math.min(r5, r0)
        L_0x0028:
            boolean r4 = r4.f15828a
            if (r4 == 0) goto L_0x002f
            int r1 = r5 - r0
            goto L_0x0030
        L_0x002f:
            r1 = r3
        L_0x0030:
            if (r4 == 0) goto L_0x0034
            int r0 = r5 - r3
        L_0x0034:
            android.util.Pair r4 = new android.util.Pair
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.<init>(r5, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.c.f(int):android.util.Pair");
    }

    public final long g(long j) {
        double d;
        nc3 nc3 = this.s;
        if (nc3 != null) {
            d = nc3.j();
        } else {
            d = 1.0d;
        }
        return (long) (((double) xmm.c(j)) * d);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0031 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(@androidx.annotation.NonNull com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper r8) {
        /*
            r7 = this;
            boolean r0 = r7.r
            r1 = 1
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            android.graphics.Paint r0 = r7.b
            r2 = 0
            r3 = 3
            java.lang.String r4 = "VideoClipView"
            if (r0 != 0) goto L_0x0014
            java.lang.String r7 = "[drawEffectText] paint is null"
            com.oplus.aiunit.vision.kg8.l(r4, r3, r7, r2)
            return r1
        L_0x0014:
            boolean r0 = r8.isSelected()
            r5 = 0
            if (r0 != 0) goto L_0x0032
            com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType r0 = r8.h
            com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType r6 = com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType.WEAK
            if (r0 != r6) goto L_0x002e
            int r8 = r8.A
            r0 = 4
            r8 = r8 & r0
            if (r8 != r0) goto L_0x0029
            r8 = r1
            goto L_0x002a
        L_0x0029:
            r8 = r5
        L_0x002a:
            if (r8 == 0) goto L_0x002e
            r8 = r1
            goto L_0x002f
        L_0x002e:
            r8 = r5
        L_0x002f:
            if (r8 != 0) goto L_0x0032
            return r1
        L_0x0032:
            com.oplus.aiunit.vision.nc3 r7 = r7.s
            boolean r7 = r7.f()
            if (r7 != 0) goto L_0x0040
            java.lang.String r7 = "[drawTimeLabel] Clip is not in main track"
            com.oplus.aiunit.vision.kg8.l(r4, r3, r7, r2)
            return r1
        L_0x0040:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.c.h(com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper):boolean");
    }

    public final void i(boolean z) {
        boolean z2;
        Iterator<Map.Entry<Long, Pair<Long, Bitmap>>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Long, Pair<Long, Bitmap>> next = it.next();
            if (!(this.h == null || next.getKey().longValue() == 0)) {
                if (!z) {
                    long longValue = next.getKey().longValue();
                    if (longValue < this.y || longValue > this.z) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                    }
                }
                this.h.cancelTask(((Long) next.getValue().first).longValue());
                it.remove();
                kg8.b("VideoClipView", 3, "[removeThumbnailTask] position = " + next.getKey() + ", taskId = " + next.getValue());
            }
        }
    }

    public final void j(int i) {
        int i2;
        int i3 = ogj.g;
        Rect rect = this.f;
        int i4 = rect.left;
        int i5 = rect.right;
        if (!this.r) {
            if (i4 < 0) {
                i4 = i - Math.min(i, i3);
                i5 = i;
            } else {
                i5 = Math.min(i, i3);
                i4 = 0;
            }
        }
        boolean z = this.f15828a;
        if (z) {
            i2 = i - i5;
        } else {
            i2 = i4;
        }
        if (z) {
            i5 = i - i4;
        }
        long g = g((long) i2) + this.i;
        long g2 = g((long) i5) + this.i;
        long j = O;
        this.y = (g / j) * j;
        this.z = ((g2 / j) + 2) * j;
    }
}
