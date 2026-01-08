package com.oplus.tbl.exoplayer2.source.dash.manifest;

import com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex;

/* access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public final class SingleSegmentIndex implements DashSegmentIndex {
    private final RangedUri uri;

    public SingleSegmentIndex(RangedUri rangedUri) {
        this.uri = rangedUri;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public int getAvailableSegmentCount(long j, long j2) {
        return 1;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public long getFirstAvailableSegmentNum(long j, long j2) {
        return 0;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public long getFirstSegmentNum() {
        return 0;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public long getNextSegmentAvailableTimeUs(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public int getSegmentCount(long j) {
        return 1;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public long getSegmentNum(long j, long j2) {
        return 0;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public RangedUri getSegmentUrl(long j) {
        return this.uri;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public long getTimeUs(long j) {
        return 0;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public boolean isExplicit() {
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.source.dash.DashSegmentIndex
    public long getDurationUs(long j, long j2) {
        return j2;
    }
}
