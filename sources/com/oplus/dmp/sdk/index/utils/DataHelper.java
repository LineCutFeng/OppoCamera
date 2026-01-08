package com.oplus.dmp.sdk.index.utils;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.StringUtils;
import com.oplus.dmp.sdk.index.Document;
import com.oplus.dmp.sdk.index.IndexException;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.dmp.sdk.index.config.DataType;
import com.oplus.dmp.sdk.index.config.FieldConfig;
import com.oplus.dmp.sdk.index.config.IndexConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class DataHelper {
    private static final String TAG = "DataHelper";

    /* renamed from: com.oplus.dmp.sdk.index.utils.DataHelper$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$oplus$dmp$sdk$index$config$DataType;

        static {
            int[] iArr = new int[DataType.values().length];
            $SwitchMap$com$oplus$dmp$sdk$index$config$DataType = iArr;
            try {
                iArr[DataType.DATA_TYPE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_ENUM_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_LONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_BYTE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_BOOL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_SHORT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_DOUBLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_BYTES.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static <T> int getDocCountInBatch(@NonNull IndexConfig indexConfig, @NonNull List<Document<T>> list, int i) {
        int i2 = 0;
        int i3 = 0;
        while (i < list.size()) {
            int valuesSize = getValuesSize(list.get(i), indexConfig);
            if (valuesSize <= 1677721) {
                i2 += valuesSize;
                if (i2 > 1677721) {
                    break;
                }
                i3++;
                i++;
            } else {
                throw new IndexException(bic.a("The values size of the Document is too large, size: ", valuesSize));
            }
        }
        Log.d(TAG, "getDocCountInBatch, count: " + i3 + ", valuesSize: " + i2);
        return i3;
    }

    public static int getIdCountInBatch(List<?> list, int i) {
        int i2 = 0;
        int i3 = 0;
        while (i < list.size()) {
            int maximumByteSize = StringUtils.getMaximumByteSize(list.get(i).toString());
            if (maximumByteSize <= 1677721) {
                i2 += maximumByteSize;
                if (i2 > 1677721) {
                    break;
                }
                i3++;
                i++;
            } else {
                throw new IndexException(bic.a("The identification size is too large, size: ", maximumByteSize));
            }
        }
        Log.d(TAG, "getIdCountInBatch, count: " + i3 + ", valuesSize: " + i2);
        return i3;
    }

    private static int getValueSize(DataType dataType, Object obj, String str) {
        switch (AnonymousClass1.$SwitchMap$com$oplus$dmp$sdk$index$config$DataType[dataType.ordinal()]) {
            case 1:
            case 2:
                if (obj instanceof String) {
                    return StringUtils.getMaximumByteSize(obj.toString());
                }
                throw new IndexException(lda.b("Value type is not match the config, name: ", str));
            case 3:
                if (obj instanceof Integer) {
                    return 4;
                }
                throw new IndexException(lda.b("Value type is not match the config, name: ", str));
            case 4:
                if (obj instanceof Long) {
                    return 8;
                }
                throw new IndexException(lda.b("Value type is not match the config, name: ", str));
            case 5:
                if (obj instanceof Byte) {
                    return 1;
                }
                throw new IndexException(lda.b("Value type is not match the config, name: ", str));
            case 6:
                if (obj instanceof Boolean) {
                    return 1;
                }
                throw new IndexException(lda.b("Value type is not match the config, name: ", str));
            case 7:
                if (obj instanceof Short) {
                    return 2;
                }
                throw new IndexException(lda.b("Value type is not match the config, name: ", str));
            case 8:
                if (obj instanceof Float) {
                    return 4;
                }
                throw new IndexException(lda.b("Value type is not match the config, name: ", str));
            case 9:
                if (obj instanceof Double) {
                    return 8;
                }
                throw new IndexException(lda.b("Value type is not match the config, name: ", str));
            case 10:
                if (obj instanceof byte[]) {
                    return ((byte[]) obj).length;
                }
                throw new IndexException(lda.b("Value type is not match the config, name: ", str));
            default:
                throw new IndexException("Unsupported data type: " + dataType + ", name: " + str);
        }
    }

    private static int getValuesSize(Document<?> document, IndexConfig indexConfig) {
        int i = 0;
        for (Map.Entry<String, Object> entry : document.getFieldsEntrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            DataType fieldDataType = indexConfig.getFieldDataType(key);
            FieldConfig fieldConfig = indexConfig.getFieldConfig(key);
            if (fieldDataType == null || fieldConfig == null) {
                throw new IndexException(if3.a("DataType or fieldConfig of ", key, " is null!"));
            } else if (value != null) {
                i += getValueSize(fieldDataType, value, key);
            } else if (fieldConfig.isNullable()) {
                i += 4;
            } else {
                throw new IndexException(if3.a("Value of ", key, " can not be null!"));
            }
        }
        return i;
    }

    private static void putBoolean(Bundle bundle, String str, int i, int i2, boolean z) {
        boolean[] booleanArray = bundle.getBooleanArray(str);
        if (booleanArray == null) {
            booleanArray = new boolean[i];
            bundle.putBooleanArray(str, booleanArray);
        }
        booleanArray[i2] = z;
    }

    private static void putByte(Bundle bundle, String str, int i, int i2, byte b) {
        byte[] byteArray = bundle.getByteArray(str);
        if (byteArray == null) {
            byteArray = new byte[i];
            bundle.putByteArray(str, byteArray);
        }
        byteArray[i2] = b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.os.Bundle */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object[], java.io.Serializable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void putBytes(android.os.Bundle r1, java.lang.String r2, int r3, int r4, byte[] r5) {
        /*
            java.io.Serializable r0 = r1.getSerializable(r2)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            if (r0 != 0) goto L_0x000d
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r1.putSerializable(r2, r0)
        L_0x000d:
            r0[r4] = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.index.utils.DataHelper.putBytes(android.os.Bundle, java.lang.String, int, int, byte[]):void");
    }

    public static <T> Bundle putDocuments(@NonNull IndexConfig indexConfig, @NonNull List<Document<T>> list, int i, int i2) {
        Log.d(TAG, "putDocuments, count: " + i2 + ", offset: " + i);
        Bundle bundle = new Bundle();
        for (int i3 = 0; i3 < i2; i3++) {
            Document<T> document = list.get(i3 + i);
            for (FieldConfig fieldConfig : indexConfig.getFieldConfigs()) {
                String name = fieldConfig.getName();
                if (document.getObject(name) != null) {
                    DataType type = fieldConfig.getType();
                    switch (AnonymousClass1.$SwitchMap$com$oplus$dmp$sdk$index$config$DataType[type.ordinal()]) {
                        case 1:
                        case 2:
                            putString(bundle, name, i2, i3, document.getString(name));
                            break;
                        case 3:
                            putInt(bundle, name, i2, i3, document.getInt(name));
                            break;
                        case 4:
                            putLong(bundle, name, i2, i3, document.getLong(name));
                            break;
                        case 5:
                            putByte(bundle, name, i2, i3, document.getByte(name));
                            break;
                        case 6:
                            putBoolean(bundle, name, i2, i3, document.getBoolean(name));
                            break;
                        case 7:
                            putShort(bundle, name, i2, i3, document.getShort(name));
                            break;
                        case 8:
                            putFloat(bundle, name, i2, i3, document.getFloat(name));
                            break;
                        case 9:
                            putDouble(bundle, name, i2, i3, document.getDouble(name));
                            break;
                        case 10:
                            putBytes(bundle, name, i2, i3, document.getBytes(name));
                            break;
                        default:
                            throw new IndexException("Unsupported data type: " + type + ", name: " + name);
                    }
                } else if (fieldConfig.isNullable()) {
                    putNullPosition(bundle, name, i3);
                } else {
                    throw new IndexException(if3.a("Value of ", name, " can not be null!"));
                }
            }
        }
        return bundle;
    }

    private static void putDouble(Bundle bundle, String str, int i, int i2, double d) {
        double[] doubleArray = bundle.getDoubleArray(str);
        if (doubleArray == null) {
            doubleArray = new double[i];
            bundle.putDoubleArray(str, doubleArray);
        }
        doubleArray[i2] = d;
    }

    private static void putFloat(Bundle bundle, String str, int i, int i2, float f) {
        float[] floatArray = bundle.getFloatArray(str);
        if (floatArray == null) {
            floatArray = new float[i];
            bundle.putFloatArray(str, floatArray);
        }
        floatArray[i2] = f;
    }

    public static Bundle putIdentifications(@NonNull List<?> list, int i, int i2) {
        Log.d(TAG, "putIdentifications, count: " + i2 + ", offset: " + i);
        Bundle bundle = new Bundle();
        for (int i3 = 0; i3 < i2; i3++) {
            putString(bundle, "identification", i2, i3, list.get(i3 + i).toString());
        }
        return bundle;
    }

    private static void putInt(Bundle bundle, String str, int i, int i2, int i3) {
        int[] intArray = bundle.getIntArray(str);
        if (intArray == null) {
            intArray = new int[i];
            bundle.putIntArray(str, intArray);
        }
        intArray[i2] = i3;
    }

    private static void putLong(Bundle bundle, String str, int i, int i2, long j) {
        long[] longArray = bundle.getLongArray(str);
        if (longArray == null) {
            longArray = new long[i];
            bundle.putLongArray(str, longArray);
        }
        longArray[i2] = j;
    }

    private static void putNullPosition(Bundle bundle, String str, int i) {
        String a2 = eq.a(str, IndexProtocol.DOC_NULL_POSITIONS_SUFFIX);
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(a2);
        if (integerArrayList == null) {
            integerArrayList = new ArrayList<>();
            bundle.putIntegerArrayList(a2, integerArrayList);
        }
        integerArrayList.add(Integer.valueOf(i));
        Logger.d(TAG, "putNullPosition key[" + a2 + "], positions: " + integerArrayList, new Object[0]);
    }

    private static void putShort(Bundle bundle, String str, int i, int i2, short s) {
        short[] shortArray = bundle.getShortArray(str);
        if (shortArray == null) {
            shortArray = new short[i];
            bundle.putShortArray(str, shortArray);
        }
        shortArray[i2] = s;
    }

    private static void putString(Bundle bundle, String str, int i, int i2, String str2) {
        String[] stringArray = bundle.getStringArray(str);
        if (stringArray == null) {
            stringArray = new String[i];
            bundle.putStringArray(str, stringArray);
        }
        stringArray[i2] = str2;
    }
}
