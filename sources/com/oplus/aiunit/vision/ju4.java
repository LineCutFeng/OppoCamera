package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableList;

/* compiled from: EffectWrapper.kt */
@SourceDebugExtension({"SMAP\nEffectWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EffectWrapper.kt\ncom/oplus/gallery/standard_lib/codec/player/effect/CoordinateList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1855#2,2:285\n1855#2,2:287\n1#3:289\n*S KotlinDebug\n*F\n+ 1 EffectWrapper.kt\ncom/oplus/gallery/standard_lib/codec/player/effect/CoordinateList\n*L\n97#1:285,2\n118#1:287,2\n*E\n"})
/* loaded from: classes10.dex */
public class ju4<Key, Coordinator> implements List<Key>, KMutableList {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6048a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final LinkedHashSet c = new LinkedHashSet();
    public final LinkedHashMap d = new LinkedHashMap();
    public final ReentrantReadWriteLock e = new ReentrantReadWriteLock();

    /* compiled from: EffectWrapper.kt */
    /* loaded from: classes10.dex */
    public interface a<Coordinator> {
        Coordinator a();
    }

    /* compiled from: EffectWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class b implements Iterator<Key>, KMutableIterator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ListIterator<Key> f6049a;
        public final /* synthetic */ ju4<Key, Coordinator> b;

        public b(ListIterator<Key> listIterator, ju4<Key, Coordinator> ju4) {
            this.f6049a = listIterator;
            this.b = ju4;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f6049a.hasNext();
        }

        @Override // java.util.Iterator
        public final Key next() {
            return this.f6049a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            ListIterator<Key> listIterator = this.f6049a;
            Key previous = listIterator.previous();
            ju4<Key, Coordinator> ju4 = this.b;
            int indexOf = ju4.f6048a.indexOf(previous);
            if (indexOf >= 0) {
                ju4.f6048a.remove(indexOf);
                ju4.b.remove(indexOf);
            }
            listIterator.remove();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Key key) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (this.c.contains(key)) {
                int i3 = 0;
                return false;
            }
            ArrayList arrayList = this.f6048a;
            if (arrayList.contains(key)) {
                for (int i4 = 0; i4 < readHoldCount; i4++) {
                    readLock.lock();
                }
                writeLock.unlock();
                return false;
            }
            a aVar = (a) this.d.get(key);
            if (aVar == null) {
                for (int i5 = 0; i5 < readHoldCount; i5++) {
                    readLock.lock();
                }
                writeLock.unlock();
                return false;
            }
            Object a2 = aVar.a();
            if (a2 == null) {
                for (int i6 = 0; i6 < readHoldCount; i6++) {
                    readLock.lock();
                }
                writeLock.unlock();
                return false;
            }
            arrayList.add(key);
            this.b.add(a2);
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
            return true;
        } finally {
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0094 A[DONT_GENERATE, LOOP:2: B:39:0x0092->B:40:0x0094, LOOP_END] */
    @Override // java.util.List
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean addAll(int r11, java.util.Collection<? extends Key> r12) {
        /*
            r10 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r10.e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r0.readLock()
            int r2 = r0.getWriteHoldCount()
            r3 = 0
            if (r2 != 0) goto L_0x0017
            int r2 = r0.getReadHoldCount()
            goto L_0x0018
        L_0x0017:
            r2 = r3
        L_0x0018:
            r4 = r3
        L_0x0019:
            if (r4 >= r2) goto L_0x0021
            r1.unlock()
            int r4 = r4 + 1
            goto L_0x0019
        L_0x0021:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.lock()
            boolean r4 = r12.isEmpty()     // Catch: all -> 0x009e
            if (r4 == 0) goto L_0x002f
            goto L_0x0091
        L_0x002f:
            if (r11 < 0) goto L_0x0091
            java.util.ArrayList r4 = r10.f6048a
            int r5 = r4.size()     // Catch: all -> 0x009e
            if (r11 <= r5) goto L_0x003a
            goto L_0x0091
        L_0x003a:
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: all -> 0x009e
            r5.<init>()     // Catch: all -> 0x009e
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: all -> 0x009e
            r6.<init>()     // Catch: all -> 0x009e
            java.lang.Iterable r12 = (java.lang.Iterable) r12     // Catch: all -> 0x009e
            java.util.Iterator r12 = r12.iterator()     // Catch: all -> 0x009e
        L_0x004a:
            boolean r7 = r12.hasNext()     // Catch: all -> 0x009e
            if (r7 == 0) goto L_0x0080
            java.lang.Object r7 = r12.next()     // Catch: all -> 0x009e
            java.util.LinkedHashSet r8 = r10.c     // Catch: all -> 0x009e
            boolean r8 = r8.contains(r7)     // Catch: all -> 0x009e
            if (r8 != 0) goto L_0x004a
            java.util.LinkedHashMap r8 = r10.d
            boolean r9 = r8.containsKey(r7)     // Catch: all -> 0x009e
            if (r9 == 0) goto L_0x004a
            boolean r9 = r4.contains(r7)     // Catch: all -> 0x009e
            if (r9 != 0) goto L_0x004a
            java.lang.Object r8 = r8.get(r7)     // Catch: all -> 0x009e
            com.oplus.aiunit.vision.ju4$a r8 = (com.oplus.aiunit.vision.ju4.a) r8     // Catch: all -> 0x009e
            if (r8 == 0) goto L_0x004a
            java.lang.Object r8 = r8.a()     // Catch: all -> 0x009e
            if (r8 != 0) goto L_0x0079
            goto L_0x004a
        L_0x0079:
            r5.add(r7)     // Catch: all -> 0x009e
            r6.add(r8)     // Catch: all -> 0x009e
            goto L_0x004a
        L_0x0080:
            boolean r12 = r5.isEmpty()     // Catch: all -> 0x009e
            if (r12 == 0) goto L_0x0087
            goto L_0x0091
        L_0x0087:
            r4.addAll(r11, r5)     // Catch: all -> 0x009e
            java.util.ArrayList r10 = r10.b     // Catch: all -> 0x009e
            r10.addAll(r11, r6)     // Catch: all -> 0x009e
            r10 = 1
            goto L_0x0092
        L_0x0091:
            r10 = r3
        L_0x0092:
            if (r3 >= r2) goto L_0x009a
            r1.lock()
            int r3 = r3 + 1
            goto L_0x0092
        L_0x009a:
            r0.unlock()
            return r10
        L_0x009e:
            r10 = move-exception
        L_0x009f:
            if (r3 >= r2) goto L_0x00a7
            r1.lock()
            int r3 = r3 + 1
            goto L_0x009f
        L_0x00a7:
            r0.unlock()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ju4.addAll(int, java.util.Collection):boolean");
    }

    public final void b(String str, a aVar, Function0 function0) {
        int i;
        Intrinsics.checkNotNullParameter(aVar, "factory");
        Intrinsics.checkNotNullParameter(function0, "canEffect");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.d.put(str, aVar);
            if (!((Boolean) function0.invoke()).booleanValue()) {
                c(str);
            }
            Unit unit = Unit.INSTANCE;
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(String str) {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.c.add(str);
            remove((ju4<Key, Coordinator>) str);
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f6048a.clear();
            this.b.clear();
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Key key) {
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            return this.f6048a.contains(key);
        } finally {
            readLock.unlock();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "elements");
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            return this.f6048a.containsAll(collection);
        } finally {
            readLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0022 A[Catch: all -> 0x0040, TRY_ENTER, TryCatch #0 {all -> 0x0040, blocks: (B:4:0x000f, B:9:0x001a, B:12:0x0022, B:13:0x003f), top: B:17:0x000f }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001a A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:4:0x000f, B:9:0x001a, B:12:0x0022, B:13:0x003f), top: B:17:0x000f }] */
    @Override // java.util.List
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final Key get(int r5) {
        /*
            r4 = this;
            java.lang.String r0 = "Index: "
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r4.e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r1.readLock()
            r1.lock()
            java.util.ArrayList r4 = r4.f6048a
            if (r5 < 0) goto L_0x0017
            int r2 = r4.size()     // Catch: all -> 0x0040
            if (r5 >= r2) goto L_0x0017
            r2 = 1
            goto L_0x0018
        L_0x0017:
            r2 = 0
        L_0x0018:
            if (r2 == 0) goto L_0x0022
            java.lang.Object r4 = r4.get(r5)     // Catch: all -> 0x0040
            r1.unlock()
            return r4
        L_0x0022:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException     // Catch: all -> 0x0040
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x0040
            r3.<init>(r0)     // Catch: all -> 0x0040
            r3.append(r5)     // Catch: all -> 0x0040
            java.lang.String r5 = ", Size: "
            r3.append(r5)     // Catch: all -> 0x0040
            int r4 = r4.size()     // Catch: all -> 0x0040
            r3.append(r4)     // Catch: all -> 0x0040
            java.lang.String r4 = r3.toString()     // Catch: all -> 0x0040
            r2.<init>(r4)     // Catch: all -> 0x0040
            throw r2     // Catch: all -> 0x0040
        L_0x0040:
            r4 = move-exception
            r1.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ju4.get(int):java.lang.Object");
    }

    @Override // java.util.List
    public int indexOf(Key key) {
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            return this.f6048a.indexOf(key);
        } finally {
            readLock.unlock();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            return this.f6048a.isEmpty();
        } finally {
            readLock.unlock();
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<Key> iterator() {
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ListIterator listIterator = new ArrayList(this.f6048a).listIterator();
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            return new b(listIterator, this);
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // java.util.List
    public int lastIndexOf(Key key) {
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            return this.f6048a.lastIndexOf(key);
        } finally {
            readLock.unlock();
        }
    }

    @Override // java.util.List
    public final ListIterator<Key> listIterator() {
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            throw new UnsupportedOperationException("listIterator is not supported due to coordination constraints.");
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0034 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #0 {all -> 0x002f, blocks: (B:11:0x0027, B:18:0x0034, B:23:0x0049, B:24:0x006b), top: B:29:0x0027 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0049 A[Catch: all -> 0x002f, TRY_ENTER, TryCatch #0 {all -> 0x002f, blocks: (B:11:0x0027, B:18:0x0034, B:23:0x0049, B:24:0x006b), top: B:29:0x0027 }] */
    @Override // java.util.List
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final Key remove(int r8) {
        /*
            r7 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r7.e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r0.readLock()
            int r2 = r0.getWriteHoldCount()
            r3 = 0
            if (r2 != 0) goto L_0x0012
            int r2 = r0.getReadHoldCount()
            goto L_0x0013
        L_0x0012:
            r2 = r3
        L_0x0013:
            r4 = r3
        L_0x0014:
            if (r4 >= r2) goto L_0x001c
            r1.unlock()
            int r4 = r4 + 1
            goto L_0x0014
        L_0x001c:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.lock()
            java.util.ArrayList r4 = r7.f6048a
            if (r8 < 0) goto L_0x0031
            int r5 = r4.size()     // Catch: all -> 0x002f
            if (r8 >= r5) goto L_0x0031
            r5 = 1
            goto L_0x0032
        L_0x002f:
            r7 = move-exception
            goto L_0x006c
        L_0x0031:
            r5 = r3
        L_0x0032:
            if (r5 == 0) goto L_0x0049
            java.util.ArrayList r7 = r7.b     // Catch: all -> 0x002f
            r7.remove(r8)     // Catch: all -> 0x002f
            java.lang.Object r7 = r4.remove(r8)     // Catch: all -> 0x002f
        L_0x003d:
            if (r3 >= r2) goto L_0x0045
            r1.lock()
            int r3 = r3 + 1
            goto L_0x003d
        L_0x0045:
            r0.unlock()
            return r7
        L_0x0049:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException     // Catch: all -> 0x002f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x002f
            r5.<init>()     // Catch: all -> 0x002f
            java.lang.String r6 = "Index: "
            r5.append(r6)     // Catch: all -> 0x002f
            r5.append(r8)     // Catch: all -> 0x002f
            java.lang.String r8 = ", Size: "
            r5.append(r8)     // Catch: all -> 0x002f
            int r8 = r4.size()     // Catch: all -> 0x002f
            r5.append(r8)     // Catch: all -> 0x002f
            java.lang.String r8 = r5.toString()     // Catch: all -> 0x002f
            r7.<init>(r8)     // Catch: all -> 0x002f
            throw r7     // Catch: all -> 0x002f
        L_0x006c:
            if (r3 >= r2) goto L_0x0074
            r1.lock()
            int r3 = r3 + 1
            goto L_0x006c
        L_0x0074:
            r0.unlock()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ju4.remove(int):java.lang.Object");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(collection, "elements");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (collection.isEmpty()) {
                z = false;
            } else {
                ListIterator listIterator = this.f6048a.listIterator();
                z = false;
                while (listIterator.hasNext()) {
                    if (collection.contains(listIterator.next())) {
                        int previousIndex = listIterator.previousIndex();
                        listIterator.remove();
                        this.b.remove(previousIndex);
                        z = true;
                    }
                }
            }
            return z;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        int i;
        Intrinsics.checkNotNullParameter(collection, "elements");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            boolean isEmpty = collection.isEmpty();
            ArrayList arrayList = this.f6048a;
            boolean z = true;
            if (isEmpty) {
                if (arrayList.isEmpty()) {
                    z = false;
                }
                clear();
            } else {
                ListIterator listIterator = arrayList.listIterator();
                boolean z2 = false;
                while (listIterator.hasNext()) {
                    if (!collection.contains(listIterator.next())) {
                        int previousIndex = listIterator.previousIndex();
                        listIterator.remove();
                        this.b.remove(previousIndex);
                        z2 = true;
                    }
                }
                z = z2;
            }
            return z;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // java.util.List
    public final Key set(int i, Key key) {
        int i2;
        boolean z;
        Object obj;
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i3 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i2 = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (!this.c.contains(key)) {
                ArrayList arrayList = this.f6048a;
                if (i < 0 || i >= arrayList.size()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + arrayList.size());
                } else if (!Intrinsics.areEqual(arrayList.get(i), key)) {
                    int indexOf = arrayList.indexOf(key);
                    ArrayList arrayList2 = this.b;
                    if (indexOf != -1) {
                        obj = arrayList2.get(indexOf);
                    } else {
                        a aVar = (a) this.d.get(key);
                        if (aVar != null) {
                            obj = aVar.a();
                            if (obj == null) {
                            }
                        }
                    }
                    arrayList2.set(i, obj);
                    key = (Key) arrayList.set(i, key);
                }
            }
            return key;
        } finally {
            while (i3 < i2) {
                readLock.lock();
                i3++;
            }
            writeLock.unlock();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6048a.size();
    }

    @Override // java.util.List
    public final List<Key> subList(int i, int i2) {
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            throw new UnsupportedOperationException("subList is not supported due to coordination constraints.");
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.lang.Object
    public final String toString() {
        return this.f6048a.toString();
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "array");
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List
    public final ListIterator<Key> listIterator(int i) {
        ReentrantReadWriteLock.ReadLock readLock = this.e.readLock();
        readLock.lock();
        try {
            throw new UnsupportedOperationException("listIterator is not supported due to coordination constraints.");
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Key key) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        ArrayList arrayList = this.f6048a;
        try {
            Integer valueOf = Integer.valueOf(arrayList.indexOf(key));
            boolean z = true;
            if (!(valueOf.intValue() >= 0)) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                arrayList.remove(intValue);
                this.b.remove(intValue);
            } else {
                z = false;
            }
            return z;
        } finally {
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // java.util.List
    public final void add(int i, Key key) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i3 = 0; i3 < readHoldCount; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (!this.c.contains(key)) {
                ArrayList arrayList = this.f6048a;
                if (arrayList.contains(key)) {
                    while (i2 < readHoldCount) {
                        readLock.lock();
                        i2++;
                    }
                    writeLock.unlock();
                    return;
                }
                a aVar = (a) this.d.get(key);
                if (aVar == null) {
                    while (i2 < readHoldCount) {
                        readLock.lock();
                        i2++;
                    }
                    writeLock.unlock();
                    return;
                }
                Object a2 = aVar.a();
                if (a2 == null) {
                    while (i2 < readHoldCount) {
                        readLock.lock();
                        i2++;
                    }
                    writeLock.unlock();
                    return;
                }
                arrayList.add(i, key);
                this.b.add(i, a2);
                Unit unit = Unit.INSTANCE;
                while (i2 < readHoldCount) {
                    readLock.lock();
                    i2++;
                }
                writeLock.unlock();
            }
        } finally {
            while (i2 < readHoldCount) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends Key> collection) {
        boolean z;
        ArrayList arrayList;
        a aVar;
        Object a2;
        Intrinsics.checkNotNullParameter(collection, "elements");
        ReentrantReadWriteLock reentrantReadWriteLock = this.e;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (collection.isEmpty()) {
                z = false;
            } else {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it = collection.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    arrayList = this.f6048a;
                    if (!hasNext) {
                        break;
                    }
                    Object next = it.next();
                    if (!this.c.contains(next)) {
                        LinkedHashMap linkedHashMap = this.d;
                        if (linkedHashMap.containsKey(next) && !arrayList.contains(next) && (aVar = (a) linkedHashMap.get(next)) != null && (a2 = aVar.a()) != null) {
                            arrayList2.add(next);
                            arrayList3.add(a2);
                        }
                    }
                }
                arrayList.addAll(arrayList2);
                this.b.addAll(arrayList3);
                z = true;
            }
            return z;
        } finally {
            while (i < readHoldCount) {
                readLock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
