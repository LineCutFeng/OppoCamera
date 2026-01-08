package com.oplus.gallery.business_lib.timeline.draw;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: BaseDecorationDrawer.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004J\u001e\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u0014¨\u0006\t"}, d2 = {"com/oplus/gallery/business_lib/timeline/draw/BaseDecorationDrawer$textDrawableMapCache$1", "Ljava/util/LinkedHashMap;", "", "Lcom/oplus/gallery/business_lib/timeline/draw/a;", "Lkotlin/collections/LinkedHashMap;", "", "eldest", "", "removeEldestEntry", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class BaseDecorationDrawer$textDrawableMapCache$1 extends LinkedHashMap<String, a> {
    public BaseDecorationDrawer$textDrawableMapCache$1() {
        super(96);
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    public /* bridge */ boolean containsValue(a aVar) {
        return super.containsValue((Object) aVar);
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Set<Map.Entry<String, a>> entrySet() {
        return getEntries();
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ a get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public /* bridge */ Set<Map.Entry<String, a>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public final /* bridge */ a getOrDefault(Object obj, a aVar) {
        return !(obj instanceof String) ? aVar : getOrDefault((String) obj, aVar);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<a> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ a remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, a> entry) {
        if (size() >= 96) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Collection<a> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        return containsValue((a) obj);
    }

    public /* bridge */ a get(String str) {
        return (a) super.get((Object) str);
    }

    public /* bridge */ a getOrDefault(String str, a aVar) {
        return (a) super.getOrDefault((Object) str, (String) aVar);
    }

    public /* bridge */ a remove(String str) {
        return (a) super.remove((Object) str);
    }

    @Override // java.util.LinkedHashMap, java.util.Map, java.util.HashMap
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, (a) obj2);
    }

    @Override // java.util.Map, java.util.HashMap
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof a)) {
            return remove((String) obj, (a) obj2);
        }
        return false;
    }

    public /* bridge */ boolean remove(String str, a aVar) {
        return super.remove((Object) str, (Object) aVar);
    }
}
