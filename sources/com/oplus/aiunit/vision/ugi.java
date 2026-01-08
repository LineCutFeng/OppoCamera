package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.aiunit.vision.r0m;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.PhotoAutoRect;
import com.videoeditor.requestconverter.data.Constant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecognizeFaceTaskManager.java */
/* loaded from: classes11.dex */
public final class ugi {
    public static ugi f;
    public volatile boolean b;
    public final Object e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final LinkedBlockingQueue<c> f10798a = new LinkedBlockingQueue<>();
    public final HashMap<String, lg1> c = new HashMap<>();
    public final HashMap<String, Boolean> d = new HashMap<>();

    /* compiled from: RecognizeFaceTaskManager.java */
    /* loaded from: classes11.dex */
    public class a implements r0m.b<List<brc>> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<brc> a(r0m.c cVar) {
            while (ugi.this.f10798a.size() > 0) {
                try {
                    c take = ugi.this.f10798a.take();
                    if (take != null && !ugi.this.b(take.f, take.g)) {
                        ipa ipa = take.f;
                        synchronized (ugi.this.e) {
                            ugi.this.d.put(ipa.getFilePath(), Boolean.TRUE);
                            PhotoAutoRect z0 = ipa.z0();
                            lg1 a2 = take.a();
                            if (!(a2 == null || z0 == null)) {
                                ugi.this.c.put(ipa.getFilePath(), a2);
                                take.c.e(a2, take.g);
                                ipa.w0(z0.e.a(), z0.f.a());
                            }
                        }
                    }
                } catch (InterruptedException e) {
                    kg8.l("RecognizeFaceTaskManager", 3, "start, fail:" + e.getMessage(), null);
                }
            }
            return null;
        }
    }

    /* compiled from: RecognizeFaceTaskManager.java */
    /* loaded from: classes11.dex */
    public class b implements vd8<List<brc>> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.vd8
        public final void c(qd8<List<brc>> qd8) {
            ugi.this.b = false;
        }
    }

    /* compiled from: RecognizeFaceTaskManager.java */
    /* loaded from: classes11.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f10801a = new ArrayList();
        public final float b;
        public final PhotoAutoRect c;
        public final float d;
        public final float e;
        public final ipa f;
        public final boolean g;

        public c(ipa ipa, boolean z) {
            this.f = ipa;
            PhotoAutoRect z0 = ipa.z0();
            this.c = z0;
            this.b = z0.f15601a;
            this.d = (float) ipa.getWidth();
            this.e = (float) ipa.getHeight();
            this.g = z;
        }

        public final lg1 a() {
            ArrayList arrayList = this.f10801a;
            lg1 lg1 = null;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                float f = 0.0f;
                while (it.hasNext()) {
                    Rect rect = (Rect) it.next();
                    int i = rect.right;
                    int i2 = rect.left;
                    int i3 = rect.bottom;
                    int i4 = rect.top;
                    float f2 = (float) ((i3 - i4) * (i - i2));
                    if (f2 > f) {
                        lg1 = new lg1((float) i2, (float) i4, (float) i, (float) i3, this.d, this.e, this.b);
                        f = f2;
                    }
                }
            }
            return lg1;
        }
    }

    public static synchronized ugi c() {
        ugi ugi;
        synchronized (ugi.class) {
            if (f == null) {
                f = new ugi();
            }
            ugi = f;
        }
        return ugi;
    }

    public final synchronized void a(ipa ipa) {
        if (ipa != null) {
            boolean z = true;
            if (ipa.a() == 1 && ipa.z0() != null && ipa.T()) {
                if (ipa.getDuration() > Constant.MIN_CLIP_DURATION) {
                    z = false;
                }
                if (!b(ipa, z)) {
                    try {
                        this.f10798a.put(new c(ipa, z));
                    } catch (InterruptedException e) {
                        kg8.l("RecognizeFaceTaskManager", 3, "addTask, fail:" + e.getMessage(), null);
                    }
                    if (!this.b) {
                        d();
                    }
                    return;
                }
                return;
            }
        }
        kg8.A("RecognizeFaceTaskManager", "videoClip  is  null or not allow auto setRoI");
    }

    public final boolean b(ipa ipa, boolean z) {
        synchronized (this.e) {
            if (this.d.get(ipa.getFilePath()) == null) {
                return false;
            }
            Boolean bool = this.d.get(ipa.getFilePath());
            if (bool == null || !bool.booleanValue()) {
                return true;
            }
            synchronized (this.e) {
                if (this.c.get(ipa.getFilePath()) == null) {
                    return false;
                }
                PhotoAutoRect z0 = ipa.z0();
                z0.e(this.c.get(ipa.getFilePath()), z);
                ipa.w0(z0.e.a(), z0.f.a());
                return true;
            }
        }
    }

    public final void d() {
        this.b = true;
        if (h51.b == null) {
            synchronized (h51.class) {
                if (h51.b == null) {
                    h51.b = new h51(new e6e());
                }
            }
        }
        h51.b.f4919a.getClass();
        r0m a2 = r0m.a();
        Intrinsics.checkNotNullExpressionValue(a2, "getInstance(...)");
        a2.b(null, new a(), new b());
    }
}
