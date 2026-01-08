package com.oplus.aiunit.vision;

import android.util.Size;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoTrack;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.clip.ClipType;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* compiled from: VideoTrack.kt */
/* loaded from: classes10.dex */
public final class win extends clm<NvsVideoTrack, dcn> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public win(NvsVideoTrack nvsVideoTrack, TrackType trackType) {
        super(nvsVideoTrack, trackType);
        Intrinsics.checkNotNullParameter(nvsVideoTrack, "nvsTrack");
        Intrinsics.checkNotNullParameter(trackType, "type");
    }

    public static dcn f(win win, ClipType clipType, String str, Size size, LongRange longRange, float f, int i) {
        int i2;
        if ((i & 8) != 0) {
            longRange = LongRange.Companion.getEMPTY();
        }
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        if ((i & 32) != 0) {
            i2 = win.c.size();
        } else {
            i2 = 0;
        }
        return win.e(clipType, str, size, longRange, f, i2);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.kc3] */
    @Override // com.oplus.aiunit.vision.clm
    public final boolean c(dcn dcn) {
        dcn dcn2 = dcn;
        Intrinsics.checkNotNullParameter(dcn2, "clip");
        ((NvsVideoClip) dcn2.f6256a).removeAllFx();
        return super.c(dcn2);
    }

    public final dcn e(ClipType clipType, String str, Size size, LongRange longRange, float f, int i) {
        NvsVideoClip nvsVideoClip;
        Intrinsics.checkNotNullParameter(clipType, "clipType");
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(longRange, "trim");
        boolean isEmpty = longRange.isEmpty();
        T t = this.f2887a;
        if (isEmpty) {
            nvsVideoClip = ((NvsVideoTrack) t).insertClip(str, i);
        } else {
            nvsVideoClip = ((NvsVideoTrack) t).insertClip(str, longRange.getFirst(), longRange.getLast(), i);
        }
        if (nvsVideoClip == null) {
            return null;
        }
        nvsVideoClip.setVolumeGain(0.0f, 0.0f);
        dcn dcn = new dcn(nvsVideoClip, clipType, str, size, f);
        this.c.add(i, dcn);
        return dcn;
    }

    @Override // com.oplus.aiunit.vision.clm, java.util.List
    public final Object remove(int i) {
        this.f2887a.removeClip(i, false);
        return (dcn) ((kc3) this.c.remove(i));
    }
}
