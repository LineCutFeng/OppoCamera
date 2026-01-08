package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline;

import com.meicam.sdk.NvsTimelineVideoFx;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class MeicamTimelineEffect extends BaseVideoFx {
    private static final float DEFAULT_STRENGTH = 0.8f;
    private static final String TAG = "MeicamTimelineEffect";
    protected transient NvsTimelineVideoFx mNvsVideoFx;

    private MeicamTimelineEffect() {
        super("", 0);
    }

    public MeicamTrackEffect copy() {
        MeicamTrackEffect meicamTrackEffect = new MeicamTrackEffect(getName(), getType());
        meicamTrackEffect.setFxId(getFxId());
        meicamTrackEffect.setStrength(getStrength());
        meicamTrackEffect.setInTime(getInTime());
        meicamTrackEffect.setOutTime(getOutTime());
        HashMap<String, String> hashMap = this.stringParams;
        if (hashMap != null) {
            meicamTrackEffect.stringParams = (HashMap) hashMap.clone();
        }
        meicamTrackEffect.setZhName(getZhName());
        meicamTrackEffect.setChName(getChName());
        meicamTrackEffect.setEnName(getEnName());
        return meicamTrackEffect;
    }

    public String getInstalledName() {
        return this.mName;
    }

    public NvsTimelineVideoFx getNvsVideoFx() {
        return this.mNvsVideoFx;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setInTime(long j) {
        NvsTimelineVideoFx nvsTimelineVideoFx = this.mNvsVideoFx;
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.changeInPoint(j);
        }
        super.setInTime(j);
    }

    public void setNvsVideoFx(NvsTimelineVideoFx nvsTimelineVideoFx) {
        this.mNvsVideoFx = nvsTimelineVideoFx;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setOutTime(long j) {
        NvsTimelineVideoFx nvsTimelineVideoFx = this.mNvsVideoFx;
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.changeOutPoint(j);
        }
        super.setOutTime(j);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx
    public void setStrength(float f) {
        NvsTimelineVideoFx nvsTimelineVideoFx = this.mNvsVideoFx;
        if (nvsTimelineVideoFx == null) {
            kg8.d(TAG, "mNvsVideoFx is null");
            return;
        }
        nvsTimelineVideoFx.setFilterIntensity(f);
        super.setStrength(f);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx
    public void setStringValue(String str, String str2) {
        NvsTimelineVideoFx nvsTimelineVideoFx = this.mNvsVideoFx;
        if (nvsTimelineVideoFx != null) {
            nvsTimelineVideoFx.setStringVal(str, str2);
        }
        HashMap<String, String> hashMap = this.stringParams;
        if (hashMap != null && hashMap.containsKey(str)) {
            this.stringParams.remove(str);
        }
        super.setStringValue(str, str2);
    }

    public MeicamTimelineEffect(String str, int i) {
        super(str, i);
        super.setStrength(0.8f);
        this.stringParams = new HashMap<>();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0043 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: Exception -> 0x0019
            java.lang.Class r3 = r5.getClass()     // Catch: Exception -> 0x0017
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0017
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect) r0     // Catch: Exception -> 0x0017
            r1 = r0
            goto L_0x0033
        L_0x0017:
            r0 = move-exception
            goto L_0x001b
        L_0x0019:
            r0 = move-exception
            r2 = r1
        L_0x001b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "clone, json = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", failed:"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MeicamTimelineEffect"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0033:
            if (r1 != 0) goto L_0x0043
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect
            java.lang.String r1 = r5.getName()
            int r5 = r5.getType()
            r0.<init>(r1, r5)
            return r0
        L_0x0043:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect");
    }
}
