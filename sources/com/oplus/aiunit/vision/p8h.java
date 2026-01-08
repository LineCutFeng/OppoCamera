package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.c;

/* compiled from: PictureClipView.java */
/* loaded from: classes11.dex */
public final class p8h extends c {
    @Override // com.oplus.gallery.videoeditorpage.video.business.track.view.c, com.oplus.aiunit.vision.g6a
    public final void a() {
        if (this.n != null) {
            this.n = null;
        }
        super.a();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.track.view.c, com.oplus.aiunit.vision.g6a
    public final void b(@NonNull ClipViewWrapper clipViewWrapper, String str, long j, long j2) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder a2 = gq.a("[refreshUi] trimIn = ", j, ", trimOut = ");
            a2.append(j2);
            a2.append(", clipIndex = ");
            a2.append(clipViewWrapper.getClipInTrackIndex());
            a2.append(", lastThumbnail = ");
            a2.append(this.n);
            kg8.b("PictureClipView", 3, a2.toString());
            this.i = j;
            this.j = j2;
            if (!str.equals(this.k) || this.n == null) {
                if (!str.equals(this.k)) {
                    this.k = str;
                }
                if (this.n == null) {
                    xmm.f12190a.getClass();
                    Bitmap bitmap = xmm.f;
                    if (bitmap != null) {
                        this.n = bitmap;
                        kg8.b("PictureClipView", 3, "[refreshUi] setFirstThumbnail: " + bitmap);
                        clipViewWrapper.b();
                    }
                }
                NvsIconGenerator nvsIconGenerator = this.h;
                if (nvsIconGenerator == null) {
                    nvsIconGenerator = new NvsIconGenerator();
                    this.h = nvsIconGenerator;
                    nvsIconGenerator.setIconCallback(new NvsIconGenerator.IconCallback(clipViewWrapper, str) { // from class: com.oplus.aiunit.vision.o8h
                        public final /* synthetic */ ClipViewWrapper b;
                        public final /* synthetic */ String c;

                        {
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
                        public final void onIconReady(Bitmap bitmap2, long j3, long j4) {
                            p8h p8h = p8h.this;
                            p8h.getClass();
                            kg8.b("PictureClipView", 3, "[refreshUi] onIconReady: position = " + j3 + ", taskId = " + j4 + ", bitmap = " + bitmap2);
                            if (bitmap2 != null) {
                                ClipViewWrapper clipViewWrapper2 = this.b;
                                xmm.i(this.c, bitmap2, 0, clipViewWrapper2.getClipInTrackIndex());
                                p8h.n = bitmap2;
                                clipViewWrapper2.b();
                            }
                        }
                    });
                }
                Bitmap iconFromCache = nvsIconGenerator.getIconFromCache(this.k, 0, 0);
                if (iconFromCache != null) {
                    this.n = iconFromCache;
                    clipViewWrapper.b();
                    kg8.b("PictureClipView", 3, "[refreshUi] getIconFromCache: position = 0");
                    return;
                }
                long icon = nvsIconGenerator.getIcon(str, 0, 0);
                kg8.b("PictureClipView", 3, "[refreshUi] getIcon: position = 0, taskId = " + icon);
                clipViewWrapper.b();
                return;
            }
            clipViewWrapper.b();
            kg8.b("PictureClipView", 3, "[refreshUi] draw last thumbnail");
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.track.view.c, com.oplus.aiunit.vision.g6a
    public final void c(@NonNull Canvas canvas, @NonNull ClipViewWrapper clipViewWrapper) {
        if (this.n != null) {
            super.c(canvas, clipViewWrapper);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.track.view.c
    public final void d(@NonNull Canvas canvas) {
        double d;
        int i;
        Pair<Integer, Integer> f = f(canvas.getWidth());
        int abs = Math.abs(((Integer) f.second).intValue() - ((Integer) f.first).intValue());
        int i2 = c.N;
        int i3 = (abs / i2) + 5;
        int g = (int) ((g((long) ((Integer) f.first).intValue()) + this.i) / g((long) i2));
        long j = this.i;
        nc3 nc3 = this.s;
        if (nc3 != null) {
            d = nc3.j();
        } else {
            d = 1.0d;
        }
        int f2 = (int) ((long) (((double) xmm.f(j)) / d));
        j(canvas.getWidth());
        for (int i4 = g; i4 <= i3 + g; i4++) {
            Bitmap bitmap = this.n;
            int i5 = 0;
            if (bitmap == null && (bitmap = this.h.getIconFromCache(this.k, 0, 0)) != null) {
                this.n = bitmap;
            }
            if (bitmap == null) {
                xmm.f12190a.getClass();
                Bitmap bitmap2 = xmm.f;
                if (bitmap2 != null) {
                    this.n = bitmap2;
                    bitmap = bitmap2;
                }
            }
            if (bitmap != null) {
                float f3 = (float) i2;
                float f4 = 1.0f * f3;
                float width = f4 / ((float) bitmap.getWidth());
                float height = f4 / ((float) bitmap.getHeight());
                float max = Math.max(height, width);
                if (width > height) {
                    i5 = (int) (((((float) bitmap.getHeight()) * width) - f3) / 2.0f);
                }
                this.m.setScale(max, max);
                if (this.f15828a) {
                    i = (canvas.getWidth() - ((i4 + 1) * i2)) + f2;
                } else {
                    i = (i4 * i2) - f2;
                }
                this.m.postTranslate((float) i, (float) (-i5));
                canvas.drawBitmap(bitmap, this.m, this.b);
            }
        }
    }
}
