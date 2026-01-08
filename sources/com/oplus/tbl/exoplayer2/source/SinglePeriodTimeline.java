package com.oplus.tbl.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.be8;
import com.oplus.tbl.exoplayer2.MediaItem;
import com.oplus.tbl.exoplayer2.Timeline;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Log;

/* loaded from: classes11.dex */
public final class SinglePeriodTimeline extends Timeline {
    private final long elapsedRealtimeEpochOffsetMs;
    private final boolean isDynamic;
    private final boolean isSeekable;
    @Nullable
    private final MediaItem.LiveConfiguration liveConfiguration;
    @Nullable
    private final Object manifest;
    @Nullable
    private final MediaItem mediaItem;
    private final long periodDurationUs;
    private final long presentationStartTimeMs;
    private final long windowDefaultStartPositionUs;
    private final long windowDurationUs;
    private final long windowPositionInPeriodUs;
    private final long windowStartTimeMs;
    private static final Object UID = new Object();
    private static final MediaItem MEDIA_ITEM = new MediaItem.Builder().setMediaId("SinglePeriodTimeline").setUri(Uri.EMPTY).build();

    @Deprecated
    public SinglePeriodTimeline(long j, boolean z, boolean z2, boolean z3, @Nullable Object obj, @Nullable Object obj2) {
        this(j, j, 0, 0, z, z2, z3, obj, obj2);
    }

    @Override // com.oplus.tbl.exoplayer2.Timeline
    public int getIndexOfPeriod(Object obj) {
        if (UID.equals(obj)) {
            return 0;
        }
        return -1;
    }

    @Override // com.oplus.tbl.exoplayer2.Timeline
    public Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        Object obj;
        try {
            Assertions.checkIndex(i, 0, 1);
        } catch (Exception e) {
            StringBuilder a2 = be8.a("Multi-Thread may be called in here , cause period index out of bounds index: ", i, ", ");
            a2.append(e.getMessage());
            Log.e("TBLPlayer-SinglePeriodTimeline", a2.toString());
        }
        if (z) {
            obj = UID;
        } else {
            obj = null;
        }
        return period.set(null, obj, 0, this.periodDurationUs, -this.windowPositionInPeriodUs);
    }

    @Override // com.oplus.tbl.exoplayer2.Timeline
    public int getPeriodCount() {
        return 1;
    }

    @Override // com.oplus.tbl.exoplayer2.Timeline
    public Object getUidOfPeriod(int i) {
        Assertions.checkIndex(i, 0, 1);
        return UID;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0040, code lost:
        if (r2 > r4) goto L_0x0042;
     */
    @Override // com.oplus.tbl.exoplayer2.Timeline
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.tbl.exoplayer2.Timeline.Window getWindow(int r26, com.oplus.tbl.exoplayer2.Timeline.Window r27, long r28) {
        /*
            r25 = this;
            r1 = r25
            r2 = r26
            r0 = 0
            r3 = 1
            com.oplus.tbl.exoplayer2.util.Assertions.checkIndex(r2, r0, r3)     // Catch: Exception -> 0x000a
            goto L_0x0024
        L_0x000a:
            r0 = move-exception
            r3 = r0
            java.lang.String r0 = "Multi-Thread may be called in here , cause window index out of bounds index: "
            java.lang.String r4 = ", "
            java.lang.StringBuilder r0 = com.oplus.aiunit.vision.be8.a(r0, r2, r4)
            java.lang.String r2 = r3.getMessage()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "TBLPlayer-SinglePeriodTimeline"
            com.oplus.tbl.exoplayer2.util.Log.e(r2, r0)
        L_0x0024:
            long r2 = r1.windowDefaultStartPositionUs
            boolean r15 = r1.isDynamic
            if (r15 == 0) goto L_0x0045
            r4 = 0
            int r0 = (r28 > r4 ? 1 : (r28 == r4 ? 0 : -1))
            if (r0 == 0) goto L_0x0045
            long r4 = r1.windowDurationUs
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x003c
            goto L_0x0042
        L_0x003c:
            long r2 = r2 + r28
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0045
        L_0x0042:
            r17 = r6
            goto L_0x0047
        L_0x0045:
            r17 = r2
        L_0x0047:
            java.lang.Object r5 = com.oplus.tbl.exoplayer2.Timeline.Window.SINGLE_WINDOW_UID
            com.oplus.tbl.exoplayer2.MediaItem r6 = r1.mediaItem
            java.lang.Object r7 = r1.manifest
            long r8 = r1.presentationStartTimeMs
            long r10 = r1.windowStartTimeMs
            long r12 = r1.elapsedRealtimeEpochOffsetMs
            boolean r14 = r1.isSeekable
            com.oplus.tbl.exoplayer2.MediaItem$LiveConfiguration r0 = r1.liveConfiguration
            r16 = r0
            long r2 = r1.windowDurationUs
            r19 = r2
            r21 = 0
            r22 = 0
            long r0 = r1.windowPositionInPeriodUs
            r23 = r0
            r4 = r27
            com.oplus.tbl.exoplayer2.Timeline$Window r0 = r4.set(r5, r6, r7, r8, r10, r12, r14, r15, r16, r17, r19, r21, r22, r23)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.source.SinglePeriodTimeline.getWindow(int, com.oplus.tbl.exoplayer2.Timeline$Window, long):com.oplus.tbl.exoplayer2.Timeline$Window");
    }

    @Override // com.oplus.tbl.exoplayer2.Timeline
    public int getWindowCount() {
        return 1;
    }

    public SinglePeriodTimeline(long j, boolean z, boolean z2, boolean z3, @Nullable Object obj, MediaItem mediaItem) {
        this(j, j, 0L, 0L, z, z2, z3, obj, mediaItem);
    }

    @Deprecated
    public SinglePeriodTimeline(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, @Nullable Object obj, @Nullable Object obj2) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, z3, obj, obj2);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, @Nullable Object obj, MediaItem mediaItem) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, obj, mediaItem, z3 ? mediaItem.liveConfiguration : null);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SinglePeriodTimeline(long r23, long r25, long r27, long r29, long r31, long r33, long r35, boolean r37, boolean r38, boolean r39, @androidx.annotation.Nullable java.lang.Object r40, @androidx.annotation.Nullable java.lang.Object r41) {
        /*
            r22 = this;
            com.oplus.tbl.exoplayer2.MediaItem r0 = com.oplus.tbl.exoplayer2.source.SinglePeriodTimeline.MEDIA_ITEM
            com.oplus.tbl.exoplayer2.MediaItem$Builder r1 = r0.buildUpon()
            r2 = r41
            com.oplus.tbl.exoplayer2.MediaItem$Builder r1 = r1.setTag(r2)
            com.oplus.tbl.exoplayer2.MediaItem r20 = r1.build()
            if (r39 == 0) goto L_0x0015
            com.oplus.tbl.exoplayer2.MediaItem$LiveConfiguration r0 = r0.liveConfiguration
            goto L_0x0016
        L_0x0015:
            r0 = 0
        L_0x0016:
            r21 = r0
            r2 = r22
            r3 = r23
            r5 = r25
            r7 = r27
            r9 = r29
            r11 = r31
            r13 = r33
            r15 = r35
            r17 = r37
            r18 = r38
            r19 = r40
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.source.SinglePeriodTimeline.<init>(long, long, long, long, long, long, long, boolean, boolean, boolean, java.lang.Object, java.lang.Object):void");
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, @Nullable Object obj, MediaItem mediaItem, @Nullable MediaItem.LiveConfiguration liveConfiguration) {
        this.presentationStartTimeMs = j;
        this.windowStartTimeMs = j2;
        this.elapsedRealtimeEpochOffsetMs = j3;
        this.periodDurationUs = j4;
        this.windowDurationUs = j5;
        this.windowPositionInPeriodUs = j6;
        this.windowDefaultStartPositionUs = j7;
        this.isSeekable = z;
        this.isDynamic = z2;
        this.manifest = obj;
        this.mediaItem = (MediaItem) Assertions.checkNotNull(mediaItem);
        this.liveConfiguration = liveConfiguration;
    }
}
