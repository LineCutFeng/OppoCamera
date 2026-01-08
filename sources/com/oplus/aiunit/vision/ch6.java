package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.Size;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.meicam.sdk.NvsLiveWindow;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.output.task.SaveType;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.GalleryVideoThumbnailView;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;

/* compiled from: EditorEngine.java */
/* loaded from: classes11.dex */
public abstract class ch6 {
    public SaveType k = SaveType.VIDEO;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2793a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public int h = 30;
    public int i = VideoUtils.VIDEO_RESOLUTION_1920;
    public int j = VideoUtils.VIDEO_RESOLUTION_1080;

    /* compiled from: EditorEngine.java */
    /* loaded from: classes11.dex */
    public interface a {
        void w(ITimeline iTimeline, boolean z);
    }

    /* compiled from: EditorEngine.java */
    /* loaded from: classes11.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public Size f2794a;
        public float b;
        public String c;
        public boolean d = false;

        @NonNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("NvsFileInfo{mSize=");
            sb.append(this.f2794a);
            sb.append(", mFps=");
            sb.append(this.b);
            sb.append(", mCodecMimeType='");
            return vdo.a(sb, this.c, "'}");
        }
    }

    public abstract NvsLiveWindow A();

    public abstract long B();

    public abstract long C();

    public abstract long D();

    public abstract b E(String str);

    public abstract irc F();

    public abstract int G(String str);

    public abstract boolean H(int i, Context context);

    public abstract void I();

    public abstract boolean J();

    public abstract boolean K();

    public abstract PointF L(PointF pointF);

    public abstract PointF M(PointF pointF);

    public abstract PointF N(PointF pointF);

    public final void O(boolean z) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((a) it.next()).w(t(), z);
        }
    }

    public abstract void P();

    public abstract void Q(BaseCaption baseCaption);

    public abstract void R(ViewGroup viewGroup);

    public final void S(moa moa) {
        this.b.remove(moa);
    }

    public final void T(rpa rpa) {
        kg8.e("EditorEngine", "removeVideoPlayerListener", null);
        this.f2793a.remove(rpa);
    }

    public abstract void U();

    public abstract void V(int i);

    public abstract void W(ITimeline iTimeline, boolean z);

    public abstract void X(Integer num);

    public abstract void Y(xcj xcj);

    public abstract boolean Z(wcj wcj, String str);

    public final void a(jla jla) {
        ArrayList arrayList = this.d;
        if (!arrayList.contains(jla)) {
            arrayList.add(jla);
        }
    }

    public abstract void a0(int i, long j);

    public final void b(moa moa) {
        ArrayList arrayList = this.b;
        if (!arrayList.contains(moa)) {
            arrayList.add(moa);
        }
    }

    public abstract void b0(long j);

    public final void c(rpa rpa) {
        ArrayList arrayList = this.f2793a;
        if (!arrayList.contains(rpa)) {
            arrayList.add(rpa);
        }
    }

    public abstract void c0(float[] fArr, boolean z);

    public abstract BaseCaption d(@NonNull m13 m13);

    public abstract void d0(float[] fArr);

    public abstract void e(HashMap hashMap);

    public abstract void e0();

    public abstract void f(Boolean bool);

    public abstract void f0();

    public abstract boolean g(int i, int i2);

    public abstract void g0(float f, float f2);

    public abstract void h();

    public abstract void h0(RelativeLayout relativeLayout);

    public abstract boolean i(String str);

    public abstract MeicamTimeline i0(ITimeline iTimeline);

    public abstract void j(int i);

    public abstract void j0(vu6 vu6);

    public abstract MeicamTimeline k();

    public abstract void k0(GalleryVideoThumbnailView galleryVideoThumbnailView, long j, int i);

    public abstract jrc l(String str);

    public abstract void l0(GalleryVideoThumbnailView galleryVideoThumbnailView);

    public abstract boolean m();

    public abstract void m0(long j, long j2);

    public abstract void n();

    public abstract void n0();

    public abstract void o();

    public abstract void o0();

    public abstract gpc p(String str);

    public final boolean p0(ITimeline iTimeline) {
        try {
            if (i0(iTimeline) == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            kg8.l("EditorEngine", 3, "trySetTimeline failed, exception = " + e.getMessage(), null);
            return false;
        }
    }

    public abstract Bitmap q();

    public abstract void q0(int i);

    public abstract ArrayList r(long j);

    public abstract void r0(Pair<Long, Long> pair);

    public abstract long s();

    public abstract MeicamTimeline t();

    public abstract Pair<Long, Long> u();

    public abstract NvsLiveWindow v();

    public abstract int w();

    public abstract void x(int[] iArr);

    public abstract int y();

    public final Size z() {
        ipa ipa;
        MeicamTimeline t = t();
        if (t != null) {
            Size originalSize = t.getOriginalSize();
            if (originalSize != null && originalSize.getWidth() > 0 && originalSize.getHeight() > 0) {
                return originalSize;
            }
            if (t.getVideoTrackCount() > 0) {
                spa videoTrack = t.getVideoTrack(0);
                if (videoTrack.u2() > 0 && (ipa = (ipa) videoTrack.O3(0)) != null) {
                    Size G = ipa.G();
                    t.setOriginalSize(G);
                    return G;
                }
            }
        } else {
            kg8.l("EditorEngine", 3, "[getOriginalSizeFromTimeline] failed, timeline is null", null);
        }
        return new Size(0, 0);
    }
}
