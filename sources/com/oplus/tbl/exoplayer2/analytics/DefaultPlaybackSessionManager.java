package com.oplus.tbl.exoplayer2.analytics;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.common.base.Supplier;
import com.oplus.aiunit.vision.rb5;
import com.oplus.tbl.exoplayer2.Timeline;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager;
import com.oplus.tbl.exoplayer2.source.MediaSource;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Util;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* loaded from: classes11.dex */
public final class DefaultPlaybackSessionManager implements PlaybackSessionManager {
    public static final Supplier<String> DEFAULT_SESSION_ID_GENERATOR = new rb5();
    private static final Random RANDOM = new Random();
    private static final int SESSION_ID_LENGTH = 12;
    @Nullable
    private String currentSessionId;
    private Timeline currentTimeline;
    private PlaybackSessionManager.Listener listener;
    private final Timeline.Period period;
    private final Supplier<String> sessionIdGenerator;
    private final HashMap<String, SessionDescriptor> sessions;
    private final Timeline.Window window;

    /* loaded from: classes11.dex */
    public final class SessionDescriptor {
        private MediaSource.MediaPeriodId adMediaPeriodId;
        private boolean isActive;
        private boolean isCreated;
        private final String sessionId;
        private int windowIndex;
        private long windowSequenceNumber;

        public SessionDescriptor(String str, int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            long j;
            this.sessionId = str;
            this.windowIndex = i;
            if (mediaPeriodId == null) {
                j = -1;
            } else {
                j = mediaPeriodId.windowSequenceNumber;
            }
            this.windowSequenceNumber = j;
            if (mediaPeriodId != null && mediaPeriodId.isAd()) {
                this.adMediaPeriodId = mediaPeriodId;
            }
        }

        private int resolveWindowIndexToNewTimeline(Timeline timeline, Timeline timeline2, int i) {
            if (i < timeline.getWindowCount()) {
                timeline.getWindow(i, DefaultPlaybackSessionManager.this.window);
                for (int i2 = DefaultPlaybackSessionManager.this.window.firstPeriodIndex; i2 <= DefaultPlaybackSessionManager.this.window.lastPeriodIndex; i2++) {
                    int indexOfPeriod = timeline2.getIndexOfPeriod(timeline.getUidOfPeriod(i2));
                    if (indexOfPeriod != -1) {
                        return timeline2.getPeriod(indexOfPeriod, DefaultPlaybackSessionManager.this.period).windowIndex;
                    }
                }
                return -1;
            } else if (i < timeline2.getWindowCount()) {
                return i;
            } else {
                return -1;
            }
        }

        public boolean belongsToSession(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (mediaPeriodId != null) {
                MediaSource.MediaPeriodId mediaPeriodId2 = this.adMediaPeriodId;
                if (mediaPeriodId2 == null) {
                    if (mediaPeriodId.isAd() || mediaPeriodId.windowSequenceNumber != this.windowSequenceNumber) {
                        return false;
                    }
                    return true;
                } else if (mediaPeriodId.windowSequenceNumber == mediaPeriodId2.windowSequenceNumber && mediaPeriodId.adGroupIndex == mediaPeriodId2.adGroupIndex && mediaPeriodId.adIndexInAdGroup == mediaPeriodId2.adIndexInAdGroup) {
                    return true;
                } else {
                    return false;
                }
            } else if (i == this.windowIndex) {
                return true;
            } else {
                return false;
            }
        }

        public boolean isFinishedAtEventTime(AnalyticsListener.EventTime eventTime) {
            long j = this.windowSequenceNumber;
            if (j == -1) {
                return false;
            }
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.mediaPeriodId;
            if (mediaPeriodId == null) {
                if (this.windowIndex != eventTime.windowIndex) {
                    return true;
                }
                return false;
            } else if (mediaPeriodId.windowSequenceNumber > j) {
                return true;
            } else {
                if (this.adMediaPeriodId == null) {
                    return false;
                }
                int indexOfPeriod = eventTime.timeline.getIndexOfPeriod(mediaPeriodId.periodUid);
                int indexOfPeriod2 = eventTime.timeline.getIndexOfPeriod(this.adMediaPeriodId.periodUid);
                MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.mediaPeriodId;
                if (mediaPeriodId2.windowSequenceNumber < this.adMediaPeriodId.windowSequenceNumber || indexOfPeriod < indexOfPeriod2) {
                    return false;
                }
                if (indexOfPeriod > indexOfPeriod2) {
                    return true;
                }
                if (mediaPeriodId2.isAd()) {
                    MediaSource.MediaPeriodId mediaPeriodId3 = eventTime.mediaPeriodId;
                    int i = mediaPeriodId3.adGroupIndex;
                    int i2 = mediaPeriodId3.adIndexInAdGroup;
                    MediaSource.MediaPeriodId mediaPeriodId4 = this.adMediaPeriodId;
                    int i3 = mediaPeriodId4.adGroupIndex;
                    if (i > i3 || (i == i3 && i2 > mediaPeriodId4.adIndexInAdGroup)) {
                        return true;
                    }
                    return false;
                }
                int i4 = eventTime.mediaPeriodId.nextAdGroupIndex;
                if (i4 == -1 || i4 > this.adMediaPeriodId.adGroupIndex) {
                    return true;
                }
                return false;
            }
        }

        public void maybeSetWindowSequenceNumber(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
            if (this.windowSequenceNumber == -1 && i == this.windowIndex && mediaPeriodId != null) {
                this.windowSequenceNumber = mediaPeriodId.windowSequenceNumber;
            }
        }

        public boolean tryResolvingToNewTimeline(Timeline timeline, Timeline timeline2) {
            int resolveWindowIndexToNewTimeline = resolveWindowIndexToNewTimeline(timeline, timeline2, this.windowIndex);
            this.windowIndex = resolveWindowIndexToNewTimeline;
            if (resolveWindowIndexToNewTimeline == -1) {
                return false;
            }
            MediaSource.MediaPeriodId mediaPeriodId = this.adMediaPeriodId;
            if (mediaPeriodId != null && timeline2.getIndexOfPeriod(mediaPeriodId.periodUid) == -1) {
                return false;
            }
            return true;
        }
    }

    public DefaultPlaybackSessionManager() {
        this(DEFAULT_SESSION_ID_GENERATOR);
    }

    /* access modifiers changed from: private */
    public static String generateDefaultSessionId() {
        byte[] bArr = new byte[12];
        RANDOM.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private SessionDescriptor getOrAddSession(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        int i2;
        SessionDescriptor sessionDescriptor = null;
        long j = Long.MAX_VALUE;
        for (SessionDescriptor sessionDescriptor2 : this.sessions.values()) {
            sessionDescriptor2.maybeSetWindowSequenceNumber(i, mediaPeriodId);
            if (sessionDescriptor2.belongsToSession(i, mediaPeriodId)) {
                long j2 = sessionDescriptor2.windowSequenceNumber;
                if (j2 == -1 || j2 < j) {
                    sessionDescriptor = sessionDescriptor2;
                    j = j2;
                } else if (!(i2 != 0 || ((SessionDescriptor) Util.castNonNull(sessionDescriptor)).adMediaPeriodId == null || sessionDescriptor2.adMediaPeriodId == null)) {
                    sessionDescriptor = sessionDescriptor2;
                }
            }
        }
        if (sessionDescriptor != null) {
            return sessionDescriptor;
        }
        String str = this.sessionIdGenerator.get();
        SessionDescriptor sessionDescriptor3 = new SessionDescriptor(str, i, mediaPeriodId);
        this.sessions.put(str, sessionDescriptor3);
        return sessionDescriptor3;
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager
    public synchronized boolean belongsToSession(AnalyticsListener.EventTime eventTime, String str) {
        SessionDescriptor sessionDescriptor = this.sessions.get(str);
        if (sessionDescriptor == null) {
            return false;
        }
        sessionDescriptor.maybeSetWindowSequenceNumber(eventTime.windowIndex, eventTime.mediaPeriodId);
        return sessionDescriptor.belongsToSession(eventTime.windowIndex, eventTime.mediaPeriodId);
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager
    public void finishAllSessions(AnalyticsListener.EventTime eventTime) {
        PlaybackSessionManager.Listener listener;
        this.currentSessionId = null;
        Iterator<SessionDescriptor> it = this.sessions.values().iterator();
        while (it.hasNext()) {
            SessionDescriptor next = it.next();
            it.remove();
            if (next.isCreated && (listener = this.listener) != null) {
                listener.onSessionFinished(eventTime, next.sessionId, false);
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager
    public synchronized String getSessionForMediaPeriodId(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        return getOrAddSession(timeline.getPeriodByUid(mediaPeriodId.periodUid, this.period).windowIndex, mediaPeriodId).sessionId;
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager
    public void setListener(PlaybackSessionManager.Listener listener) {
        this.listener = listener;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d7 A[Catch: all -> 0x010e, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x001b, B:9:0x0026, B:12:0x0030, B:18:0x0041, B:20:0x004d, B:21:0x0053, B:23:0x0057, B:25:0x005d, B:27:0x0076, B:29:0x00d1, B:31:0x00d7, B:33:0x00ed, B:35:0x00f9, B:37:0x00ff), top: B:42:0x0005 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00e9  */
    @Override // com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void updateSessions(com.oplus.tbl.exoplayer2.analytics.AnalyticsListener.EventTime r25) {
        /*
        // Method dump skipped, instructions count: 273
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.updateSessions(com.oplus.tbl.exoplayer2.analytics.AnalyticsListener$EventTime):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0021 A[Catch: all -> 0x00cd, TryCatch #0 {, blocks: (B:3:0x0001, B:10:0x0011, B:11:0x001b, B:13:0x0021, B:15:0x002d, B:17:0x0036, B:20:0x0044, B:25:0x004f, B:26:0x0052, B:27:0x005c, B:29:0x007b, B:32:0x0083, B:34:0x008f, B:36:0x0095, B:38:0x00a1, B:40:0x00ad), top: B:45:0x0001 }] */
    @Override // com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void updateSessionsWithDiscontinuity(com.oplus.tbl.exoplayer2.analytics.AnalyticsListener.EventTime r7, int r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager$Listener r0 = r6.listener     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.util.Assertions.checkNotNull(r0)     // Catch: all -> 0x00cd
            r0 = 0
            r1 = 1
            if (r8 == 0) goto L_0x0010
            r2 = 3
            if (r8 != r2) goto L_0x000e
            goto L_0x0010
        L_0x000e:
            r8 = r0
            goto L_0x0011
        L_0x0010:
            r8 = r1
        L_0x0011:
            java.util.HashMap<java.lang.String, com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor> r2 = r6.sessions     // Catch: all -> 0x00cd
            java.util.Collection r2 = r2.values()     // Catch: all -> 0x00cd
            java.util.Iterator r2 = r2.iterator()     // Catch: all -> 0x00cd
        L_0x001b:
            boolean r3 = r2.hasNext()     // Catch: all -> 0x00cd
            if (r3 == 0) goto L_0x005c
            java.lang.Object r3 = r2.next()     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r3 = (com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor) r3     // Catch: all -> 0x00cd
            boolean r4 = r3.isFinishedAtEventTime(r7)     // Catch: all -> 0x00cd
            if (r4 == 0) goto L_0x001b
            r2.remove()     // Catch: all -> 0x00cd
            boolean r4 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$300(r3)     // Catch: all -> 0x00cd
            if (r4 == 0) goto L_0x001b
            java.lang.String r4 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r3)     // Catch: all -> 0x00cd
            java.lang.String r5 = r6.currentSessionId     // Catch: all -> 0x00cd
            boolean r4 = r4.equals(r5)     // Catch: all -> 0x00cd
            if (r8 == 0) goto L_0x004c
            if (r4 == 0) goto L_0x004c
            boolean r5 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$400(r3)     // Catch: all -> 0x00cd
            if (r5 == 0) goto L_0x004c
            r5 = r1
            goto L_0x004d
        L_0x004c:
            r5 = r0
        L_0x004d:
            if (r4 == 0) goto L_0x0052
            r4 = 0
            r6.currentSessionId = r4     // Catch: all -> 0x00cd
        L_0x0052:
            com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager$Listener r4 = r6.listener     // Catch: all -> 0x00cd
            java.lang.String r3 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r3)     // Catch: all -> 0x00cd
            r4.onSessionFinished(r7, r3, r5)     // Catch: all -> 0x00cd
            goto L_0x001b
        L_0x005c:
            java.util.HashMap<java.lang.String, com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor> r8 = r6.sessions     // Catch: all -> 0x00cd
            java.lang.String r0 = r6.currentSessionId     // Catch: all -> 0x00cd
            java.lang.Object r8 = r8.get(r0)     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r8 = (com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor) r8     // Catch: all -> 0x00cd
            int r0 = r7.windowIndex     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.mediaPeriodId     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r0 = r6.getOrAddSession(r0, r1)     // Catch: all -> 0x00cd
            java.lang.String r1 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r0)     // Catch: all -> 0x00cd
            r6.currentSessionId = r1     // Catch: all -> 0x00cd
            r6.updateSessions(r7)     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.mediaPeriodId     // Catch: all -> 0x00cd
            if (r1 == 0) goto L_0x00cb
            boolean r1 = r1.isAd()     // Catch: all -> 0x00cd
            if (r1 == 0) goto L_0x00cb
            if (r8 == 0) goto L_0x00ad
            long r1 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$100(r8)     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r3 = r7.mediaPeriodId     // Catch: all -> 0x00cd
            long r3 = r3.windowSequenceNumber     // Catch: all -> 0x00cd
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x00ad
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r1 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$500(r8)     // Catch: all -> 0x00cd
            if (r1 == 0) goto L_0x00ad
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r1 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$500(r8)     // Catch: all -> 0x00cd
            int r1 = r1.adGroupIndex     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r2 = r7.mediaPeriodId     // Catch: all -> 0x00cd
            int r2 = r2.adGroupIndex     // Catch: all -> 0x00cd
            if (r1 != r2) goto L_0x00ad
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r8 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$500(r8)     // Catch: all -> 0x00cd
            int r8 = r8.adIndexInAdGroup     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.mediaPeriodId     // Catch: all -> 0x00cd
            int r1 = r1.adIndexInAdGroup     // Catch: all -> 0x00cd
            if (r8 == r1) goto L_0x00cb
        L_0x00ad:
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r8 = new com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.source.MediaSource$MediaPeriodId r1 = r7.mediaPeriodId     // Catch: all -> 0x00cd
            java.lang.Object r2 = r1.periodUid     // Catch: all -> 0x00cd
            long r3 = r1.windowSequenceNumber     // Catch: all -> 0x00cd
            r8.<init>(r2, r3)     // Catch: all -> 0x00cd
            int r1 = r7.windowIndex     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager$SessionDescriptor r8 = r6.getOrAddSession(r1, r8)     // Catch: all -> 0x00cd
            com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager$Listener r1 = r6.listener     // Catch: all -> 0x00cd
            java.lang.String r8 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r8)     // Catch: all -> 0x00cd
            java.lang.String r0 = com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.SessionDescriptor.access$000(r0)     // Catch: all -> 0x00cd
            r1.onAdPlaybackStarted(r7, r8, r0)     // Catch: all -> 0x00cd
        L_0x00cb:
            monitor-exit(r6)
            return
        L_0x00cd:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.analytics.DefaultPlaybackSessionManager.updateSessionsWithDiscontinuity(com.oplus.tbl.exoplayer2.analytics.AnalyticsListener$EventTime, int):void");
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.PlaybackSessionManager
    public synchronized void updateSessionsWithTimelineChange(AnalyticsListener.EventTime eventTime) {
        Assertions.checkNotNull(this.listener);
        Timeline timeline = this.currentTimeline;
        this.currentTimeline = eventTime.timeline;
        Iterator<SessionDescriptor> it = this.sessions.values().iterator();
        while (it.hasNext()) {
            SessionDescriptor next = it.next();
            if (!next.tryResolvingToNewTimeline(timeline, this.currentTimeline)) {
                it.remove();
                if (next.isCreated) {
                    if (next.sessionId.equals(this.currentSessionId)) {
                        this.currentSessionId = null;
                    }
                    this.listener.onSessionFinished(eventTime, next.sessionId, false);
                }
            }
        }
        updateSessionsWithDiscontinuity(eventTime, 4);
    }

    public DefaultPlaybackSessionManager(Supplier<String> supplier) {
        this.sessionIdGenerator = supplier;
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        this.sessions = new HashMap<>();
        this.currentTimeline = Timeline.EMPTY;
    }
}
