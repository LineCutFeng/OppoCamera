package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsTrack;
import com.oplus.aiunit.vision.kc3;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.clip.ClipType;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: Track.kt */
@SourceDebugExtension({"SMAP\nTrack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Track.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/track/Track\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n1747#2,3:79\n766#2:82\n857#2,2:83\n1789#2,3:85\n*S KotlinDebug\n*F\n+ 1 Track.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/track/Track\n*L\n39#1:79,3\n74#1:82\n74#1:83,2\n74#1:85,3\n*E\n"})
/* loaded from: classes10.dex */
public class clm<T extends NvsTrack, C extends kc3<?>> implements List<C>, KMappedMarker {

    /* renamed from: a  reason: collision with root package name */
    public final T f2887a;
    public final TrackType b;
    public final List<C> c;

    public clm() {
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.meicam.sdk.NvsTrack */
    /* JADX WARN: Multi-variable type inference failed */
    public clm(NvsTrack nvsTrack, TrackType trackType) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(nvsTrack, "nvsTrack");
        Intrinsics.checkNotNullParameter(trackType, "type");
        Intrinsics.checkNotNullParameter(arrayList, "clips");
        this.f2887a = nvsTrack;
        this.b = trackType;
        this.c = arrayList;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends C> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean b() {
        boolean z;
        List<C> list = this.c;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C c : list) {
            ClipType clipType = c.b;
            if (clipType == ClipType.SLOW_SOURCE || clipType == ClipType.SLOW_AI) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public boolean c(C c) {
        Intrinsics.checkNotNullParameter(c, "clip");
        this.f2887a.removeClip(c.f6256a.getIndex(), false);
        return this.c.remove(c);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof kc3)) {
            return false;
        }
        kc3 kc3 = (kc3) obj;
        Intrinsics.checkNotNullParameter(kc3, "element");
        return this.c.contains(kc3);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        return this.c.containsAll(collection);
    }

    public final void d(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "function");
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.c) {
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            boolean z = true;
            while (it.hasNext()) {
                kc3 kc3 = (kc3) it.next();
                if (!z || !remove(kc3)) {
                    z = false;
                }
            }
            return;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof kc3)) {
            return -1;
        }
        kc3 kc3 = (kc3) obj;
        Intrinsics.checkNotNullParameter(kc3, "element");
        return this.c.indexOf(kc3);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<C> iterator() {
        return this.c.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof kc3)) {
            return -1;
        }
        kc3 kc3 = (kc3) obj;
        Intrinsics.checkNotNullParameter(kc3, "element");
        return this.c.lastIndexOf(kc3);
    }

    @Override // java.util.List
    public final ListIterator<C> listIterator() {
        return this.c.listIterator();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.clm<T extends com.meicam.sdk.NvsTrack, C extends com.oplus.aiunit.vision.kc3<?>> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof kc3)) {
            return false;
        }
        return c((kc3) obj);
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
    public final void replaceAll(UnaryOperator<C> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.c.size();
    }

    @Override // java.util.List
    public final void sort(Comparator<? super C> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List<C> subList(int i, int i2) {
        return this.c.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends C> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator<C> listIterator(int i) {
        return this.c.listIterator(i);
    }

    @Override // java.util.List
    public Object remove(int i) {
        this.f2887a.removeClip(i, false);
        return this.c.remove(i);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "array");
        return (T[]) CollectionToArray.toArray(this, tArr);
    }
}
