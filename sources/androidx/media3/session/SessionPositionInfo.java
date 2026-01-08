package androidx.media3.session;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.media3.common.Bundleable;
import androidx.media3.common.Player;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import com.oplus.aiunit.vision.tmc;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class SessionPositionInfo implements Bundleable {
    public static final SessionPositionInfo DEFAULT;
    public static final Player.PositionInfo DEFAULT_POSITION_INFO;
    public final int bufferedPercentage;
    public final long bufferedPositionMs;
    public final long contentBufferedPositionMs;
    public final long contentDurationMs;
    public final long currentLiveOffsetMs;
    public final long durationMs;
    public final long eventTimeMs;
    public final boolean isPlayingAd;
    public final Player.PositionInfo positionInfo;
    public final long totalBufferedDurationMs;
    private static final String FIELD_POSITION_INFO = Util.intToStringMaxRadix(0);
    private static final String FIELD_IS_PLAYING_AD = Util.intToStringMaxRadix(1);
    private static final String FIELD_EVENT_TIME_MS = Util.intToStringMaxRadix(2);
    private static final String FIELD_DURATION_MS = Util.intToStringMaxRadix(3);
    private static final String FIELD_BUFFERED_POSITION_MS = Util.intToStringMaxRadix(4);
    private static final String FIELD_BUFFERED_PERCENTAGE = Util.intToStringMaxRadix(5);
    private static final String FIELD_TOTAL_BUFFERED_DURATION_MS = Util.intToStringMaxRadix(6);
    private static final String FIELD_CURRENT_LIVE_OFFSET_MS = Util.intToStringMaxRadix(7);
    private static final String FIELD_CONTENT_DURATION_MS = Util.intToStringMaxRadix(8);
    private static final String FIELD_CONTENT_BUFFERED_POSITION_MS = Util.intToStringMaxRadix(9);
    public static final Bundleable.Creator<SessionPositionInfo> CREATOR = new x9();

    static {
        Player.PositionInfo positionInfo = new Player.PositionInfo(null, 0, null, null, 0, 0, 0, -1, -1);
        DEFAULT_POSITION_INFO = positionInfo;
        DEFAULT = new SessionPositionInfo(positionInfo, false, -9223372036854775807L, -9223372036854775807L, 0, 0, 0, -9223372036854775807L, -9223372036854775807L, 0);
    }

    public SessionPositionInfo(Player.PositionInfo positionInfo, boolean z, long j, long j2, long j3, int i, long j4, long j5, long j6, long j7) {
        boolean z2;
        boolean z3 = true;
        if (positionInfo.adGroupIndex != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Assertions.checkArgument(z != z2 ? false : z3);
        this.positionInfo = positionInfo;
        this.isPlayingAd = z;
        this.eventTimeMs = j;
        this.durationMs = j2;
        this.bufferedPositionMs = j3;
        this.bufferedPercentage = i;
        this.totalBufferedDurationMs = j4;
        this.currentLiveOffsetMs = j5;
        this.contentDurationMs = j6;
        this.contentBufferedPositionMs = j7;
    }

    /* access modifiers changed from: private */
    public static SessionPositionInfo fromBundle(Bundle bundle) {
        Player.PositionInfo positionInfo;
        Bundle bundle2 = bundle.getBundle(FIELD_POSITION_INFO);
        if (bundle2 == null) {
            positionInfo = DEFAULT_POSITION_INFO;
        } else {
            positionInfo = Player.PositionInfo.CREATOR.fromBundle(bundle2);
        }
        return new SessionPositionInfo(positionInfo, bundle.getBoolean(FIELD_IS_PLAYING_AD, false), bundle.getLong(FIELD_EVENT_TIME_MS, -9223372036854775807L), bundle.getLong(FIELD_DURATION_MS, -9223372036854775807L), bundle.getLong(FIELD_BUFFERED_POSITION_MS, 0), bundle.getInt(FIELD_BUFFERED_PERCENTAGE, 0), bundle.getLong(FIELD_TOTAL_BUFFERED_DURATION_MS, 0), bundle.getLong(FIELD_CURRENT_LIVE_OFFSET_MS, -9223372036854775807L), bundle.getLong(FIELD_CONTENT_DURATION_MS, -9223372036854775807L), bundle.getLong(FIELD_CONTENT_BUFFERED_POSITION_MS, 0));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SessionPositionInfo.class != obj.getClass()) {
            return false;
        }
        SessionPositionInfo sessionPositionInfo = (SessionPositionInfo) obj;
        if (this.positionInfo.equals(sessionPositionInfo.positionInfo) && this.isPlayingAd == sessionPositionInfo.isPlayingAd && this.eventTimeMs == sessionPositionInfo.eventTimeMs && this.durationMs == sessionPositionInfo.durationMs && this.bufferedPositionMs == sessionPositionInfo.bufferedPositionMs && this.bufferedPercentage == sessionPositionInfo.bufferedPercentage && this.totalBufferedDurationMs == sessionPositionInfo.totalBufferedDurationMs && this.currentLiveOffsetMs == sessionPositionInfo.currentLiveOffsetMs && this.contentDurationMs == sessionPositionInfo.contentDurationMs && this.contentBufferedPositionMs == sessionPositionInfo.contentBufferedPositionMs) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.positionInfo, Boolean.valueOf(this.isPlayingAd));
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        return toBundle(true, true);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SessionPositionInfo {PositionInfo {mediaItemIndex=");
        sb.append(this.positionInfo.mediaItemIndex);
        sb.append(", periodIndex=");
        sb.append(this.positionInfo.periodIndex);
        sb.append(", positionMs=");
        sb.append(this.positionInfo.positionMs);
        sb.append(", contentPositionMs=");
        sb.append(this.positionInfo.contentPositionMs);
        sb.append(", adGroupIndex=");
        sb.append(this.positionInfo.adGroupIndex);
        sb.append(", adIndexInAdGroup=");
        sb.append(this.positionInfo.adIndexInAdGroup);
        sb.append("}, isPlayingAd=");
        sb.append(this.isPlayingAd);
        sb.append(", eventTimeMs=");
        sb.append(this.eventTimeMs);
        sb.append(", durationMs=");
        sb.append(this.durationMs);
        sb.append(", bufferedPositionMs=");
        sb.append(this.bufferedPositionMs);
        sb.append(", bufferedPercentage=");
        sb.append(this.bufferedPercentage);
        sb.append(", totalBufferedDurationMs=");
        sb.append(this.totalBufferedDurationMs);
        sb.append(", currentLiveOffsetMs=");
        sb.append(this.currentLiveOffsetMs);
        sb.append(", contentDurationMs=");
        sb.append(this.contentDurationMs);
        sb.append(", contentBufferedPositionMs=");
        return tmc.a(sb, this.contentBufferedPositionMs, "}");
    }

    public Bundle toBundle(boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putBundle(FIELD_POSITION_INFO, this.positionInfo.toBundle(z, z2));
        int i = 0;
        bundle.putBoolean(FIELD_IS_PLAYING_AD, z && this.isPlayingAd);
        bundle.putLong(FIELD_EVENT_TIME_MS, this.eventTimeMs);
        long j = -9223372036854775807L;
        bundle.putLong(FIELD_DURATION_MS, z ? this.durationMs : -9223372036854775807L);
        long j2 = 0;
        bundle.putLong(FIELD_BUFFERED_POSITION_MS, z ? this.bufferedPositionMs : 0);
        String str = FIELD_BUFFERED_PERCENTAGE;
        if (z) {
            i = this.bufferedPercentage;
        }
        bundle.putInt(str, i);
        bundle.putLong(FIELD_TOTAL_BUFFERED_DURATION_MS, z ? this.totalBufferedDurationMs : 0);
        bundle.putLong(FIELD_CURRENT_LIVE_OFFSET_MS, z ? this.currentLiveOffsetMs : -9223372036854775807L);
        String str2 = FIELD_CONTENT_DURATION_MS;
        if (z) {
            j = this.contentDurationMs;
        }
        bundle.putLong(str2, j);
        String str3 = FIELD_CONTENT_BUFFERED_POSITION_MS;
        if (z) {
            j2 = this.contentBufferedPositionMs;
        }
        bundle.putLong(str3, j2);
        return bundle;
    }
}
