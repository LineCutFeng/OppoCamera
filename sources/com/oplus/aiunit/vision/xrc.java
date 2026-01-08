package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Size;
import com.meicam.sdk.NvsPanAndScan;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoTrack;
import com.oplus.aiunit.vision.y3l;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.params.SpeederMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.BaseTransition;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MeicamVideoTrack.java */
/* loaded from: classes11.dex */
public final class xrc implements spa {

    /* renamed from: a  reason: collision with root package name */
    public transient NvsVideoTrack f12238a;
    public boolean e;
    public float f;
    public final boolean g = true;
    public boolean h = false;
    public final ArrayList<brc> b = new ArrayList<>();
    public final HashMap<Integer, MeicamVideoTransition> c = new HashMap<>();
    public final nnn d = new nnn();

    public static y3l b(String str, NvsVideoClip nvsVideoClip) {
        if (TextUtils.isEmpty(nvsVideoClip.getClipVariableSpeedCurvesString())) {
            return y3l.a.a(nvsVideoClip.getSpeed(), nvsVideoClip.isKeepAudioPitch());
        }
        String clipVariableSpeedCurvesString = nvsVideoClip.getClipVariableSpeedCurvesString();
        boolean isKeepAudioPitch = nvsVideoClip.isKeepAudioPitch();
        Intrinsics.checkNotNullParameter(clipVariableSpeedCurvesString, "speedCurveRawData");
        Intrinsics.checkNotNullParameter(str, "speedCurveTemplateDesc");
        return new y3l(1.0d, clipVariableSpeedCurvesString, str, isKeepAudioPitch, SpeederMode.SPEEDER_CURVE);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable, com.oplus.aiunit.vision.brc] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0103  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.spa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.brc G0(int r19, java.lang.String r20, java.lang.String r21, int r22, boolean r23, long r24, int r26, int r27, java.lang.String r28) {
        /*
        // Method dump skipped, instructions count: 356
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xrc.G0(int, java.lang.String, java.lang.String, int, boolean, long, int, int, java.lang.String):com.oplus.aiunit.vision.brc");
    }

    @Override // com.oplus.aiunit.vision.spa
    public final void I6(int i, BaseTransition baseTransition) {
        HashMap<Integer, MeicamVideoTransition> hashMap = this.c;
        if (baseTransition == null) {
            hashMap.remove(Integer.valueOf(i));
            if (d()) {
                this.f12238a.setPackagedTransition(i, null);
            }
        } else if (!(baseTransition instanceof MeicamVideoTransition)) {
            kg8.n("MeicamVideoTrack", "addTransition not instance of MeicamVideoTransition : " + baseTransition);
        } else {
            MeicamVideoTransition meicamVideoTransition = (MeicamVideoTransition) baseTransition;
            hashMap.put(Integer.valueOf(i), meicamVideoTransition);
            if (d()) {
                int type = meicamVideoTransition.getType();
                if (type == 0) {
                    this.f12238a.setPackagedTransition(i, meicamVideoTransition.getName());
                } else if (type == 1) {
                    this.f12238a.setBuiltinTransition(i, meicamVideoTransition.getName());
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.spa
    public final boolean M3(int i, int i2) {
        if (i >= 0) {
            ArrayList<brc> arrayList = this.b;
            if (i < arrayList.size() && i2 >= 0 && i2 < arrayList.size()) {
                arrayList.add(i2, arrayList.remove(i));
                return true;
            }
        }
        kg8.n("MeicamVideoTrack", "index is invalid");
        return false;
    }

    @Override // com.oplus.aiunit.vision.poa
    public final d6a O3(int i) {
        ArrayList<brc> arrayList = this.b;
        if (i >= 0 && i < arrayList.size()) {
            return arrayList.get(i);
        }
        StringBuilder a2 = be8.a("get video clip error: index is invalid!  clipIndex: ", i, "  mVideoClipList.size: ");
        a2.append(arrayList.size());
        kg8.o("MeicamVideoTrack", a2.toString(), null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.spa
    public final int Q() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList<brc> arrayList = this.b;
            if (i >= arrayList.size()) {
                return i2;
            }
            arrayList.get(i).getClass();
            i2++;
            i++;
        }
    }

    @Override // com.oplus.aiunit.vision.poa
    public final boolean U0(int i, long j, boolean z) {
        MeicamVideoTransition meicamVideoTransition;
        if (i >= 0) {
            ArrayList<brc> arrayList = this.b;
            if (i < arrayList.size()) {
                brc brc = arrayList.get(i);
                if (brc == null) {
                    kg8.o("MeicamVideoTrack", "splitClip error: current clip is null!", null);
                    return false;
                }
                NvsStreamingContext nvsStreamingContext = dh6.b().f3268a;
                if (nvsStreamingContext != null) {
                    kg8.b("MeicamVideoTrack", 3, "[splitClip] stop engine: interrupt stop.");
                    nvsStreamingContext.stop(4);
                }
                if (!this.f12238a.splitClip(i, j)) {
                    kg8.o("MeicamVideoTrack", "splitClip failed!", null);
                    return false;
                }
                NvsVideoClip clipByIndex = this.f12238a.getClipByIndex(i);
                if (clipByIndex == null) {
                    kg8.o("MeicamVideoTrack", "splitClip error: nvsclip is null!", null);
                    return false;
                }
                brc.x1(b(brc.F().c, clipByIndex), false);
                int i2 = i + 1;
                NvsVideoClip clipByIndex2 = this.f12238a.getClipByIndex(i2);
                if (clipByIndex2 == null) {
                    kg8.o("MeicamVideoTrack", "splitClip error: new nvsclip is null!", null);
                    return false;
                }
                HashMap<Integer, MeicamVideoTransition> hashMap = this.c;
                if (hashMap.containsKey(Integer.valueOf(i))) {
                    meicamVideoTransition = hashMap.get(Integer.valueOf(i));
                    hashMap.remove(Integer.valueOf(i));
                } else {
                    meicamVideoTransition = null;
                }
                brc.S(clipByIndex.getTrimOut(), true);
                brc.K0(clipByIndex);
                a(i, 1);
                if (meicamVideoTransition != null) {
                    hashMap.put(Integer.valueOf(i2), meicamVideoTransition);
                }
                NvsPanAndScan panAndScan = clipByIndex.getPanAndScan();
                nnn nnn = brc.n;
                clipByIndex2.setExtraVideoRotation(brc.h);
                if (panAndScan != null) {
                    kg8.e("MeicamVideoTrack", "splitClip,setPanAndScan", null);
                    clipByIndex2.setPanAndScan(panAndScan.pan, panAndScan.scan);
                }
                if (nnn != null) {
                    clipByIndex2.setVolumeGain(nnn.a(), nnn.b());
                }
                brc brc2 = (brc) brc.clone();
                brc2.k(brc.C);
                kg8.e("MeicamVideoTrack", "splitClip: newClip is muted : " + brc2.C, null);
                brc2.d0(brc.getBackground());
                brc2.x(clipByIndex2.getTrimIn(), true);
                brc2.S(clipByIndex2.getTrimOut(), true);
                brc2.K0(clipByIndex2);
                if (brc.g == 1) {
                    brc.b1(brc.d, this.f, brc.getDuration(), z);
                    if (brc2.j - brc.j <= 0) {
                        brc2.b1(null, this.f, 0, z);
                    } else {
                        brc2.b1(null, this.f, brc2.getDuration(), z);
                    }
                }
                List<BaseVideoClipEffect> U0 = brc2.U0();
                for (BaseVideoClipEffect baseVideoClipEffect : U0) {
                    brc2.Q(baseVideoClipEffect);
                }
                for (BaseVideoClipEffect baseVideoClipEffect2 : U0) {
                    brc2.d1(baseVideoClipEffect2);
                }
                List<BaseVideoClipEffect> x0 = brc2.x0();
                for (BaseVideoClipEffect baseVideoClipEffect3 : x0) {
                    brc2.p1(baseVideoClipEffect3);
                }
                for (BaseVideoClipEffect baseVideoClipEffect4 : x0) {
                    brc2.T0(baseVideoClipEffect4);
                }
                arrayList.add(i2, brc2);
                brc2.x1(b(brc.F().c, clipByIndex2), false);
                return true;
            }
        }
        kg8.o("MeicamVideoTrack", "splitClip error: current index is invalid!", null);
        return false;
    }

    @Override // com.oplus.aiunit.vision.poa
    public final boolean V3() {
        this.b.clear();
        this.c.clear();
        this.e = false;
        if (d()) {
            return this.f12238a.removeAllClips();
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.spa
    public final void X(ITimeline iTimeline) {
        if (this.f12238a == null) {
            kg8.l("MeicamVideoTrack", 3, "removeCoverClip: mNvsVideoTrack or mNvsTimeline is null ", null);
            return;
        }
        NvsStreamingContext nvsStreamingContext = dh6.b().f3268a;
        if (nvsStreamingContext != null) {
            nvsStreamingContext.stop(4);
        }
        if (!iTimeline.getCaptionList().isEmpty()) {
            iTimeline.getCaptionList().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.vrc

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f11383a = 50;

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    BaseCaption baseCaption = (BaseCaption) obj;
                    baseCaption.setInTime(baseCaption.getInPoint() - this.f11383a);
                }
            });
        }
        if (!iTimeline.getVideoTrackList().isEmpty()) {
            iTimeline.getVideoTrack(0).r3(0, false);
        }
    }

    public final void a(int i, int i2) {
        HashMap hashMap = new HashMap();
        HashMap<Integer, MeicamVideoTransition> hashMap2 = this.c;
        Iterator<Map.Entry<Integer, MeicamVideoTransition>> it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, MeicamVideoTransition> next = it.next();
            Integer key = next.getKey();
            MeicamVideoTransition value = next.getValue();
            if (key.intValue() >= i && key.intValue() < Integer.MAX_VALUE) {
                hashMap.put(Integer.valueOf(key.intValue() + i2), value);
                it.remove();
            }
        }
        hashMap2.putAll(hashMap);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Object
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object clone() {
        /*
            r4 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r4 = r0.toJson(r4)     // Catch: Exception -> 0x0017
            java.lang.Class<com.oplus.aiunit.vision.xrc> r2 = com.oplus.aiunit.vision.xrc.class
            java.lang.Object r0 = r0.fromJson(r4, r2)     // Catch: Exception -> 0x0015
            com.oplus.aiunit.vision.xrc r0 = (com.oplus.aiunit.vision.xrc) r0     // Catch: Exception -> 0x0015
            r1 = r0
            goto L_0x0031
        L_0x0015:
            r0 = move-exception
            goto L_0x0019
        L_0x0017:
            r0 = move-exception
            r4 = r1
        L_0x0019:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "clone, json = "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = ", failed:"
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            java.lang.String r2 = "MeicamVideoTrack"
            com.oplus.aiunit.vision.kg8.o(r2, r4, r0)
        L_0x0031:
            if (r1 != 0) goto L_0x0038
            com.oplus.aiunit.vision.xrc r1 = new com.oplus.aiunit.vision.xrc
            r1.<init>()
        L_0x0038:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xrc.clone():java.lang.Object");
    }

    public final boolean d() {
        if (this.f12238a != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.poa
    public final List<d6a> e3() {
        return (List) this.b.clone();
    }

    @Override // com.oplus.aiunit.vision.poa
    public final long getDuration() {
        Iterator<brc> it = this.b.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().getDuration();
        }
        return j;
    }

    @Override // com.oplus.aiunit.vision.spa
    public final int getTransitionCount() {
        return Math.max(0, u2() - 1);
    }

    @Override // com.oplus.aiunit.vision.spa
    public final int i6(ipa ipa) {
        return this.b.indexOf(ipa);
    }

    @Override // com.oplus.aiunit.vision.spa
    public final void j8(ITimeline iTimeline, String str, Size size) {
        if (this.f12238a == null) {
            kg8.l("MeicamVideoTrack", 3, "insertCoverClip: mNvsVideoTrack or mNvsTimeline is null ", null);
            return;
        }
        NvsStreamingContext nvsStreamingContext = dh6.b().f3268a;
        if (nvsStreamingContext != null) {
            nvsStreamingContext.stop(4);
        }
        if (!iTimeline.getCaptionList().isEmpty()) {
            iTimeline.getCaptionList().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.wrc

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f11824a = 50;

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    BaseCaption baseCaption = (BaseCaption) obj;
                    baseCaption.setInTime(baseCaption.getInPoint() + this.f11824a);
                }
            });
        }
        G0(0, str, str, 1, false, 50, size.getWidth(), size.getHeight(), null);
    }

    @Override // com.oplus.aiunit.vision.poa
    public final void k(boolean z) {
        this.h = z;
        nnn nnn = this.d;
        nnn.c(z);
        NvsVideoTrack nvsVideoTrack = this.f12238a;
        if (nvsVideoTrack == null) {
            kg8.n("MeicamVideoTrack", "Call setMuted error: mNvsVideoTrack is null.");
        } else {
            nvsVideoTrack.setVolumeGain(nnn.a(), nnn.b());
        }
    }

    @Override // com.oplus.aiunit.vision.poa
    public final boolean m() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.spa
    public final brc m2(String str, String str2, int i, boolean z, long j, int i2, int i3, String str3) {
        if (!TextUtils.isEmpty(str) && j > 0) {
            return G0(this.b.size(), str, str2, i, z, j, i2, i3, str3);
        }
        kg8.o("MeicamVideoTrack", "appendVideoClip exception, in:0, out:" + j + ", path:" + str, null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.spa
    public final boolean q1() {
        boolean z;
        ipa next;
        boolean z2;
        boolean z3;
        List<ipa> s = s();
        if (s == null || s.isEmpty()) {
            kg8.j(3, "MeicamVideoTrack", "resetMuted, clipList is empty.");
            return this.h;
        }
        Iterator<ipa> it = s.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            if (next != null) {
                if ((next.a() == 0 || next.r0()) && !next.m()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nnn V = next.V();
                if (V == null || V.a() <= 0.0f) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (next.a() != 1 || next.r0() || next.m()) {
                    z = false;
                }
                if ((!z2 || !z3) && !z) {
                }
            }
        }
        kg8.b("MeicamVideoTrack", 3, "resetMuted, videoClip is not Muted , index = " + next.J0());
        z = false;
        kg8.b("MeicamVideoTrack", 3, "resetMuted, videoTrack setMuted : " + z);
        k(z);
        return z;
    }

    @Override // com.oplus.aiunit.vision.spa
    public final brc q3(long j) {
        if (!d()) {
            return null;
        }
        ArrayList<brc> arrayList = this.b;
        if (!arrayList.isEmpty()) {
            long j2 = 0;
            if (j >= 0) {
                Iterator<brc> it = arrayList.iterator();
                while (it.hasNext()) {
                    brc next = it.next();
                    if (next != null) {
                        j2 += next.getDuration();
                        if (j2 > j) {
                            return next;
                        }
                    }
                }
                return arrayList.get(arrayList.size() - 1);
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.poa
    public final boolean r3(int i, boolean z) {
        ArrayList<brc> arrayList = this.b;
        boolean z2 = false;
        if (i < 0 || i >= arrayList.size()) {
            StringBuilder a2 = be8.a("removeClip error: current index is invalid!", i, "  ");
            a2.append(arrayList.size());
            kg8.o("MeicamVideoTrack", a2.toString(), null);
            return false;
        }
        long duration = arrayList.get(i).getDuration();
        for (int i2 = i + 1; i2 < arrayList.size(); i2++) {
            brc brc = arrayList.get(i2);
            if (brc != null) {
                brc.s = brc.getInPoint() - duration;
            }
        }
        arrayList.remove(i);
        HashMap<Integer, MeicamVideoTransition> hashMap = this.c;
        int i3 = i - 1;
        hashMap.remove(Integer.valueOf(i3));
        hashMap.remove(Integer.valueOf(i));
        a(i + 1, -1);
        if (d()) {
            NvsStreamingContext nvsStreamingContext = dh6.b().f3268a;
            if (nvsStreamingContext != null) {
                nvsStreamingContext.stop(4);
            }
            if (!this.f12238a.removeClip(i, false)) {
                bm9.a("removeClip error: clipIndex is ", i, "MeicamVideoTrack", null);
                return false;
            } else if (i > 0) {
                this.f12238a.setBuiltinTransition(i3, "");
            }
        }
        Iterator<brc> it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().g == 1) {
                    z2 = true;
                    break;
                }
            } else {
                break;
            }
        }
        this.e = z2;
        return true;
    }

    @Override // com.oplus.aiunit.vision.spa
    public final List<ipa> s() {
        return (List) this.b.clone();
    }

    @Override // com.oplus.aiunit.vision.spa
    public final BaseTransition t0(int i) {
        return this.c.get(Integer.valueOf(i));
    }

    @Override // com.oplus.aiunit.vision.poa
    public final int u2() {
        return this.b.size();
    }
}
