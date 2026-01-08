package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: SelectionData.kt */
@SourceDebugExtension({"SMAP\nSelectionData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionData.kt\ncom/oplus/gallery/framework/abilities/selection/base/SelectionData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n1855#2,2:226\n*S KotlinDebug\n*F\n+ 1 SelectionData.kt\ncom/oplus/gallery/framework/abilities/selection/base/SelectionData\n*L\n126#1:226,2\n*E\n"})
/* loaded from: classes9.dex */
public final class psj<T> implements qla<T> {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f8681a = new LinkedHashSet();
    public final int b = hashCode();
    public final LinkedHashSet<T> c = new LinkedHashSet<>();
    public final ReentrantLock d = new ReentrantLock();

    public static String g(Collection collection) {
        boolean z;
        int i = 0;
        if (collection == null || collection.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : collection) {
            int i2 = i + 1;
            if (i >= 5) {
                break;
            }
            sb.append(obj);
            sb.append(",");
            i = i2;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.qla
    public final boolean a(int i, fue fue) {
        boolean z;
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        LinkedHashSet<T> linkedHashSet = this.c;
        try {
            if (linkedHashSet.contains(fue)) {
                linkedHashSet.remove(fue);
                z = true;
            } else {
                z = false;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            if (bi8.W()) {
                kg8.e("SelectionData", "unSelectItem item:" + fue + ", result:" + z, null);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, tfj.i(Dispatchers.INSTANCE), null, new osj(this, i, null), 2, null);
            return z;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.qla
    public final boolean b(Set<? extends T> set) {
        Intrinsics.checkNotNullParameter(set, "items");
        kg8.e("SelectionData", "unSelectItems, items:" + set, null);
        if (set.isEmpty()) {
            kg8.e("SelectionData", "unSelectItems, items isNullOrEmpty", null);
            return false;
        }
        if (bi8.W()) {
            kg8.e("SelectionData", "unSelectItems, items:" + g(set) + ", count:" + set.size(), null);
        }
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            for (T t : set) {
                LinkedHashSet<T> linkedHashSet = this.c;
                if (linkedHashSet.contains(t)) {
                    linkedHashSet.remove(t);
                }
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            return true;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.qla
    public final boolean c(fue fue) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            boolean contains = this.c.contains(fue);
            if (bi8.W()) {
                kg8.e("SelectionData", "isItemSelected item:" + fue + ", result:" + contains, null);
            }
            return contains;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.qla
    public final void d(mr2 mr2) {
        Intrinsics.checkNotNullParameter(mr2, "onSelectionListener");
        this.f8681a.remove(mr2);
    }

    @Override // com.oplus.aiunit.vision.qla
    public final int e() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.qla
    public final void f(int i, fue fue) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            if (bi8.f2380a) {
                kg8.e("SelectionData", "selectItem, item:" + fue, null);
            }
            this.c.add(fue);
            Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, tfj.i(Dispatchers.INSTANCE), null, new msj(this, i, null), 2, null);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.qla
    public final int getSelectedItemCount() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            boolean W = bi8.W();
            LinkedHashSet<T> linkedHashSet = this.c;
            if (W) {
                kg8.e("SelectionData", "getSelectedItemCount count:" + linkedHashSet.size(), null);
            }
            return linkedHashSet.size();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.qla
    public final LinkedHashSet getSelectedItems() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return new LinkedHashSet(this.c);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void h(mr2 mr2) {
        Intrinsics.checkNotNullParameter(mr2, "onSelectionListener");
        LinkedHashSet linkedHashSet = this.f8681a;
        if (linkedHashSet.contains(mr2)) {
            kg8.e("SelectionData", "registerOnSelectionListener, already add this listener", null);
        } else {
            linkedHashSet.add(mr2);
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean i(Set<? extends T> set) {
        Intrinsics.checkNotNullParameter(set, "items");
        kg8.e("SelectionData", "selectItems, items:" + set, null);
        if (set.isEmpty()) {
            kg8.e("SelectionData", "selectItems, items isNullOrEmpty", null);
            return false;
        }
        if (bi8.W()) {
            kg8.e("SelectionData", "selectItems, items:" + g(set) + ", count:" + set.size(), null);
        }
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.c.addAll(set);
            reentrantLock.unlock();
            return true;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
