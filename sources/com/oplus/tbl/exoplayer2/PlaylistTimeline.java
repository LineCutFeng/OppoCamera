package com.oplus.tbl.exoplayer2;

import android.util.Log;
import com.oplus.tbl.exoplayer2.source.ShuffleOrder;
import com.oplus.tbl.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public final class PlaylistTimeline extends AbstractConcatenatedTimeline {
    private static final String TAG = "PlaylistTimeline";
    private final HashMap<Object, Integer> childIndexByUid = new HashMap<>();
    private final int[] firstPeriodInChildIndices;
    private final int[] firstWindowInChildIndices;
    private final int periodCount;
    private final Timeline[] timelines;
    private final Object[] uids;
    private final int windowCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistTimeline(Collection<? extends MediaSourceInfoHolder> collection, ShuffleOrder shuffleOrder) {
        super(false, shuffleOrder);
        int i = 0;
        int size = collection.size();
        this.firstPeriodInChildIndices = new int[size];
        this.firstWindowInChildIndices = new int[size];
        this.timelines = new Timeline[size];
        this.uids = new Object[size];
        int i2 = 0;
        int i3 = 0;
        for (MediaSourceInfoHolder mediaSourceInfoHolder : collection) {
            this.timelines[i3] = mediaSourceInfoHolder.getTimeline();
            this.firstWindowInChildIndices[i3] = i;
            this.firstPeriodInChildIndices[i3] = i2;
            i += this.timelines[i3].getWindowCount();
            i2 += this.timelines[i3].getPeriodCount();
            this.uids[i3] = mediaSourceInfoHolder.getUid();
            this.childIndexByUid.put(this.uids[i3], Integer.valueOf(i3));
            i3++;
        }
        this.windowCount = i;
        this.periodCount = i2;
    }

    @Override // com.oplus.tbl.exoplayer2.AbstractConcatenatedTimeline
    public int getChildIndexByChildUid(Object obj) {
        Integer num = this.childIndexByUid.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.oplus.tbl.exoplayer2.AbstractConcatenatedTimeline
    public int getChildIndexByPeriodIndex(int i) {
        return Util.binarySearchFloor(this.firstPeriodInChildIndices, i + 1, false, false);
    }

    @Override // com.oplus.tbl.exoplayer2.AbstractConcatenatedTimeline
    public int getChildIndexByWindowIndex(int i) {
        return Util.binarySearchFloor(this.firstWindowInChildIndices, i + 1, false, false);
    }

    public List<Timeline> getChildTimelines() {
        return Arrays.asList(this.timelines);
    }

    @Override // com.oplus.tbl.exoplayer2.AbstractConcatenatedTimeline
    public Object getChildUidByChildIndex(int i) {
        if (i != -1) {
            return this.uids[i];
        }
        Log.e(TAG, "uids " + Arrays.toString(this.uids));
        return this.uids[0];
    }

    @Override // com.oplus.tbl.exoplayer2.AbstractConcatenatedTimeline
    public int getFirstPeriodIndexByChildIndex(int i) {
        if (i != -1) {
            return this.firstPeriodInChildIndices[i];
        }
        Log.e(TAG, "firstPeriodInChildIndices " + Arrays.toString(this.firstPeriodInChildIndices));
        return this.firstPeriodInChildIndices[0];
    }

    @Override // com.oplus.tbl.exoplayer2.AbstractConcatenatedTimeline
    public int getFirstWindowIndexByChildIndex(int i) {
        if (i != -1) {
            return this.firstWindowInChildIndices[i];
        }
        Log.e(TAG, "firstWindowInChildIndices " + Arrays.toString(this.firstWindowInChildIndices));
        return this.firstWindowInChildIndices[0];
    }

    @Override // com.oplus.tbl.exoplayer2.Timeline
    public int getPeriodCount() {
        return this.periodCount;
    }

    @Override // com.oplus.tbl.exoplayer2.AbstractConcatenatedTimeline
    public Timeline getTimelineByChildIndex(int i) {
        if (i != -1) {
            return this.timelines[i];
        }
        Log.e(TAG, "timelines " + Arrays.toString(this.timelines));
        return this.timelines[0];
    }

    @Override // com.oplus.tbl.exoplayer2.Timeline
    public int getWindowCount() {
        return this.windowCount;
    }
}
