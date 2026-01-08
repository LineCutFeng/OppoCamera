package androidx.media3.session;

import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class QueueTimeline extends Timeline {
    public static final QueueTimeline DEFAULT = new QueueTimeline(ImmutableList.of(), ImmutableMap.of(), null);
    private static final Object FAKE_WINDOW_UID = new Object();
    @Nullable
    private final MediaItem fakeMediaItem;
    private final ImmutableMap<MediaItem, Long> mediaItemToQueueIdMap;
    private final ImmutableList<MediaItem> mediaItems;

    public QueueTimeline(QueueTimeline queueTimeline) {
        this.mediaItems = queueTimeline.mediaItems;
        this.mediaItemToQueueIdMap = queueTimeline.mediaItemToQueueIdMap;
        this.fakeMediaItem = queueTimeline.fakeMediaItem;
    }

    public static QueueTimeline create(List<MediaSessionCompat.QueueItem> list) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
        for (int i = 0; i < list.size(); i++) {
            MediaSessionCompat.QueueItem queueItem = list.get(i);
            MediaItem convertToMediaItem = MediaUtils.convertToMediaItem(queueItem);
            builder.add((ImmutableList.Builder) convertToMediaItem);
            builder2.put(convertToMediaItem, Long.valueOf(queueItem.getQueueId()));
        }
        return new QueueTimeline(builder.build(), builder2.buildOrThrow(), null);
    }

    public QueueTimeline copyWithFakeMediaItem(@Nullable MediaItem mediaItem) {
        return new QueueTimeline(this.mediaItems, this.mediaItemToQueueIdMap, mediaItem);
    }

    public QueueTimeline copyWithMovedMediaItems(int i, int i2, int i3) {
        ArrayList arrayList = new ArrayList(this.mediaItems);
        Util.moveItems(arrayList, i, i2, i3);
        return new QueueTimeline(new ImmutableList.Builder().addAll((Iterable) arrayList).build(), this.mediaItemToQueueIdMap, this.fakeMediaItem);
    }

    public QueueTimeline copyWithNewMediaItem(int i, MediaItem mediaItem) {
        boolean z;
        if (i < this.mediaItems.size() || (i == this.mediaItems.size() && this.fakeMediaItem != null)) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        if (i == this.mediaItems.size()) {
            return new QueueTimeline(this.mediaItems, this.mediaItemToQueueIdMap, mediaItem);
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.addAll((Iterable) this.mediaItems.subList(0, i));
        builder.add((ImmutableList.Builder) mediaItem);
        ImmutableList<MediaItem> immutableList = this.mediaItems;
        builder.addAll((Iterable) immutableList.subList(i + 1, immutableList.size()));
        HashMap hashMap = new HashMap(this.mediaItemToQueueIdMap);
        hashMap.put(mediaItem, (Long) Assertions.checkNotNull((Long) hashMap.remove(this.mediaItems.get(i))));
        return new QueueTimeline(builder.build(), ImmutableMap.copyOf(hashMap), this.fakeMediaItem);
    }

    public QueueTimeline copyWithNewMediaItems(int i, List<MediaItem> list) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.addAll((Iterable) this.mediaItems.subList(0, i));
        builder.addAll((Iterable) list);
        ImmutableList<MediaItem> immutableList = this.mediaItems;
        builder.addAll((Iterable) immutableList.subList(i, immutableList.size()));
        return new QueueTimeline(builder.build(), this.mediaItemToQueueIdMap, this.fakeMediaItem);
    }

    public QueueTimeline copyWithRemovedMediaItems(int i, int i2) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.addAll((Iterable) this.mediaItems.subList(0, i));
        ImmutableList<MediaItem> immutableList = this.mediaItems;
        builder.addAll((Iterable) immutableList.subList(i2, immutableList.size()));
        return new QueueTimeline(builder.build(), this.mediaItemToQueueIdMap, this.fakeMediaItem);
    }

    @Override // androidx.media3.common.Timeline
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueueTimeline)) {
            return false;
        }
        QueueTimeline queueTimeline = (QueueTimeline) obj;
        if (!Objects.equal(this.mediaItems, queueTimeline.mediaItems) || !Objects.equal(this.mediaItemToQueueIdMap, queueTimeline.mediaItemToQueueIdMap) || !Objects.equal(this.fakeMediaItem, queueTimeline.fakeMediaItem)) {
            return false;
        }
        return true;
    }

    @Override // androidx.media3.common.Timeline
    public int getIndexOfPeriod(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Nullable
    public MediaItem getMediaItemAt(int i) {
        if (i >= 0 && i < this.mediaItems.size()) {
            return this.mediaItems.get(i);
        }
        if (i == this.mediaItems.size()) {
            return this.fakeMediaItem;
        }
        return null;
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        period.set(null, null, i, -9223372036854775807L, 0);
        return period;
    }

    @Override // androidx.media3.common.Timeline
    public int getPeriodCount() {
        return getWindowCount();
    }

    public long getQueueId(int i) {
        Long l = this.mediaItemToQueueIdMap.get(getMediaItemAt(i));
        if (l == null) {
            return -1;
        }
        return l.longValue();
    }

    @Override // androidx.media3.common.Timeline
    public Object getUidOfPeriod(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Window getWindow(int i, Timeline.Window window, long j) {
        MediaItem mediaItem;
        if (i != this.mediaItems.size() || (mediaItem = this.fakeMediaItem) == null) {
            mediaItem = this.mediaItems.get(i);
        }
        return getWindow(window, mediaItem, i);
    }

    @Override // androidx.media3.common.Timeline
    public int getWindowCount() {
        int i;
        int size = this.mediaItems.size();
        if (this.fakeMediaItem == null) {
            i = 0;
        } else {
            i = 1;
        }
        return size + i;
    }

    @Override // androidx.media3.common.Timeline
    public int hashCode() {
        return Objects.hashCode(this.mediaItems, this.mediaItemToQueueIdMap, this.fakeMediaItem);
    }

    public int indexOf(MediaItem mediaItem) {
        if (mediaItem.equals(this.fakeMediaItem)) {
            return this.mediaItems.size();
        }
        int indexOf = this.mediaItems.indexOf(mediaItem);
        if (indexOf == -1) {
            return -1;
        }
        return indexOf;
    }

    private static Timeline.Window getWindow(Timeline.Window window, MediaItem mediaItem, int i) {
        window.set(FAKE_WINDOW_UID, mediaItem, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, true, false, null, 0, -9223372036854775807L, i, i, 0);
        return window;
    }

    private QueueTimeline(ImmutableList<MediaItem> immutableList, ImmutableMap<MediaItem, Long> immutableMap, @Nullable MediaItem mediaItem) {
        this.mediaItems = immutableList;
        this.mediaItemToQueueIdMap = immutableMap;
        this.fakeMediaItem = mediaItem;
    }
}
