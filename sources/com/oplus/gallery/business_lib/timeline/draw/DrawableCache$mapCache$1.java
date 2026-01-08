package com.oplus.gallery.business_lib.timeline.draw;

import android.graphics.drawable.Drawable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: DrawableCache.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010'\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0014¨\u0006\t"}, d2 = {"com/oplus/gallery/business_lib/timeline/draw/DrawableCache$mapCache$1", "Ljava/util/LinkedHashMap;", "", "Landroid/graphics/drawable/Drawable;", "Lkotlin/collections/LinkedHashMap;", "removeEldestEntry", "", "eldest", "", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DrawableCache$mapCache$1 extends LinkedHashMap<String, Drawable> {
    final /* synthetic */ DrawableCache this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DrawableCache$mapCache$1(DrawableCache drawableCache, int i) {
        super(i);
        this.this$0 = drawableCache;
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    public /* bridge */ boolean containsValue(Drawable drawable) {
        return super.containsValue((Object) drawable);
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Set<Map.Entry<String, Drawable>> entrySet() {
        return getEntries();
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Drawable get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public /* bridge */ Set<Map.Entry<String, Drawable>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public final /* bridge */ Drawable getOrDefault(Object obj, Drawable drawable) {
        return !(obj instanceof String) ? drawable : getOrDefault((String) obj, drawable);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Drawable> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Drawable remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, Drawable> entry) {
        boolean z;
        if (size() >= this.this$0.f13644a) {
            z = true;
        } else {
            z = false;
        }
        if (z && entry != null) {
            entry.getValue().setState(new int[0]);
            this.this$0.d.release(entry.getValue());
        }
        return z;
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ Collection<Drawable> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof Drawable)) {
            return false;
        }
        return containsValue((Drawable) obj);
    }

    public /* bridge */ Drawable get(String str) {
        return (Drawable) super.get((Object) str);
    }

    public /* bridge */ Drawable getOrDefault(String str, Drawable drawable) {
        return (Drawable) super.getOrDefault((Object) str, (String) drawable);
    }

    public /* bridge */ Drawable remove(String str) {
        return (Drawable) super.remove((Object) str);
    }

    @Override // java.util.LinkedHashMap, java.util.Map, java.util.HashMap
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, (Drawable) obj2);
    }

    @Override // java.util.Map, java.util.HashMap
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof Drawable)) {
            return remove((String) obj, (Drawable) obj2);
        }
        return false;
    }

    public /* bridge */ boolean remove(String str, Drawable drawable) {
        return super.remove((Object) str, (Object) drawable);
    }
}
