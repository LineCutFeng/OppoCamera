package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsAudioTrack;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoTrack;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: Timeline.kt */
@SourceDebugExtension({"SMAP\nTimeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timeline.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/Timeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1#2:120\n766#3:121\n857#3,2:122\n1789#3,3:124\n*S KotlinDebug\n*F\n+ 1 Timeline.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/Timeline\n*L\n115#1:121\n115#1:122,2\n115#1:124,3\n*E\n"})
/* loaded from: classes10.dex */
public final class wam implements List<clm<?, ?>>, KMappedMarker {

    /* renamed from: a  reason: collision with root package name */
    public final NvsTimeline f11623a;
    public final List<clm<?, ?>> b;

    public wam() {
        throw null;
    }

    public wam(NvsTimeline nvsTimeline) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
        Intrinsics.checkNotNullParameter(arrayList, "tracks");
        this.f11623a = nvsTimeline;
        this.b = arrayList;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, clm<?, ?> clm) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends clm<?, ?>> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final clm<?, ?> b(TrackType trackType, int i) {
        clm<?, ?> clm;
        Intrinsics.checkNotNullParameter(trackType, "trackType");
        TrackType trackType2 = TrackType.AUDIO;
        NvsTimeline nvsTimeline = this.f11623a;
        if (trackType == trackType2) {
            NvsAudioTrack insertAudioTrack = nvsTimeline.insertAudioTrack(i);
            Intrinsics.checkNotNullExpressionValue(insertAudioTrack, "insertAudioTrack(...)");
            clm = new ad1(insertAudioTrack, trackType);
        } else {
            NvsVideoTrack insertVideoTrack = nvsTimeline.insertVideoTrack(i);
            Intrinsics.checkNotNullExpressionValue(insertVideoTrack, "insertVideoTrack(...)");
            clm = new win(insertVideoTrack, trackType);
        }
        this.b.add(clm);
        return clm;
    }

    public final clm<?, ?> c(TrackType trackType) {
        clm<?, ?> clm;
        boolean z;
        Intrinsics.checkNotNullParameter(trackType, "type");
        Iterator<clm<?, ?>> it = iterator();
        while (true) {
            if (!it.hasNext()) {
                clm = null;
                break;
            }
            clm = it.next();
            if (clm.b == trackType) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        return clm;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof clm)) {
            return false;
        }
        clm clm = (clm) obj;
        Intrinsics.checkNotNullParameter(clm, "element");
        return this.b.contains(clm);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        return this.b.containsAll(collection);
    }

    public final long d() {
        return this.f11623a.getDuration();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Object
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wam)) {
            return false;
        }
        wam wam = (wam) obj;
        if (Intrinsics.areEqual(this.f11623a, wam.f11623a) && Intrinsics.areEqual(this.b, wam.b)) {
            return true;
        }
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.List
    public final clm<?, ?> get(int i) {
        return this.b.get(i);
    }

    @Override // java.util.List, java.util.Collection, java.lang.Object
    public final int hashCode() {
        return this.b.hashCode() + (this.f11623a.hashCode() * 31);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof clm)) {
            return -1;
        }
        clm clm = (clm) obj;
        Intrinsics.checkNotNullParameter(clm, "element");
        return this.b.indexOf(clm);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<clm<?, ?>> iterator() {
        return this.b.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof clm)) {
            return -1;
        }
        clm clm = (clm) obj;
        Intrinsics.checkNotNullParameter(clm, "element");
        return this.b.lastIndexOf(clm);
    }

    @Override // java.util.List
    public final ListIterator<clm<?, ?>> listIterator() {
        return this.b.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof clm)) {
            return false;
        }
        clm clm = (clm) obj;
        Intrinsics.checkNotNullParameter(clm, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        int type = clm.f2887a.getType();
        NvsTimeline nvsTimeline = this.f11623a;
        T t = clm.f2887a;
        if (type == 1) {
            nvsTimeline.removeAudioTrack(t.getIndex());
        } else {
            nvsTimeline.removeVideoTrack(t.getIndex());
        }
        return this.b.remove(clm);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator<clm<?, ?>> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // java.util.List
    public final /* bridge */ /* synthetic */ clm<?, ?> set(int i, clm<?, ?> clm) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.b.size();
    }

    @Override // java.util.List
    public final void sort(Comparator<? super clm<?, ?>> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List<clm<?, ?>> subList(int i, int i2) {
        return this.b.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.lang.Object
    public final String toString() {
        StringBuilder sb = new StringBuilder("Timeline(nvsTimeline=");
        sb.append(this.f11623a);
        sb.append(", tracks=");
        return irl.a(sb, this.b, ')');
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends clm<?, ?>> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator<clm<?, ?>> listIterator(int i) {
        return this.b.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "array");
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.List
    public final clm<?, ?> remove(int i) {
        clm<?, ?> remove = this.b.remove(i);
        int type = remove.f2887a.getType();
        NvsTimeline nvsTimeline = this.f11623a;
        T t = remove.f2887a;
        if (type == 1) {
            nvsTimeline.removeAudioTrack(t.getIndex());
        } else {
            nvsTimeline.removeVideoTrack(t.getIndex());
        }
        return remove;
    }
}
