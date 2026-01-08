package com.oplus.aiunit.vision;

import java.util.AbstractList;
import java.util.List;

/* compiled from: Throwables.java */
/* loaded from: classes3.dex */
public final class z0m extends AbstractList<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f12791a;

    public z0m(List list) {
        this.f12791a = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        List list = this.f12791a;
        return list.get((list.size() - i) - 1);
    }

    @Override // java.util.AbstractCollection, java.util.List, java.util.Collection
    public final int size() {
        return this.f12791a.size();
    }
}
