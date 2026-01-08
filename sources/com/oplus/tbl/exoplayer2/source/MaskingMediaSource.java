package com.oplus.tbl.exoplayer2.source;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.oplus.tbl.exoplayer2.MediaItem;
import com.oplus.tbl.exoplayer2.Timeline;
import com.oplus.tbl.exoplayer2.source.MediaSource;
import com.oplus.tbl.exoplayer2.upstream.Allocator;
import com.oplus.tbl.exoplayer2.upstream.TransferListener;
import com.oplus.tbl.exoplayer2.util.Util;

/* loaded from: classes11.dex */
public final class MaskingMediaSource extends CompositeMediaSource<Void> {
    private boolean hasRealTimeline;
    private boolean hasStartedPreparing;
    private boolean isPrepared;
    private final MediaSource mediaSource;
    private final Timeline.Period period;
    private MaskingTimeline timeline;
    @Nullable
    private MaskingMediaPeriod unpreparedMaskingMediaPeriod;
    private final boolean useLazyPreparation;
    private final Timeline.Window window;

    /* loaded from: classes11.dex */
    public static final class MaskingTimeline extends ForwardingTimeline {
        public static final Object MASKING_EXTERNAL_PERIOD_UID = new Object();
        @Nullable
        private final Object replacedInternalPeriodUid;
        @Nullable
        private final Object replacedInternalWindowUid;

        private MaskingTimeline(Timeline timeline, @Nullable Object obj, @Nullable Object obj2) {
            super(timeline);
            this.replacedInternalWindowUid = obj;
            this.replacedInternalPeriodUid = obj2;
        }

        public static MaskingTimeline createWithPlaceholderTimeline(MediaItem mediaItem) {
            return new MaskingTimeline(new PlaceholderTimeline(mediaItem), Timeline.Window.SINGLE_WINDOW_UID, MASKING_EXTERNAL_PERIOD_UID);
        }

        public static MaskingTimeline createWithRealTimeline(Timeline timeline, @Nullable Object obj, @Nullable Object obj2) {
            return new MaskingTimeline(timeline, obj, obj2);
        }

        public MaskingTimeline cloneWithUpdatedTimeline(Timeline timeline) {
            return new MaskingTimeline(timeline, this.replacedInternalWindowUid, this.replacedInternalPeriodUid);
        }

        @Override // com.oplus.tbl.exoplayer2.source.ForwardingTimeline, com.oplus.tbl.exoplayer2.Timeline
        public int getIndexOfPeriod(Object obj) {
            Object obj2;
            Timeline timeline = this.timeline;
            if (MASKING_EXTERNAL_PERIOD_UID.equals(obj) && (obj2 = this.replacedInternalPeriodUid) != null) {
                obj = obj2;
            }
            return timeline.getIndexOfPeriod(obj);
        }

        @Override // com.oplus.tbl.exoplayer2.source.ForwardingTimeline, com.oplus.tbl.exoplayer2.Timeline
        public Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
            this.timeline.getPeriod(i, period, z);
            if (Util.areEqual(period.uid, this.replacedInternalPeriodUid) && z) {
                period.uid = MASKING_EXTERNAL_PERIOD_UID;
            }
            return period;
        }

        public Timeline getTimeline() {
            return this.timeline;
        }

        @Override // com.oplus.tbl.exoplayer2.source.ForwardingTimeline, com.oplus.tbl.exoplayer2.Timeline
        public Object getUidOfPeriod(int i) {
            Object uidOfPeriod = this.timeline.getUidOfPeriod(i);
            if (Util.areEqual(uidOfPeriod, this.replacedInternalPeriodUid)) {
                return MASKING_EXTERNAL_PERIOD_UID;
            }
            return uidOfPeriod;
        }

        @Override // com.oplus.tbl.exoplayer2.source.ForwardingTimeline, com.oplus.tbl.exoplayer2.Timeline
        public Timeline.Window getWindow(int i, Timeline.Window window, long j) {
            this.timeline.getWindow(i, window, j);
            if (Util.areEqual(window.uid, this.replacedInternalWindowUid)) {
                window.uid = Timeline.Window.SINGLE_WINDOW_UID;
            }
            return window;
        }
    }

    @VisibleForTesting
    /* loaded from: classes11.dex */
    public static final class PlaceholderTimeline extends Timeline {
        private final MediaItem mediaItem;

        public PlaceholderTimeline(MediaItem mediaItem) {
            this.mediaItem = mediaItem;
        }

        @Override // com.oplus.tbl.exoplayer2.Timeline
        public int getIndexOfPeriod(Object obj) {
            if (obj == MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID) {
                return 0;
            }
            return -1;
        }

        @Override // com.oplus.tbl.exoplayer2.Timeline
        public Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
            Integer num;
            Object obj = null;
            if (z) {
                num = 0;
            } else {
                num = null;
            }
            if (z) {
                obj = MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID;
            }
            return period.set(num, obj, 0, -9223372036854775807L, 0);
        }

        @Override // com.oplus.tbl.exoplayer2.Timeline
        public int getPeriodCount() {
            return 1;
        }

        @Override // com.oplus.tbl.exoplayer2.Timeline
        public Object getUidOfPeriod(int i) {
            return MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID;
        }

        @Override // com.oplus.tbl.exoplayer2.Timeline
        public Timeline.Window getWindow(int i, Timeline.Window window, long j) {
            window.set(Timeline.Window.SINGLE_WINDOW_UID, this.mediaItem, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0, -9223372036854775807L, 0, 0, 0);
            window.isPlaceholder = true;
            return window;
        }

        @Override // com.oplus.tbl.exoplayer2.Timeline
        public int getWindowCount() {
            return 1;
        }
    }

    public MaskingMediaSource(MediaSource mediaSource, boolean z) {
        boolean z2;
        this.mediaSource = mediaSource;
        if (!z || !mediaSource.isSingleWindow()) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.useLazyPreparation = z2;
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        Timeline initialTimeline = mediaSource.getInitialTimeline();
        if (initialTimeline != null) {
            this.timeline = MaskingTimeline.createWithRealTimeline(initialTimeline, null, null);
            this.hasRealTimeline = true;
            return;
        }
        this.timeline = MaskingTimeline.createWithPlaceholderTimeline(mediaSource.getMediaItem());
    }

    private Object getExternalPeriodUid(Object obj) {
        if (this.timeline.replacedInternalPeriodUid == null || !this.timeline.replacedInternalPeriodUid.equals(obj)) {
            return obj;
        }
        return MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID;
    }

    private Object getInternalPeriodUid(Object obj) {
        if (this.timeline.replacedInternalPeriodUid == null || !obj.equals(MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID)) {
            return obj;
        }
        return this.timeline.replacedInternalPeriodUid;
    }

    private void setPreparePositionOverrideToUnpreparedMaskingPeriod(long j) {
        MaskingMediaPeriod maskingMediaPeriod = this.unpreparedMaskingMediaPeriod;
        int indexOfPeriod = this.timeline.getIndexOfPeriod(maskingMediaPeriod.id.periodUid);
        if (indexOfPeriod != -1) {
            long j2 = this.timeline.getPeriod(indexOfPeriod, this.period).durationUs;
            if (j2 != -9223372036854775807L && j >= j2) {
                j = Math.max(0L, j2 - 1);
            }
            maskingMediaPeriod.overridePreparePositionUs(j);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.mediaSource.getMediaItem();
    }

    @Override // com.oplus.tbl.exoplayer2.source.MediaSource
    @Nullable
    @Deprecated
    public Object getTag() {
        return this.mediaSource.getTag();
    }

    public Timeline getTimeline() {
        return this.timeline;
    }

    @Override // com.oplus.tbl.exoplayer2.source.CompositeMediaSource, com.oplus.tbl.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(@Nullable TransferListener transferListener) {
        super.prepareSourceInternal(transferListener);
        if (!this.useLazyPreparation) {
            this.hasStartedPreparing = true;
            prepareChildSource(null, this.mediaSource);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.source.MediaSource
    public void releasePeriod(MediaPeriod mediaPeriod) {
        ((MaskingMediaPeriod) mediaPeriod).releasePeriod();
        if (mediaPeriod == this.unpreparedMaskingMediaPeriod) {
            this.unpreparedMaskingMediaPeriod = null;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.source.CompositeMediaSource, com.oplus.tbl.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
        this.isPrepared = false;
        this.hasStartedPreparing = false;
        super.releaseSourceInternal();
    }

    @Override // com.oplus.tbl.exoplayer2.source.MediaSource
    public MaskingMediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
        maskingMediaPeriod.setMediaSource(this.mediaSource);
        if (this.isPrepared) {
            maskingMediaPeriod.createPeriod(mediaPeriodId.copyWithPeriodUid(getInternalPeriodUid(mediaPeriodId.periodUid)));
        } else {
            this.unpreparedMaskingMediaPeriod = maskingMediaPeriod;
            if (!this.hasStartedPreparing) {
                this.hasStartedPreparing = true;
                prepareChildSource(null, this.mediaSource);
            }
        }
        return maskingMediaPeriod;
    }

    @Nullable
    public MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Void r1, MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId.copyWithPeriodUid(getExternalPeriodUid(mediaPeriodId.periodUid));
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onChildSourceInfoRefreshed(java.lang.Void r10, com.oplus.tbl.exoplayer2.source.MediaSource r11, com.oplus.tbl.exoplayer2.Timeline r12) {
        /*
            r9 = this;
            boolean r10 = r9.isPrepared
            if (r10 == 0) goto L_0x0019
            com.oplus.tbl.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = r9.timeline
            com.oplus.tbl.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = r10.cloneWithUpdatedTimeline(r12)
            r9.timeline = r10
            com.oplus.tbl.exoplayer2.source.MaskingMediaPeriod r10 = r9.unpreparedMaskingMediaPeriod
            if (r10 == 0) goto L_0x008d
            long r10 = r10.getPreparePositionOverrideUs()
            r9.setPreparePositionOverrideToUnpreparedMaskingPeriod(r10)
            goto L_0x008d
        L_0x0019:
            boolean r10 = r12.isEmpty()
            if (r10 == 0) goto L_0x0035
            boolean r10 = r9.hasRealTimeline
            if (r10 == 0) goto L_0x002a
            com.oplus.tbl.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = r9.timeline
            com.oplus.tbl.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = r10.cloneWithUpdatedTimeline(r12)
            goto L_0x0032
        L_0x002a:
            java.lang.Object r10 = com.oplus.tbl.exoplayer2.Timeline.Window.SINGLE_WINDOW_UID
            java.lang.Object r11 = com.oplus.tbl.exoplayer2.source.MaskingMediaSource.MaskingTimeline.MASKING_EXTERNAL_PERIOD_UID
            com.oplus.tbl.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = com.oplus.tbl.exoplayer2.source.MaskingMediaSource.MaskingTimeline.createWithRealTimeline(r12, r10, r11)
        L_0x0032:
            r9.timeline = r10
            goto L_0x008d
        L_0x0035:
            r10 = 0
            com.oplus.tbl.exoplayer2.Timeline$Window r11 = r9.window
            r12.getWindow(r10, r11)
            com.oplus.tbl.exoplayer2.Timeline$Window r10 = r9.window
            long r10 = r10.getDefaultPositionUs()
            com.oplus.tbl.exoplayer2.source.MaskingMediaPeriod r0 = r9.unpreparedMaskingMediaPeriod
            if (r0 == 0) goto L_0x0051
            long r0 = r0.getPreparePositionUs()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0051
            r7 = r0
            goto L_0x0052
        L_0x0051:
            r7 = r10
        L_0x0052:
            com.oplus.tbl.exoplayer2.Timeline$Window r4 = r9.window
            java.lang.Object r10 = r4.uid
            com.oplus.tbl.exoplayer2.Timeline$Period r5 = r9.period
            r6 = 0
            r3 = r12
            android.util.Pair r11 = r3.getPeriodPosition(r4, r5, r6, r7)
            java.lang.Object r0 = r11.first
            java.lang.Object r11 = r11.second
            java.lang.Long r11 = (java.lang.Long) r11
            long r1 = r11.longValue()
            boolean r11 = r9.hasRealTimeline
            if (r11 == 0) goto L_0x0073
            com.oplus.tbl.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = r9.timeline
            com.oplus.tbl.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = r10.cloneWithUpdatedTimeline(r12)
            goto L_0x0077
        L_0x0073:
            com.oplus.tbl.exoplayer2.source.MaskingMediaSource$MaskingTimeline r10 = com.oplus.tbl.exoplayer2.source.MaskingMediaSource.MaskingTimeline.createWithRealTimeline(r12, r10, r0)
        L_0x0077:
            r9.timeline = r10
            com.oplus.tbl.exoplayer2.source.MaskingMediaPeriod r10 = r9.unpreparedMaskingMediaPeriod
            if (r10 == 0) goto L_0x008d
            r9.setPreparePositionOverrideToUnpreparedMaskingPeriod(r1)
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r10 = r10.id
            java.lang.Object r11 = r10.periodUid
            java.lang.Object r11 = r9.getInternalPeriodUid(r11)
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r10 = r10.copyWithPeriodUid(r11)
            goto L_0x008e
        L_0x008d:
            r10 = 0
        L_0x008e:
            r11 = 1
            r9.hasRealTimeline = r11
            r9.isPrepared = r11
            com.oplus.tbl.exoplayer2.source.MaskingMediaSource$MaskingTimeline r11 = r9.timeline
            r9.refreshSourceInfo(r11)
            if (r10 == 0) goto L_0x00a5
            com.oplus.tbl.exoplayer2.source.MaskingMediaPeriod r9 = r9.unpreparedMaskingMediaPeriod
            java.lang.Object r9 = com.oplus.tbl.exoplayer2.util.Assertions.checkNotNull(r9)
            com.oplus.tbl.exoplayer2.source.MaskingMediaPeriod r9 = (com.oplus.tbl.exoplayer2.source.MaskingMediaPeriod) r9
            r9.createPeriod(r10)
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.source.MaskingMediaSource.onChildSourceInfoRefreshed(java.lang.Void, com.oplus.tbl.exoplayer2.source.MediaSource, com.oplus.tbl.exoplayer2.Timeline):void");
    }

    @Override // com.oplus.tbl.exoplayer2.source.CompositeMediaSource, com.oplus.tbl.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }
}
