package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsAudioClip;
import com.meicam.sdk.NvsAudioTrack;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.clip.ClipType;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* compiled from: AudioTrack.kt */
/* loaded from: classes10.dex */
public final class ad1 extends clm<NvsAudioTrack, eb1> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ad1(NvsAudioTrack nvsAudioTrack, TrackType trackType) {
        super(nvsAudioTrack, trackType);
        Intrinsics.checkNotNullParameter(nvsAudioTrack, "nvsTrack");
        Intrinsics.checkNotNullParameter(trackType, "type");
    }

    public static eb1 e(ad1 ad1, ClipType clipType, String str) {
        NvsAudioClip nvsAudioClip;
        LongRange empty = LongRange.Companion.getEMPTY();
        List<C> list = ad1.c;
        int size = list.size();
        Intrinsics.checkNotNullParameter(clipType, "clipType");
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(empty, "trim");
        boolean isEmpty = empty.isEmpty();
        T t = ad1.f2887a;
        if (isEmpty) {
            nvsAudioClip = ((NvsAudioTrack) t).insertClip(str, size);
        } else {
            nvsAudioClip = ((NvsAudioTrack) t).insertClip(str, empty.getFirst(), empty.getLast(), size);
        }
        if (nvsAudioClip == null) {
            return null;
        }
        eb1 eb1 = new eb1(nvsAudioClip, clipType, str);
        list.add(size, eb1);
        return eb1;
    }
}
