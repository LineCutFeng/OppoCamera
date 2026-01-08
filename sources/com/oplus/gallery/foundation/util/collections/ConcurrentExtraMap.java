package com.oplus.gallery.foundation.util.collections;

import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConcurrentExtraMap.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tB\u0007\b\u0016¢\u0006\u0002\u0010\nB\u001f\b\u0016\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0006\b\u0001\u0012\u00020\u0002\u0012\u0006\b\u0001\u0012\u00020\u00030\f¢\u0006\u0002\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u000fJ\u0018\u0010\u0012\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0013J\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0015J\u001a\u0010\u0016\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u00020\u00192\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0019J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0007J\u0018\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u001cJ\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0005J\u0018\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u001fJ\u001a\u0010 \u001a\u00020!2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020!J\u0018\u0010\"\u001a\u00020#2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020#J\u001a\u0010$\u001a\u00020%2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020%J\u0018\u0010&\u001a\u00020'2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020'J\u001e\u0010(\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002J\u0016\u0010)\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u000fJ\u0016\u0010,\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0013J\u0016\u0010-\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0015J\u0016\u0010.\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0017J\u0016\u0010/\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0019J\u0016\u00100\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0007J\u0016\u00101\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u001cJ\u0016\u00102\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0005J\u0016\u00103\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u001fJ\u0016\u00104\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020!J\u0016\u00105\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#J\u0016\u00106\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020%J\u0016\u00107\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'J\u0016\u00108\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0002¨\u00069"}, d2 = {"Lcom/oplus/gallery/foundation/util/collections/ConcurrentExtraMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "initialCapacity", "", "loadFactor", "", "(IF)V", "(I)V", "()V", "m", "", "(Ljava/util/Map;)V", CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, "", "key", IndexProtocol.CONFIG_DFT_VAL, "getBooleanArray", "", "getCharSequence", "", "getDouble", "", "getDoubleArray", "", "getFloat", "getFloatArray", "", CloudAcrossProcDataProvider.METHOD_GET_INT, "getIntArray", "", CloudAcrossProcDataProvider.METHOD_GET_LONG, "", "getLongArray", "", "getShort", "", "getShortArray", "", CloudAcrossProcDataProvider.METHOD_GET_STRING, "putBoolean", "", "value", "putBooleanArray", "putCharSequence", "putDouble", "putDoubleArray", "putFloat", "putFloatArray", "putInt", "putIntArray", "putLong", "putLongArray", "putShort", "putShortArray", "putString", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ConcurrentExtraMap extends ConcurrentHashMap<String, Object> {
    public ConcurrentExtraMap(int i, float f) {
        super(i, f);
    }

    public static /* synthetic */ boolean getBoolean$default(ConcurrentExtraMap concurrentExtraMap, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return concurrentExtraMap.getBoolean(str, z);
    }

    public static /* synthetic */ CharSequence getCharSequence$default(ConcurrentExtraMap concurrentExtraMap, String str, CharSequence charSequence, int i, Object obj) {
        if ((i & 2) != 0) {
            charSequence = null;
        }
        return concurrentExtraMap.getCharSequence(str, charSequence);
    }

    public static /* synthetic */ double getDouble$default(ConcurrentExtraMap concurrentExtraMap, String str, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = 0.0d;
        }
        return concurrentExtraMap.getDouble(str, d);
    }

    public static /* synthetic */ float getFloat$default(ConcurrentExtraMap concurrentExtraMap, String str, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return concurrentExtraMap.getFloat(str, f);
    }

    public static /* synthetic */ int getInt$default(ConcurrentExtraMap concurrentExtraMap, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return concurrentExtraMap.getInt(str, i);
    }

    public static /* synthetic */ long getLong$default(ConcurrentExtraMap concurrentExtraMap, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return concurrentExtraMap.getLong(str, j);
    }

    public static /* synthetic */ short getShort$default(ConcurrentExtraMap concurrentExtraMap, String str, short s, int i, Object obj) {
        if ((i & 2) != 0) {
            s = 0;
        }
        return concurrentExtraMap.getShort(str, s);
    }

    public static /* synthetic */ String getString$default(ConcurrentExtraMap concurrentExtraMap, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return concurrentExtraMap.getString(str, str2);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public final boolean getBoolean(String str, boolean z) {
        Boolean bool;
        Object obj = get((Object) str);
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return z;
    }

    public final boolean[] getBooleanArray(String str, boolean[] zArr) {
        boolean[] zArr2;
        Intrinsics.checkNotNullParameter(zArr, IndexProtocol.CONFIG_DFT_VAL);
        Object obj = get((Object) str);
        if (obj instanceof boolean[]) {
            zArr2 = (boolean[]) obj;
        } else {
            zArr2 = null;
        }
        if (zArr2 == null) {
            return zArr;
        }
        return zArr2;
    }

    public final CharSequence getCharSequence(String str, CharSequence charSequence) {
        CharSequence charSequence2;
        Object obj = get((Object) str);
        if (obj instanceof CharSequence) {
            charSequence2 = (CharSequence) obj;
        } else {
            charSequence2 = null;
        }
        if (charSequence2 == null) {
            return charSequence;
        }
        return charSequence2;
    }

    public final double getDouble(String str, double d) {
        Double d2;
        Object obj = get((Object) str);
        if (obj instanceof Double) {
            d2 = (Double) obj;
        } else {
            d2 = null;
        }
        if (d2 != null) {
            return d2.doubleValue();
        }
        return d;
    }

    public final double[] getDoubleArray(String str, double[] dArr) {
        double[] dArr2;
        Intrinsics.checkNotNullParameter(dArr, IndexProtocol.CONFIG_DFT_VAL);
        Object obj = get((Object) str);
        if (obj instanceof double[]) {
            dArr2 = (double[]) obj;
        } else {
            dArr2 = null;
        }
        if (dArr2 == null) {
            return dArr;
        }
        return dArr2;
    }

    public /* bridge */ Set<Map.Entry<String, Object>> getEntries() {
        return super.entrySet();
    }

    public final float getFloat(String str, float f) {
        Float f2;
        Object obj = get((Object) str);
        if (obj instanceof Float) {
            f2 = (Float) obj;
        } else {
            f2 = null;
        }
        if (f2 != null) {
            return f2.floatValue();
        }
        return f;
    }

    public final float[] getFloatArray(String str, float[] fArr) {
        float[] fArr2;
        Intrinsics.checkNotNullParameter(fArr, IndexProtocol.CONFIG_DFT_VAL);
        Object obj = get((Object) str);
        if (obj instanceof float[]) {
            fArr2 = (float[]) obj;
        } else {
            fArr2 = null;
        }
        if (fArr2 == null) {
            return fArr;
        }
        return fArr2;
    }

    public final int getInt(String str, int i) {
        Integer num;
        Object obj = get((Object) str);
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return i;
    }

    public final int[] getIntArray(String str, int[] iArr) {
        int[] iArr2;
        Intrinsics.checkNotNullParameter(iArr, IndexProtocol.CONFIG_DFT_VAL);
        Object obj = get((Object) str);
        if (obj instanceof int[]) {
            iArr2 = (int[]) obj;
        } else {
            iArr2 = null;
        }
        if (iArr2 == null) {
            return iArr;
        }
        return iArr2;
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public final long getLong(String str, long j) {
        Long l;
        Object obj = get((Object) str);
        if (obj instanceof Long) {
            l = (Long) obj;
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return j;
    }

    public final long[] getLongArray(String str, long[] jArr) {
        long[] jArr2;
        Intrinsics.checkNotNullParameter(jArr, IndexProtocol.CONFIG_DFT_VAL);
        Object obj = get((Object) str);
        if (obj instanceof long[]) {
            jArr2 = (long[]) obj;
        } else {
            jArr2 = null;
        }
        if (jArr2 == null) {
            return jArr;
        }
        return jArr2;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, obj2);
    }

    public final short getShort(String str, short s) {
        Short sh;
        Object obj = get((Object) str);
        if (obj instanceof Short) {
            sh = (Short) obj;
        } else {
            sh = null;
        }
        if (sh != null) {
            return sh.shortValue();
        }
        return s;
    }

    public final short[] getShortArray(String str, short[] sArr) {
        short[] sArr2;
        Intrinsics.checkNotNullParameter(sArr, IndexProtocol.CONFIG_DFT_VAL);
        Object obj = get((Object) str);
        if (obj instanceof short[]) {
            sArr2 = (short[]) obj;
        } else {
            sArr2 = null;
        }
        if (sArr2 == null) {
            return sArr;
        }
        return sArr2;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public final String getString(String str, String str2) {
        String str3;
        Object obj = get((Object) str);
        if (obj instanceof String) {
            str3 = (String) obj;
        } else {
            str3 = null;
        }
        if (str3 == null) {
            return str2;
        }
        return str3;
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    public final void putBoolean(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "key");
        put(str, Boolean.valueOf(z));
    }

    public final void putBooleanArray(String str, boolean[] zArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(zArr, "value");
        put(str, zArr);
    }

    public final void putCharSequence(String str, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(charSequence, "value");
        put(str, charSequence);
    }

    public final void putDouble(String str, double d) {
        Intrinsics.checkNotNullParameter(str, "key");
        put(str, Double.valueOf(d));
    }

    public final void putDoubleArray(String str, double[] dArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(dArr, "value");
        put(str, dArr);
    }

    public final void putFloat(String str, float f) {
        Intrinsics.checkNotNullParameter(str, "key");
        put(str, Float.valueOf(f));
    }

    public final void putFloatArray(String str, float[] fArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fArr, "value");
        put(str, fArr);
    }

    public final void putInt(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "key");
        put(str, Integer.valueOf(i));
    }

    public final void putIntArray(String str, int[] iArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(iArr, "value");
        put(str, iArr);
    }

    public final void putLong(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "key");
        put(str, Long.valueOf(j));
    }

    public final void putLongArray(String str, long[] jArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(jArr, "value");
        put(str, jArr);
    }

    public final void putShort(String str, short s) {
        Intrinsics.checkNotNullParameter(str, "key");
        put(str, Short.valueOf(s));
    }

    public final void putShortArray(String str, short[] sArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(sArr, "value");
        put(str, sArr);
    }

    public final void putString(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        put(str, str2);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public ConcurrentExtraMap(int i) {
        super(i);
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ Object get(String str) {
        return super.get((Object) str);
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, (String) obj);
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    public ConcurrentExtraMap() {
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && obj2 != null) {
            return remove((String) obj, obj2);
        }
        return false;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentExtraMap(Map<? extends String, ? extends Object> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "m");
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }
}
