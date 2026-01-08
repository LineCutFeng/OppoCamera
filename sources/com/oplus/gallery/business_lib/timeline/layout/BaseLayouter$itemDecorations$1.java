package com.oplus.gallery.business_lib.timeline.layout;

import com.oplus.aiunit.vision.kq1;
import com.oplus.aiunit.vision.w65;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: BaseLayouter.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004J\u001e\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u0014¨\u0006\t"}, d2 = {"com/oplus/gallery/business_lib/timeline/layout/BaseLayouter$itemDecorations$1", "Ljava/util/LinkedHashMap;", "", "Lcom/oplus/aiunit/vision/kq1;", "Lkotlin/collections/LinkedHashMap;", "", "eldest", "", "removeEldestEntry", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class BaseLayouter$itemDecorations$1 extends LinkedHashMap<Integer, kq1> {
    final /* synthetic */ BaseLayouter this$0;

    public BaseLayouter$itemDecorations$1(BaseLayouter baseLayouter) {
        this.this$0 = baseLayouter;
    }

    public /* bridge */ boolean containsKey(Integer num) {
        return super.containsKey((Object) num);
    }

    public /* bridge */ boolean containsValue(kq1 kq1) {
        return super.containsValue((Object) kq1);
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Set<Map.Entry<Integer, kq1>> entrySet() {
        return getEntries();
    }

    public /* bridge */ kq1 get(Integer num) {
        return (kq1) super.get((Object) num);
    }

    public /* bridge */ Set<Map.Entry<Integer, kq1>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Integer> getKeys() {
        return super.keySet();
    }

    public /* bridge */ kq1 getOrDefault(Integer num, kq1 kq1) {
        return (kq1) super.getOrDefault((Object) num, (Integer) kq1);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<kq1> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Set<Integer> keySet() {
        return getKeys();
    }

    public /* bridge */ kq1 remove(Integer num) {
        return (kq1) super.remove((Object) num);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Integer, kq1> entry) {
        if (size() >= w65.k(this.this$0.p) * 2) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Collection<kq1> values() {
        return getValues();
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return containsKey((Integer) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof kq1)) {
            return false;
        }
        return containsValue((kq1) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ kq1 get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return get((Integer) obj);
    }

    public final /* bridge */ kq1 getOrDefault(Object obj, kq1 kq1) {
        return !(obj instanceof Integer) ? kq1 : getOrDefault((Integer) obj, kq1);
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ kq1 remove(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return remove((Integer) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.Map, java.util.HashMap
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Integer) ? obj2 : getOrDefault((Integer) obj, (kq1) obj2);
    }

    public /* bridge */ boolean remove(Integer num, kq1 kq1) {
        return super.remove((Object) num, (Object) kq1);
    }

    @Override // java.util.Map, java.util.HashMap
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof Integer) && (obj2 instanceof kq1)) {
            return remove((Integer) obj, (kq1) obj2);
        }
        return false;
    }
}
