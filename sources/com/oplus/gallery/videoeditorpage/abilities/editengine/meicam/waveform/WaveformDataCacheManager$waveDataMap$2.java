package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform;

import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.WaveformDataCacheManager;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WaveformDataCacheManager.kt */
/* loaded from: classes11.dex */
public final class WaveformDataCacheManager$waveDataMap$2 extends Lambda implements Function0<AnonymousClass1> {
    public static final WaveformDataCacheManager$waveDataMap$2 INSTANCE = new WaveformDataCacheManager$waveDataMap$2();

    public WaveformDataCacheManager$waveDataMap$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final AnonymousClass1 invoke() {
        return new LinkedHashMap<String, WaveformDataCacheManager.a>() { // from class: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.WaveformDataCacheManager$waveDataMap$2.1
            @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj == null ? true : obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            public /* bridge */ boolean containsValue(WaveformDataCacheManager.a aVar) {
                return super.containsValue((Object) aVar);
            }

            @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
            public final /* bridge */ Set<Map.Entry<String, WaveformDataCacheManager.a>> entrySet() {
                return getEntries();
            }

            @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
            public final /* bridge */ WaveformDataCacheManager.a get(Object obj) {
                if (!(obj == null ? true : obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            public /* bridge */ Set<Map.Entry<String, WaveformDataCacheManager.a>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public final /* bridge */ WaveformDataCacheManager.a getOrDefault(Object obj, WaveformDataCacheManager.a aVar) {
                return !(obj == null ? true : obj instanceof String) ? aVar : getOrDefault((String) obj, aVar);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<WaveformDataCacheManager.a> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
            public final /* bridge */ WaveformDataCacheManager.a remove(Object obj) {
                if (!(obj == null ? true : obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, WaveformDataCacheManager.a> entry) {
                boolean z;
                boolean z2;
                WaveformDataCacheManager.a value;
                boolean z3 = true;
                int i = 0;
                if (size() >= 25) {
                    z = true;
                } else {
                    z = false;
                }
                if (WaveformDataCacheManager.f15605a >= 78643200) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z && !z2) {
                    z3 = false;
                }
                if (!(!z3 || entry == null || (value = entry.getValue()) == null)) {
                    float[] fArr = value.b;
                    if (fArr != null) {
                        i = fArr.length;
                    }
                    long j = ((long) i) * 4;
                    long j2 = WaveformDataCacheManager.f15605a - j;
                    WaveformDataCacheManager.f15605a = j2;
                    WaveformDataCacheManager.f15605a = Math.max(0L, j2);
                    StringBuilder a2 = gq.a("Removing eldest entry, size: ", j, ", total: ");
                    a2.append(WaveformDataCacheManager.f15605a);
                    kg8.b("WaveformDataCacheManager", 3, a2.toString());
                }
                return z3;
            }

            @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
            public final /* bridge */ Collection<WaveformDataCacheManager.a> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof WaveformDataCacheManager.a)) {
                    return false;
                }
                return containsValue((WaveformDataCacheManager.a) obj);
            }

            public /* bridge */ WaveformDataCacheManager.a get(String str) {
                return (WaveformDataCacheManager.a) super.get((Object) str);
            }

            public /* bridge */ WaveformDataCacheManager.a getOrDefault(String str, WaveformDataCacheManager.a aVar) {
                return (WaveformDataCacheManager.a) super.getOrDefault((Object) str, (String) aVar);
            }

            public /* bridge */ WaveformDataCacheManager.a remove(String str) {
                return (WaveformDataCacheManager.a) super.remove((Object) str);
            }

            @Override // java.util.LinkedHashMap, java.util.Map, java.util.HashMap
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                return !(obj == null ? true : obj instanceof String) ? obj2 : getOrDefault((String) obj, (WaveformDataCacheManager.a) obj2);
            }

            @Override // java.util.Map, java.util.HashMap
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj == null ? true : obj instanceof String) && (obj2 instanceof WaveformDataCacheManager.a)) {
                    return remove((String) obj, (WaveformDataCacheManager.a) obj2);
                }
                return false;
            }

            public /* bridge */ boolean remove(String str, WaveformDataCacheManager.a aVar) {
                return super.remove((Object) str, (Object) aVar);
            }
        };
    }
}
