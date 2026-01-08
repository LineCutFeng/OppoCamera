package com.oplus.dmp.sdk.common.utils;

import android.database.Cursor;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.index.config.DataType;
import com.oplus.dmp.sdk.search.SearchProtocol;

/* loaded from: classes5.dex */
public class CursorUtils {
    private static final String TAG = "CursorUtils";

    /* renamed from: com.oplus.dmp.sdk.common.utils.CursorUtils$1  reason: invalid class name */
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
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_BOOL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_SHORT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_INT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$oplus$dmp$sdk$index$config$DataType[DataType.DATA_TYPE_LONG.ordinal()] = 7;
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

    public static int[] getHitTermIds(Cursor cursor, int i) {
        byte[] blob = cursor.getBlob(i);
        if (blob != null) {
            return ByteUtils.toIntArray(blob);
        }
        Logger.e(TAG, "get hitTerms failed,please check you have put hitTerms field in search request columns", new Object[0]);
        return null;
    }

    public static int getHitTermsFieldIndex(Cursor cursor) {
        return cursor.getColumnIndex(SearchProtocol.HIT_TERMS_FIELD_NAME);
    }

    public static Object getValue(Cursor cursor, DataType dataType, int i) {
        if (cursor == null || dataType == null || i < 0 || i >= cursor.getColumnCount()) {
            return null;
        }
        boolean z = false;
        switch (AnonymousClass1.$SwitchMap$com$oplus$dmp$sdk$index$config$DataType[dataType.ordinal()]) {
            case 1:
            case 2:
                return cursor.getString(i);
            case 3:
                if (cursor.getShort(i) != 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                return Byte.valueOf((byte) cursor.getShort(i));
            case 5:
                return Short.valueOf(cursor.getShort(i));
            case 6:
                return Integer.valueOf(cursor.getInt(i));
            case 7:
                return Long.valueOf(cursor.getLong(i));
            case 8:
                return Float.valueOf(cursor.getFloat(i));
            case 9:
                return Double.valueOf(cursor.getDouble(i));
            case 10:
                return cursor.getBlob(i);
            default:
                Logger.e(TAG, "getValue with unsupported type:" + dataType, new Object[0]);
                return null;
        }
    }
}
