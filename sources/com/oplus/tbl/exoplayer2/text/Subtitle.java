package com.oplus.tbl.exoplayer2.text;

import java.util.List;

/* loaded from: classes11.dex */
public interface Subtitle {
    List<Cue> getCues(long j);

    long getEventTime(int i);

    int getEventTimeCount();

    int getNextEventTimeIndex(long j);
}
