package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track;

import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsTrackVideoFx;

/* loaded from: classes11.dex */
public class MeicamTrackEffect extends BaseVideoTrackEffect {
    public static final String JSON_TYPE_NAME = "video_track_effect";
    private static final String TAG = "MeicamTrackEffect";
    @SerializedName("class_type")
    protected String mClassType = JSON_TYPE_NAME;
    protected transient NvsTrackVideoFx mNvsVideoFx;

    public MeicamTrackEffect(String str, int i) {
        super(str, i);
    }

    public NvsTrackVideoFx getNvsVideoFx() {
        return this.mNvsVideoFx;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setInTime(long j) {
        NvsTrackVideoFx nvsTrackVideoFx = this.mNvsVideoFx;
        if (nvsTrackVideoFx != null) {
            nvsTrackVideoFx.changeInPoint(j);
        }
        super.setInTime(j);
    }

    public void setNvsVideoFx(NvsTrackVideoFx nvsTrackVideoFx) {
        this.mNvsVideoFx = nvsTrackVideoFx;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setOutTime(long j) {
        NvsTrackVideoFx nvsTrackVideoFx = this.mNvsVideoFx;
        if (nvsTrackVideoFx != null) {
            nvsTrackVideoFx.changeOutPoint(j);
        }
        super.setOutTime(j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0043 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: Exception -> 0x0019
            java.lang.Class r3 = r5.getClass()     // Catch: Exception -> 0x0017
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0017
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect) r0     // Catch: Exception -> 0x0017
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
            java.lang.String r3 = "MeicamTrackEffect"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0033:
            if (r1 != 0) goto L_0x0043
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect
            java.lang.String r1 = r5.getName()
            int r5 = r5.getType()
            r0.<init>(r1, r5)
            return r0
        L_0x0043:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect");
    }
}
