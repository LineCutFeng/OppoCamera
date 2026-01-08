package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.basebiz.task.IThumbTask;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringBuilderJVMKt;

/* compiled from: ThumbTaskMapManager.kt */
@SourceDebugExtension({"SMAP\nThumbTaskMapManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbTaskMapManager.kt\ncom/oplus/gallery/business_lib/viewmodel/loader/ThumbTaskMapManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,260:1\n1855#2,2:261\n526#3:263\n511#3,6:264\n215#4,2:270\n*S KotlinDebug\n*F\n+ 1 ThumbTaskMapManager.kt\ncom/oplus/gallery/business_lib/viewmodel/loader/ThumbTaskMapManager\n*L\n129#1:261,2\n139#1:263\n139#1:264,6\n142#1:270,2\n*E\n"})
/* loaded from: classes8.dex */
public class w4m<T extends IThumbTask> extends ttl<T> {
    public boolean h;
    public final List<e<T>> i = CollectionsKt.listOf((Object[]) new e[]{new a(), new d(), new b(), new c()});
    public final StringBuffer j = new StringBuffer();
    public final CopyOnWriteArrayList<T> k = new CopyOnWriteArrayList<>();

    /* compiled from: ThumbTaskMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class a<T extends IThumbTask> extends e<T> {
        @Override // com.oplus.aiunit.vision.w4m.e
        public final boolean a(T t) {
            Intrinsics.checkNotNullParameter(t, "task");
            if (t.b() == IThumbTask.TaskType.BLOCK) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: ThumbTaskMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class b<T extends IThumbTask> extends e<T> {
        @Override // com.oplus.aiunit.vision.w4m.e
        public final boolean a(T t) {
            Intrinsics.checkNotNullParameter(t, "task");
            if (t.b() == IThumbTask.TaskType.CLOUD) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: ThumbTaskMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class c<T extends IThumbTask> extends e<T> {
        @Override // com.oplus.aiunit.vision.w4m.e
        public final boolean a(T t) {
            Intrinsics.checkNotNullParameter(t, "task");
            if (t.b() == IThumbTask.TaskType.LOCAL_RETRY) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: ThumbTaskMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class d<T extends IThumbTask> extends e<T> {
        @Override // com.oplus.aiunit.vision.w4m.e
        public final boolean a(T t) {
            Intrinsics.checkNotNullParameter(t, "task");
            if (t.b() == IThumbTask.TaskType.LOCAL) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: ThumbTaskMapManager.kt */
    @VisibleForTesting(otherwise = 2)
    @SourceDebugExtension({"SMAP\nThumbTaskMapManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbTaskMapManager.kt\ncom/oplus/gallery/business_lib/viewmodel/loader/ThumbTaskMapManager$Searcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,260:1\n1#2:261\n*E\n"})
    /* loaded from: classes8.dex */
    public static abstract class e<T extends IThumbTask> {

        /* renamed from: a  reason: collision with root package name */
        public int f11557a;
        public int b;

        public abstract boolean a(T t);

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getClass().getSimpleName());
            sb.append('(');
            sb.append(this.f11557a);
            sb.append(", ");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w4m(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
    }

    @Override // com.oplus.aiunit.vision.qtl
    public final void e() {
        if (this.h) {
            synchronized (this.j) {
                if (!StringsKt.isBlank(this.j)) {
                    StringBuffer stringBuffer = this.j;
                    stringBuffer.delete(0, stringBuffer.length());
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* renamed from: g */
    public final void a(int i, T t) {
        Intrinsics.checkNotNullParameter(t, "task");
        if (i < 0) {
            this.k.add(t);
        } else {
            super.a(i, t);
        }
    }

    /* renamed from: i */
    public final T c() {
        ConcurrentHashMap<Integer, Task> concurrentHashMap;
        StringBuffer stringBuffer;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean isEmpty = isEmpty();
        AtomicBoolean atomicBoolean = this.f9164a;
        if (isEmpty) {
            atomicBoolean.set(false);
            return null;
        }
        CopyOnWriteArrayList<T> copyOnWriteArrayList = this.k;
        if (!copyOnWriteArrayList.isEmpty()) {
            return copyOnWriteArrayList.remove(0);
        }
        List<e<T>> list = this.i;
        Iterator<e<T>> it = list.iterator();
        int i = -1;
        do {
            boolean hasNext = it.hasNext();
            concurrentHashMap = this.d;
            stringBuffer = this.j;
            if (!hasNext) {
                break;
            }
            e<T> next = it.next();
            IntRange intRange = this.f;
            next.getClass();
            Intrinsics.checkNotNullParameter(concurrentHashMap, "map");
            Intrinsics.checkNotNullParameter(intRange, "range");
            if (w65.j(intRange) || concurrentHashMap.isEmpty()) {
                i = -1;
            } else {
                int i2 = -1;
                while (i2 < 0) {
                    int first = intRange.getFirst();
                    int last = intRange.getLast();
                    int i3 = next.f11557a;
                    if (first > i3 || i3 > last) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (!z8) {
                        int first2 = intRange.getFirst();
                        int last2 = intRange.getLast();
                        int i4 = next.b;
                        if (first2 > i4 || i4 > last2) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (!z13) {
                            break;
                        }
                    }
                    int first3 = intRange.getFirst();
                    int last3 = intRange.getLast();
                    int i5 = next.f11557a;
                    if (first3 > i5 || i5 > last3) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    if (z9) {
                        T t = (T) ((IThumbTask) concurrentHashMap.get(Integer.valueOf(i5)));
                        if (t == null || !next.a(t)) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (z12) {
                            i2 = next.f11557a;
                        }
                        next.f11557a--;
                    }
                    if (i2 < 0) {
                        int first4 = intRange.getFirst();
                        int last4 = intRange.getLast();
                        int i6 = next.b;
                        if (first4 > i6 || i6 > last4) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            T t2 = (T) ((IThumbTask) concurrentHashMap.get(Integer.valueOf(i6)));
                            if (t2 == null || !next.a(t2)) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                i2 = next.b;
                            }
                            next.b++;
                        }
                    }
                }
                i = i2;
            }
            if (i < 0 && k()) {
                if (this.h) {
                    stringBuffer.append(",restartV");
                }
                return c();
            }
        } while (i < 0);
        if (i < 0) {
            for (e<T> eVar : list) {
                IntRange intRange2 = this.g;
                eVar.getClass();
                Intrinsics.checkNotNullParameter(concurrentHashMap, "map");
                Intrinsics.checkNotNullParameter(intRange2, "range");
                if (w65.j(intRange2) || concurrentHashMap.isEmpty()) {
                    i = -1;
                } else {
                    int i7 = -1;
                    while (i7 < 0) {
                        int first5 = intRange2.getFirst();
                        int last5 = intRange2.getLast();
                        int i8 = eVar.f11557a;
                        if (first5 > i8 || i8 > last5) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            int first6 = intRange2.getFirst();
                            int last6 = intRange2.getLast();
                            int i9 = eVar.b;
                            if (first6 > i9 || i9 > last6) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (!z7) {
                                break;
                            }
                        }
                        if (eVar.f11557a - intRange2.getFirst() > intRange2.getLast() - eVar.b) {
                            int first7 = intRange2.getFirst();
                            int last7 = intRange2.getLast();
                            int i10 = eVar.f11557a;
                            if (first7 > i10 || i10 > last7) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (z3) {
                                T t3 = (T) ((IThumbTask) concurrentHashMap.get(Integer.valueOf(i10)));
                                if (t3 == null || !eVar.a(t3)) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                if (z4) {
                                    i7 = eVar.f11557a;
                                }
                                eVar.f11557a--;
                            }
                        } else {
                            int first8 = intRange2.getFirst();
                            int last8 = intRange2.getLast();
                            int i11 = eVar.b;
                            if (first8 > i11 || i11 > last8) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (z5) {
                                T t4 = (T) ((IThumbTask) concurrentHashMap.get(Integer.valueOf(i11)));
                                if (t4 == null || !eVar.a(t4)) {
                                    z6 = false;
                                } else {
                                    z6 = true;
                                }
                                if (z6) {
                                    i7 = eVar.b;
                                }
                                eVar.b++;
                            }
                        }
                    }
                    i = i7;
                }
                if (i >= 0 || !k()) {
                    if (i >= 0) {
                        break;
                    }
                } else {
                    if (this.h) {
                        stringBuffer.append(",restartA");
                    }
                    return c();
                }
            }
        }
        if (this.h) {
            stringBuffer.append("," + i);
            if (stringBuffer.length() > 500) {
                e();
            }
        }
        if (i < 0) {
            IntRange intRange3 = this.g;
            if (!concurrentHashMap.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    int first9 = intRange3.getFirst();
                    int last9 = intRange3.getLast();
                    int intValue = ((Number) entry.getKey()).intValue();
                    if (first9 > intValue || intValue > last9) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                StringBuilder sb2 = new StringBuilder("clearTaskOutOfRange. range ");
                sb2.append(intRange3);
                sb2.append(", clearMap.size: ");
                sb2.append(linkedHashMap.size());
                sb2.append(", trashTaskMap.size: ");
                ConcurrentHashMap<Integer, Task> concurrentHashMap2 = this.e;
                sb2.append(concurrentHashMap2.size());
                sb2.append(' ');
                kg8.b("TIMELINE.ThumbTaskMapManager", 3, sb2.toString());
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    int intValue2 = ((Number) entry2.getKey()).intValue();
                    IThumbTask iThumbTask = (IThumbTask) entry2.getValue();
                    IThumbTask iThumbTask2 = (IThumbTask) concurrentHashMap.remove(Integer.valueOf(intValue2));
                    if (iThumbTask2 != null) {
                        concurrentHashMap2.put(Integer.valueOf(intValue2), iThumbTask2);
                        if (this.h) {
                            sb.append("[" + intValue2 + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + iThumbTask.getId() + ']');
                            if (sb.length() > 500) {
                                kg8.b("TIMELINE.ThumbTaskMapManager", 3, "clearTaskOutOfRange. " + j() + ", " + ((Object) sb));
                                StringsKt__StringBuilderJVMKt.clear(sb);
                            }
                        }
                    }
                }
                kg8.b("TIMELINE.ThumbTaskMapManager", 3, "clearTaskOutOfRange. trashTaskMap.size: " + concurrentHashMap2.size() + ", " + j() + ", " + ((Object) sb));
            }
            return null;
        }
        T t5 = (T) ((IThumbTask) concurrentHashMap.remove(Integer.valueOf(i)));
        if (isEmpty()) {
            atomicBoolean.set(false);
        }
        h(i, t5);
        return t5;
    }

    @Override // com.oplus.aiunit.vision.ttl, com.oplus.aiunit.vision.foa
    public final boolean isEmpty() {
        if (!super.isEmpty() || !this.k.isEmpty()) {
            return false;
        }
        return true;
    }

    public final String j() {
        return this.c + ",v[" + this.f + "],a[" + this.g + "],find" + this.i;
    }

    public final boolean k() {
        if (!this.f9164a.compareAndSet(true, false)) {
            return false;
        }
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            int first = this.f.getFirst();
            eVar.f11557a = first;
            eVar.b = first;
        }
        return true;
    }

    public void h(int i, IThumbTask iThumbTask) {
    }
}
