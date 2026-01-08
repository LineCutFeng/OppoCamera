package com.oplus.dmp.sdk.index;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public class Document<T> {
    private final Map<String, Object> mFields;

    public Document() {
        this(null, 0);
    }

    public Document<T> add(String str, byte b) {
        this.mFields.put(str, Byte.valueOf(b));
        return this;
    }

    public Document<T> addFields(Map<String, Object> map) {
        this.mFields.putAll(map);
        return this;
    }

    public boolean getBoolean(String str) {
        Object obj = this.mFields.get(str);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        throw new IndexException("Document data type is wrong");
    }

    public byte getByte(String str) {
        Object obj = this.mFields.get(str);
        if (obj instanceof Byte) {
            return ((Byte) obj).byteValue();
        }
        throw new IndexException("Document data type is wrong");
    }

    public byte[] getBytes(String str) {
        Object obj = this.mFields.get(str);
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IndexException("Document data type is wrong");
    }

    public long getChecksum() {
        return ((Long) this.mFields.get("checksum")).longValue();
    }

    public double getDouble(String str) {
        Object obj = this.mFields.get(str);
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        throw new IndexException("Document data type is wrong");
    }

    public Set<String> getFieldNames() {
        return this.mFields.keySet();
    }

    @NonNull
    public Set<Map.Entry<String, Object>> getFieldsEntrySet() {
        return this.mFields.entrySet();
    }

    public float getFloat(String str) {
        Object obj = this.mFields.get(str);
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        throw new IndexException("Document data type is wrong");
    }

    public T getIdentification() {
        return (T) this.mFields.get("identification");
    }

    public int getInt(String str) {
        Object obj = this.mFields.get(str);
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        throw new IndexException("Document data type is wrong");
    }

    public long getLong(String str) {
        Object obj = this.mFields.get(str);
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        throw new IndexException("Document data type is wrong");
    }

    public Object getObject(String str) {
        return this.mFields.get(str);
    }

    public short getShort(String str) {
        Object obj = this.mFields.get(str);
        if (obj instanceof Short) {
            return ((Short) obj).shortValue();
        }
        throw new IndexException("Document data type is wrong");
    }

    public String getString(String str) {
        Object obj = this.mFields.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new IndexException("Document data type is wrong");
    }

    public void setChecksum(long j) {
        this.mFields.put("checksum", Long.valueOf(j));
    }

    public void setIdentification(T t) {
        this.mFields.put("identification", t);
    }

    @NonNull
    public String toString() {
        return "Document" + this.mFields;
    }

    public Document(T t) {
        this(t, 0);
    }

    public Document<T> add(String str, short s) {
        this.mFields.put(str, Short.valueOf(s));
        return this;
    }

    public Document(T t, long j) {
        HashMap hashMap = new HashMap();
        this.mFields = hashMap;
        hashMap.put("identification", t);
        hashMap.put("checksum", Long.valueOf(j));
    }

    public Document<T> add(String str, int i) {
        this.mFields.put(str, Integer.valueOf(i));
        return this;
    }

    public Document<T> add(String str, long j) {
        this.mFields.put(str, Long.valueOf(j));
        return this;
    }

    public Document<T> add(String str, float f) {
        this.mFields.put(str, Float.valueOf(f));
        return this;
    }

    public boolean getBoolean(String str, boolean z) {
        try {
            return getBoolean(str);
        } catch (IndexException unused) {
            return z;
        }
    }

    public byte getByte(String str, byte b) {
        try {
            return getByte(str);
        } catch (IndexException unused) {
            return b;
        }
    }

    public byte[] getBytes(String str, byte[] bArr) {
        try {
            return getBytes(str);
        } catch (IndexException unused) {
            return bArr;
        }
    }

    public double getDouble(String str, double d) {
        try {
            return getDouble(str);
        } catch (IndexException unused) {
            return d;
        }
    }

    public float getFloat(String str, float f) {
        try {
            return getFloat(str);
        } catch (IndexException unused) {
            return f;
        }
    }

    public int getInt(String str, int i) {
        try {
            return getInt(str);
        } catch (IndexException unused) {
            return i;
        }
    }

    public long getLong(String str, long j) {
        try {
            return getLong(str);
        } catch (IndexException unused) {
            return j;
        }
    }

    public short getShort(String str, short s) {
        try {
            return getShort(str);
        } catch (IndexException unused) {
            return s;
        }
    }

    public String getString(String str, String str2) {
        try {
            return getString(str);
        } catch (IndexException unused) {
            return str2;
        }
    }

    public Document<T> add(String str, double d) {
        this.mFields.put(str, Double.valueOf(d));
        return this;
    }

    public Document<T> add(String str, boolean z) {
        this.mFields.put(str, Boolean.valueOf(z));
        return this;
    }

    public Document<T> add(String str, String str2) {
        this.mFields.put(str, str2);
        return this;
    }

    public Document<T> add(String str, byte[] bArr) {
        this.mFields.put(str, bArr);
        return this;
    }

    public Document<T> add(String str, Object obj) {
        this.mFields.put(str, obj);
        return this;
    }
}
