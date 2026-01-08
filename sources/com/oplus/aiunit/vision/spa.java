package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.BaseTransition;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import java.util.List;

/* compiled from: IVideoTrack.java */
/* loaded from: classes11.dex */
public interface spa extends poa {
    brc G0(int i, String str, String str2, int i2, boolean z, long j, int i3, int i4, String str3);

    void I6(int i, BaseTransition baseTransition);

    boolean M3(int i, int i2);

    int Q();

    void X(ITimeline iTimeline);

    int getTransitionCount();

    int i6(ipa ipa);

    void j8(ITimeline iTimeline, String str, Size size);

    brc m2(String str, String str2, int i, boolean z, long j, int i2, int i3, String str3);

    boolean q1();

    brc q3(long j);

    List<ipa> s();

    BaseTransition t0(int i);
}
