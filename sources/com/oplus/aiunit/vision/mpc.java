package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsAudioClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: MeicamAudioClip.java */
/* loaded from: classes11.dex */
public final class mpc implements t3a, IBaseClip {

    /* renamed from: a  reason: collision with root package name */
    public transient NvsAudioClip f7272a;
    public final String b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public final double h;
    public nnn i;
    public String j;
    public int k;
    public final int l;
    public final String m;
    public final String n;
    public String o;
    public long p;
    public int q;
    public HashMap<Integer, ArrayList<Long>> r;
    public HashMap<Integer, ArrayList<Long>> s;
    public HashMap<String, Object> t;
    public boolean u;
    public ArrayList v;
    public boolean w;
    public NvsAVFileInfo x;

    public mpc() {
        this.b = "";
        this.c = -1;
        this.d = -1;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 1.0d;
        this.i = new nnn();
        this.k = 0;
        this.l = -1;
        this.m = "";
        this.n = "";
        this.q = 0;
        this.r = new HashMap<>();
        this.s = new HashMap<>();
        this.t = new HashMap<>();
        this.u = false;
        this.v = new ArrayList();
        this.w = true;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long E() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final String I0() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final int J0() {
        NvsAudioClip nvsAudioClip = this.f7272a;
        if (nvsAudioClip != null) {
            return nvsAudioClip.getIndex();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final Object N(String str) {
        return this.t.get("category_id");
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final long R0() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long S(long j, boolean z) {
        long duration = getDuration();
        this.d = j;
        NvsAudioClip nvsAudioClip = this.f7272a;
        if (nvsAudioClip != null) {
            this.d = nvsAudioClip.changeTrimOutPoint(j, z);
        } else {
            kg8.n("MeicamAudioClip", "Call changeTrimOutPoint error: mNvsAudioClip == null:trimOut " + j + ", affectSibling " + z);
        }
        g1(getDuration(), duration);
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final nnn V() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final void Y(NvsAudioClip nvsAudioClip) {
        this.f7272a = nvsAudioClip;
        k(this.u);
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final boolean Y0() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final String a0() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final void a1(float f, float f2) {
        boolean z;
        nnn nnn = new nnn(f, f2);
        this.i = nnn;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.u = z;
        NvsAudioClip nvsAudioClip = this.f7272a;
        if (nvsAudioClip == null) {
            kg8.n("MeicamAudioClip", "Call setVolumeGain error: mNvsAudioClip is null.");
        } else {
            nvsAudioClip.setVolumeGain(nnn.a(), this.i.b());
        }
    }

    public final void b1(t3a t3a) {
        if (t3a instanceof mpc) {
            this.t = (HashMap) ((mpc) t3a).t.clone();
        }
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final String c() {
        return this.n;
    }

    public final void c1(t3a t3a) {
        HashMap<Integer, ArrayList<Long>> a2 = tj4.a(((mpc) t3a).s);
        this.s = a2;
        a2.entrySet().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.ipc
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                mpc mpc = mpc.this;
                mpc.getClass();
                entry.setValue(mpc.e1((ArrayList) entry.getValue()));
            }
        });
    }

    public final void d1(t3a t3a) {
        HashMap<Integer, ArrayList<Long>> a2 = tj4.a(((mpc) t3a).r);
        this.r = a2;
        a2.entrySet().forEach(new jpc(this, 0));
    }

    @NonNull
    public final ArrayList<Long> e1(ArrayList<Long> arrayList) {
        ArrayList<Long> arrayList2 = new ArrayList<>();
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList.forEach(new kpc(this, arrayList2, 0));
        }
        return arrayList2;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final void f(long j) {
        ArrayList<Long> l0 = l0();
        if (l0 != null) {
            l0.remove(Long.valueOf(j));
        }
        ArrayList<Long> arrayList = this.r.get(Integer.valueOf(this.q));
        if (arrayList != null) {
            arrayList.remove(Long.valueOf(j));
        }
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final void f0(String str) {
        this.j = str;
    }

    public final void f1(String str, Object obj) {
        this.t.put(str, obj);
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final void g(long j) {
        ArrayList<Long> l0 = l0();
        if (l0 != null) {
            l0.add(Long.valueOf(j));
            Collections.sort(l0);
        }
        ArrayList<Long> arrayList = this.r.get(Integer.valueOf(this.q));
        if (arrayList == null) {
            this.r.put(Integer.valueOf(this.q), new ArrayList<>());
            arrayList = this.r.get(Integer.valueOf(this.q));
        }
        if (arrayList != null) {
            arrayList.add(Long.valueOf(j));
            Collections.sort(arrayList);
        }
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final long g0() {
        return this.g;
    }

    public final void g1(long j, long j2) {
        double d = (((double) j) * 1.0d) / ((double) j2);
        long duration = getDuration() / 2;
        u(Math.min(Math.round(((double) this.f) * d), duration));
        i(Math.min(Math.round(((double) this.g) * d), duration));
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long getDuration() {
        return (long) (((double) (this.d - this.c)) / this.h);
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final String getFilePath() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long getInPoint() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final int getMusicId() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long getOutPoint() {
        NvsAudioClip nvsAudioClip = this.f7272a;
        if (nvsAudioClip != null) {
            return nvsAudioClip.getOutPoint();
        }
        kg8.n("MeicamAudioClip", "getOutPoint but mNvsAudioClip is null");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final double getSpeed() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final int getTrackIndex() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final void i(long j) {
        this.g = j;
        NvsAudioClip nvsAudioClip = this.f7272a;
        if (nvsAudioClip == null) {
            kg8.n("MeicamAudioClip", "Call setFadeOutDuration error: mNvsAudioClip == null:duration " + j);
            return;
        }
        nvsAudioClip.setFadeOutDuration(j);
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final void k(boolean z) {
        this.u = z;
        this.i.c(z);
        NvsAudioClip nvsAudioClip = this.f7272a;
        if (nvsAudioClip == null) {
            kg8.n("MeicamAudioClip", "Call setMuted error: mNvsAudioClip is null.");
        } else {
            nvsAudioClip.setVolumeGain(this.i.a(), this.i.b());
        }
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final void l(int i, ArrayList<Long> arrayList) {
        this.s.put(Integer.valueOf(i), e1(arrayList));
        this.q = i;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final ArrayList<Long> l0() {
        return this.s.get(Integer.valueOf(this.q));
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final boolean m() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final String n() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final long o() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long s() {
        return this.c;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public final void setInTime(long j) {
        x(j, true);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public final void setOutTime(long j) {
        S(j, true);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public final void setTrackIndex(int i) {
        this.k = i;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final int t() {
        return this.q;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("MeicamAudioClip: @");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" {trackIndex: ");
        sb.append(this.k);
        sb.append(", clipIndex: ");
        sb.append(J0());
        sb.append(", inPoint: ");
        sb.append(this.e);
        sb.append(", outPoint:");
        sb.append(getOutPoint());
        sb.append(", trimIn: ");
        sb.append(this.c);
        sb.append(", trimOut: ");
        sb.append(this.d);
        sb.append(", duration: ");
        sb.append(getDuration());
        sb.append(", fileDuration: ");
        sb.append(y0());
        sb.append(", mediaPath: ");
        sb.append(this.b);
        sb.append(", srcFilePath");
        return vdo.a(sb, this.n, "}");
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final void u(long j) {
        this.f = j;
        NvsAudioClip nvsAudioClip = this.f7272a;
        if (nvsAudioClip == null) {
            kg8.n("MeicamAudioClip", "Call setFadeInDuration error: mNvsAudioClip == null:duration " + j);
            return;
        }
        nvsAudioClip.setFadeInDuration(j);
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final List<lq1> u0() {
        if (this.v == null) {
            this.v = new ArrayList();
        }
        return this.v;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long x(long j, boolean z) {
        long duration = getDuration();
        this.c = j;
        NvsAudioClip nvsAudioClip = this.f7272a;
        if (nvsAudioClip != null) {
            this.c = nvsAudioClip.changeTrimInPoint(j, z);
            this.e = this.f7272a.getInPoint();
        } else {
            kg8.n("MeicamAudioClip", "Call changeTrimInPoint error: mNvsAudioClip == null:trimIn " + j + ", affectSibling " + z);
        }
        g1(getDuration(), duration);
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final ArrayList<Long> y(int i) {
        return this.s.get(Integer.valueOf(i));
    }

    @Override // com.oplus.aiunit.vision.d6a
    public final long y0() {
        if (this.x == null || this.w) {
            this.w = false;
            this.x = dh6.b().e.a(this.b);
        }
        NvsAVFileInfo nvsAVFileInfo = this.x;
        if (nvsAVFileInfo != null) {
            return nvsAVFileInfo.getDuration();
        }
        kg8.o("MeicamAudioClip", "getFileDuration avFileInfo is null", null);
        return 0;
    }

    public mpc(fb1 fb1) {
        this.b = "";
        this.c = -1;
        this.d = -1;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 1.0d;
        this.i = new nnn();
        this.k = 0;
        this.l = -1;
        this.m = "";
        this.n = "";
        this.q = 0;
        this.r = new HashMap<>();
        this.s = new HashMap<>();
        this.t = new HashMap<>();
        this.u = false;
        this.v = new ArrayList();
        this.b = fb1.f4061a;
        this.w = true;
        this.m = fb1.b;
        this.l = fb1.c;
        this.c = fb1.e;
        this.d = fb1.f;
        this.n = fb1.g;
        this.e = fb1.d;
    }

    @Override // com.oplus.aiunit.vision.t3a
    public final void C() {
    }
}
