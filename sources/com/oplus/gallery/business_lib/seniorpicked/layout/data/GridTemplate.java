package com.oplus.gallery.business_lib.seniorpicked.layout.data;

import java.util.ArrayList;
import kotlin.Metadata;

/* compiled from: GridTemplate.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0005¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/GridTemplate;", "Ljava/util/ArrayList;", "Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/Grid;", "Lkotlin/collections/ArrayList;", "()V", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class GridTemplate extends ArrayList<Grid> {
    public /* bridge */ boolean contains(Grid grid) {
        return super.contains((Object) grid);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(Grid grid) {
        return super.indexOf((Object) grid);
    }

    public /* bridge */ int lastIndexOf(Grid grid) {
        return super.lastIndexOf((Object) grid);
    }

    @Override // java.util.ArrayList, java.util.List, java.util.AbstractList
    public final /* bridge */ Grid remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ Grid removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Grid)) {
            return false;
        }
        return contains((Grid) obj);
    }

    @Override // java.util.ArrayList, java.util.List, java.util.AbstractList
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof Grid)) {
            return -1;
        }
        return indexOf((Grid) obj);
    }

    @Override // java.util.ArrayList, java.util.List, java.util.AbstractList
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof Grid)) {
            return -1;
        }
        return lastIndexOf((Grid) obj);
    }

    public /* bridge */ boolean remove(Grid grid) {
        return super.remove((Object) grid);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.List, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof Grid)) {
            return false;
        }
        return remove((Grid) obj);
    }
}
