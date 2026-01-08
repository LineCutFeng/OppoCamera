package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.meicam.sdk.NvsAudioClip;
import com.meicam.sdk.NvsAudioTrack;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: MeicamAudioTrack.java */
/* loaded from: classes11.dex */
public final class opc implements u3a {
    public transient NvsAudioTrack b;
    public boolean d = false;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<mpc> f8154a = new ArrayList<>();
    public final nnn c = new nnn();

    @Override // com.oplus.aiunit.vision.u3a
    public final mpc L1(fb1 fb1) {
        String str;
        boolean isEmpty = TextUtils.isEmpty(fb1.f4061a);
        long j = fb1.f;
        long j2 = fb1.e;
        if (isEmpty || j2 < 0 || j <= j2 || fb1.d < 0) {
            StringBuilder a2 = gq.a("addAudioClip exception, in:", j2, ", out:");
            a2.append(j);
            a2.append(", path:");
            a2.append(fb1.f4061a);
            a2.append(" inPoint: ");
            a2.append(fb1.d);
            kg8.o("MeicamAudioTrack", a2.toString(), null);
            return null;
        }
        mpc mpc = new mpc(fb1);
        ArrayList<mpc> arrayList = this.f8154a;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            } else if (arrayList.get(i).e >= fb1.d) {
                size = i;
                break;
            } else {
                i++;
            }
        }
        if (size < arrayList.size()) {
            arrayList.add(size, mpc);
        } else {
            arrayList.add(mpc);
        }
        NvsAudioTrack nvsAudioTrack = this.b;
        if (nvsAudioTrack != null) {
            z = true;
        }
        if (z) {
            str = "MeicamAudioTrack";
            NvsAudioClip addClip = nvsAudioTrack.addClip(fb1.f4061a, fb1.d, fb1.e, fb1.f);
            if (addClip == null) {
                arrayList.remove(mpc);
                StringBuilder sb = new StringBuilder("nvsAudioClip == null:");
                sb.append(fb1.f4061a);
                sb.append(",inPoint=");
                sb.append(fb1.d);
                ogc.b(sb, ",in=", j2, ",out=");
                sb.append(j);
                kg8.o(str, sb.toString(), null);
                return null;
            }
            mpc.Y(addClip);
        } else {
            str = "MeicamAudioTrack";
        }
        mpc.k(this.d);
        k3c.a(new StringBuilder("addAudioClip: meicamAudioClip is muted : "), mpc.u, str, null);
        return mpc;
    }

    @Override // com.oplus.aiunit.vision.poa
    public final d6a O3(int i) {
        if (i >= 0) {
            ArrayList<mpc> arrayList = this.f8154a;
            if (i < arrayList.size()) {
                return arrayList.get(i);
            }
        }
        kg8.n("MeicamAudioTrack", "get audio clip error: index is invalid!");
        return null;
    }

    @Override // com.oplus.aiunit.vision.poa
    public final boolean V3() {
        boolean z;
        NvsAudioTrack nvsAudioTrack = this.b;
        if (nvsAudioTrack != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z || nvsAudioTrack.removeAllClips()) {
            this.f8154a.clear();
            return true;
        }
        kg8.o("MeicamAudioTrack", "Call removeAllClips error: mNvsAudioTrack == null", null);
        return false;
    }

    @Override // com.oplus.aiunit.vision.poa
    public final List<d6a> e3() {
        return (List) this.f8154a.clone();
    }

    @Override // com.oplus.aiunit.vision.u3a
    public final boolean i7(long j, long j2) {
        boolean z;
        NvsAudioTrack nvsAudioTrack = this.b;
        if (nvsAudioTrack != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        boolean removeRange = nvsAudioTrack.removeRange(j, j2, true);
        if (removeRange) {
            this.f8154a.removeIf(new Predicate(j, j2) { // from class: com.oplus.aiunit.vision.npc

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f7698a;
                public final /* synthetic */ long b;

                {
                    this.f7698a = r1;
                    this.b = r3;
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    mpc mpc = (mpc) obj;
                    if (mpc.e < this.f7698a || mpc.getOutPoint() > this.b) {
                        return false;
                    }
                    return true;
                }
            });
        } else {
            StringBuilder a2 = gq.a("[removeRange] startTimelinePos=", j, " ,endTimelinePos= ");
            a2.append(j2);
            kg8.l("MeicamAudioTrack", 3, a2.toString(), null);
        }
        return removeRange;
    }

    @Override // com.oplus.aiunit.vision.poa
    public final void k(boolean z) {
        this.d = z;
        nnn nnn = this.c;
        nnn.c(z);
        NvsAudioTrack nvsAudioTrack = this.b;
        if (nvsAudioTrack == null) {
            kg8.n("MeicamAudioTrack", "Call setMuted error: mNvsAudioTrack is null.");
        } else {
            nvsAudioTrack.setVolumeGain(nnn.a(), nnn.b());
        }
    }

    @Override // com.oplus.aiunit.vision.poa
    public final boolean m() {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.u3a
    public final ArrayList n0() {
        return new ArrayList(this.f8154a);
    }

    @Override // com.oplus.aiunit.vision.poa
    public final boolean r3(int i, boolean z) {
        boolean z2;
        if (i >= 0) {
            ArrayList<mpc> arrayList = this.f8154a;
            if (i < arrayList.size()) {
                NvsAudioTrack nvsAudioTrack = this.b;
                if (nvsAudioTrack != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 || nvsAudioTrack.removeClip(i, z)) {
                    arrayList.remove(i);
                    return true;
                }
                kg8.o("MeicamAudioTrack", "Call removeClip, error:clipIndex: " + i + ", keepSpace: " + z, null);
                return false;
            }
        }
        kg8.o("MeicamAudioTrack", "removeClip error: current index is invalid!", null);
        return false;
    }

    @Override // com.oplus.aiunit.vision.u3a
    public final List<t3a> s() {
        return (List) this.f8154a.clone();
    }

    @Override // com.oplus.aiunit.vision.poa
    public final int u2() {
        return this.f8154a.size();
    }
}
