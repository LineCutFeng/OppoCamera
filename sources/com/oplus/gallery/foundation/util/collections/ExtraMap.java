package com.oplus.gallery.foundation.util.collections;

import android.os.Parcelable;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.oplus.aiunit.vision.a3b;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExtraMap.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004B\u0019\b\u0016\u0012\u0006\u00101\u001a\u00020\u000f\u0012\u0006\u00102\u001a\u00020\u0017¢\u0006\u0004\b3\u00104B\u0011\b\u0016\u0012\u0006\u00101\u001a\u00020\u000f¢\u0006\u0004\b3\u00105B\t\b\u0016¢\u0006\u0004\b3\u00106B!\b\u0016\u0012\u0016\u00108\u001a\u0012\u0012\u0006\b\u0001\u0012\u00020\u0002\u0012\u0006\b\u0001\u0012\u00020\u000307¢\u0006\u0004\b3\u00109J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\tJ\u0018\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000bJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\rJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000fJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0011J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0013J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0015J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0017J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0019J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001bJ\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001dJ\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002J\u0018\u0010!\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020 J\u001a\u0010#\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\"\u001a\u00020\u0006J\u0018\u0010$\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\tJ\u001a\u0010%\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\"\u001a\u00020\u000bJ\u0018\u0010&\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\rJ\u001a\u0010'\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\"\u001a\u00020\u000fJ\u0018\u0010(\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\u0011J\u001a\u0010)\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\"\u001a\u00020\u0013J\u0018\u0010*\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\u0015J\u001a\u0010+\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\"\u001a\u00020\u0017J\u0018\u0010,\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\u0019J\u001a\u0010-\u001a\u00020\u001b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\"\u001a\u00020\u001bJ\u0018\u0010.\u001a\u00020\u001d2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\u001dJ\u001a\u0010/\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\"\u001a\u00020\u0002J\u001e\u00100\u001a\u0004\u0018\u00010 2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 ¨\u0006:"}, d2 = {"Lcom/oplus/gallery/foundation/util/collections/ExtraMap;", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "key", "", "value", "putBoolean", "", "putBooleanArray", "", "putShort", "", "putShortArray", "", "putInt", "Lcom/oplus/aiunit/vision/a3b;", "putIntArray", "", "putLong", "", "putLongArray", "", "putFloat", "", "putFloatArray", "", "putDouble", "", "putDoubleArray", "putString", "Landroid/os/Parcelable;", "putParcelable", IndexProtocol.CONFIG_DFT_VAL, CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, "getBooleanArray", "getShort", "getShortArray", CloudAcrossProcDataProvider.METHOD_GET_INT, "getIntArray", CloudAcrossProcDataProvider.METHOD_GET_LONG, "getLongArray", "getFloat", "getFloatArray", "getDouble", "getDoubleArray", CloudAcrossProcDataProvider.METHOD_GET_STRING, "getParcelable", "initialCapacity", "loadFactor", "<init>", "(IF)V", "(I)V", "()V", "", "m", "(Ljava/util/Map;)V", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ExtraMap extends HashMap<String, Object> {
    public ExtraMap(int i, float f) {
        super(i, f);
    }

    public static /* synthetic */ boolean getBoolean$default(ExtraMap extraMap, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return extraMap.getBoolean(str, z);
    }

    public static /* synthetic */ double getDouble$default(ExtraMap extraMap, String str, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = 0.0d;
        }
        return extraMap.getDouble(str, d);
    }

    public static /* synthetic */ float getFloat$default(ExtraMap extraMap, String str, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return extraMap.getFloat(str, f);
    }

    public static /* synthetic */ int getInt$default(ExtraMap extraMap, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return extraMap.getInt(str, i);
    }

    public static /* synthetic */ long getLong$default(ExtraMap extraMap, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return extraMap.getLong(str, j);
    }

    public static /* synthetic */ Parcelable getParcelable$default(ExtraMap extraMap, String str, Parcelable parcelable, int i, Object obj) {
        if ((i & 2) != 0) {
            parcelable = null;
        }
        return extraMap.getParcelable(str, parcelable);
    }

    public static /* synthetic */ short getShort$default(ExtraMap extraMap, String str, short s, int i, Object obj) {
        if ((i & 2) != 0) {
            s = 0;
        }
        return extraMap.getShort(str, s);
    }

    public static /* synthetic */ String getString$default(ExtraMap extraMap, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return extraMap.getString(str, str2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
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

    public final a3b getIntArray(String str, a3b a3b) {
        a3b a3b2;
        Intrinsics.checkNotNullParameter(a3b, IndexProtocol.CONFIG_DFT_VAL);
        Object obj = get((Object) str);
        if (obj instanceof a3b) {
            a3b2 = (a3b) obj;
        } else {
            a3b2 = null;
        }
        if (a3b2 == null) {
            return a3b;
        }
        return a3b2;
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

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, obj2);
    }

    public final Parcelable getParcelable(String str, Parcelable parcelable) {
        Parcelable parcelable2;
        Object obj = get((Object) str);
        if (obj instanceof Parcelable) {
            parcelable2 = (Parcelable) obj;
        } else {
            parcelable2 = null;
        }
        if (parcelable2 == null) {
            return parcelable;
        }
        return parcelable2;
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
        Intrinsics.checkNotNullParameter(str2, IndexProtocol.CONFIG_DFT_VAL);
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

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    public final Object putBoolean(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "key");
        return put(str, Boolean.valueOf(z));
    }

    public final Object putBooleanArray(String str, boolean[] zArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(zArr, "value");
        return put(str, zArr);
    }

    public final Object putDouble(String str, double d) {
        Intrinsics.checkNotNullParameter(str, "key");
        return put(str, Double.valueOf(d));
    }

    public final Object putDoubleArray(String str, double[] dArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(dArr, "value");
        return put(str, dArr);
    }

    public final Object putFloat(String str, float f) {
        Intrinsics.checkNotNullParameter(str, "key");
        return put(str, Float.valueOf(f));
    }

    public final Object putFloatArray(String str, float[] fArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fArr, "value");
        return put(str, fArr);
    }

    public final Object putInt(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "key");
        return put(str, Integer.valueOf(i));
    }

    public final Object putIntArray(String str, a3b a3b) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(a3b, "value");
        return put(str, a3b);
    }

    public final Object putLong(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "key");
        return put(str, Long.valueOf(j));
    }

    public final Object putLongArray(String str, long[] jArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(jArr, "value");
        return put(str, jArr);
    }

    public final Object putParcelable(String str, Parcelable parcelable) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(parcelable, "value");
        return put(str, parcelable);
    }

    public final Object putShort(String str, short s) {
        Intrinsics.checkNotNullParameter(str, "key");
        return put(str, Short.valueOf(s));
    }

    public final Object putShortArray(String str, short[] sArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(sArr, "value");
        return put(str, sArr);
    }

    public final Object putString(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        return put(str, str2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public ExtraMap(int i) {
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

    public ExtraMap() {
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && obj2 != null) {
            return remove((String) obj, obj2);
        }
        return false;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraMap(Map<? extends String, ? extends Object> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "m");
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }
}
