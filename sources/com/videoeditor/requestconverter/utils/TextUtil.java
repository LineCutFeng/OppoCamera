package com.videoeditor.requestconverter.utils;

import android.graphics.Paint;
import android.text.InputFilter;
import android.text.Spanned;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class TextUtil {
    public static final long ONE_DAY = 86400000;
    public static final long ONE_HOUR = 3600000;
    public static final long ONE_MINUTE = 60000;

    public static void addInputFilter(EditText editText, InputFilter inputFilter) {
        int i;
        InputFilter[] inputFilterArr;
        InputFilter[] filters = editText.getFilters();
        if (filters == null) {
            inputFilterArr = new InputFilter[1];
            i = 0;
        } else {
            int length = filters.length;
            i = length;
            inputFilterArr = new InputFilter[length + 1];
        }
        System.arraycopy(filters, 0, inputFilterArr, 0, i);
        inputFilterArr[i] = inputFilter;
        editText.setFilters(inputFilterArr);
    }

    public static void addSearchInputFilter(EditText editText, final Toast toast) {
        addInputFilter(editText, new InputFilter() { // from class: com.videoeditor.requestconverter.utils.TextUtil.1
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                if (Pattern.compile("[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@#￥%……&*（）——+|{}【】‘；：”“’。，、？]").matcher(charSequence).find()) {
                    Toast toast2 = toast;
                    if (toast2 != null) {
                        toast2.show();
                    }
                    if (spanned != null) {
                        return spanned.subSequence(i3, i4);
                    }
                }
                return charSequence;
            }
        });
    }

    public static long cleatHour(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis((j / ONE_HOUR) * ONE_HOUR);
        instance.set(11, 0);
        return instance.getTimeInMillis();
    }

    public static boolean isEmpty(@Nullable CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean isNumerical(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                Integer.valueOf(str.trim());
                return true;
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    public static ArrayList<String> split(String str, int i, float f) {
        Paint paint = new Paint();
        paint.setTextSize(f);
        return split(str, i, i, paint);
    }

    public static ArrayList<String> splitText(String str, float f, float f2) {
        float[] fArr = new float[1];
        Paint paint = new Paint();
        paint.setTextSize(f);
        paint.getTextWidths(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, fArr);
        if (fArr[0] <= f2) {
            String[] split = str.split("\n");
            ArrayList<String> arrayList = new ArrayList<>();
            for (String str2 : split) {
                arrayList.addAll(splitTextBySpace(str2, f, f2));
            }
            return arrayList;
        }
        throw new IllegalArgumentException("textSize > maxTextWidth, textSize is " + f + " but maxTextWidth is " + f2);
    }

    public static ArrayList<String> splitTextBySpace(String str, float f, float f2) {
        ArrayList<String> arrayList = new ArrayList<>();
        Paint paint = new Paint();
        paint.setTextSize(f);
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (i < str.length()) {
            int i3 = i2 + 1;
            int indexOf = str.indexOf(32, i3);
            if (indexOf != -1) {
                String substring = str.substring(i, indexOf);
                if (paint.measureText(substring) < f2) {
                    z = true;
                    i2 = indexOf;
                } else if (z) {
                    arrayList.add(str.substring(i, i2));
                    z = false;
                    i = i3;
                    i2 = i;
                } else {
                    ArrayList<String> split = split(substring, (int) f2, f);
                    for (int i4 = 0; i4 < split.size(); i4++) {
                        arrayList.add(split.get(i4));
                    }
                    i = indexOf + 1;
                }
            } else if (!z) {
                ArrayList<String> split2 = split(str.substring(i), (int) f2, f);
                for (int i5 = 0; i5 < split2.size(); i5++) {
                    arrayList.add(split2.get(i5));
                }
                i = str.length();
            } else {
                String substring2 = str.substring(i);
                if (paint.measureText(substring2) > f2) {
                    arrayList.add(str.substring(i, i2));
                    i = i3;
                } else {
                    arrayList.add(substring2);
                    i = str.length();
                }
            }
            z = false;
            i2 = i;
        }
        return arrayList;
    }

    public static boolean isEmpty(@Nullable String str) {
        return str == null || str.length() == 0;
    }

    public static ArrayList<String> split(String str, int i, int i2, Paint paint) {
        ArrayList<String> arrayList = new ArrayList<>();
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 < length) {
            char charAt = str.charAt(i3);
            float[] fArr = new float[1];
            paint.getTextWidths(String.valueOf(charAt), fArr);
            if (charAt == '\n') {
                i5++;
                arrayList.add(str.substring(i6, i3));
                i6 = i3 + 1;
            } else {
                i4 += (int) Math.ceil((double) fArr[0]);
                if (i4 > (i5 == 0 ? i : i2)) {
                    i5++;
                    arrayList.add(str.substring(i6, i3));
                    i3--;
                    i6 = i3;
                } else {
                    if (i3 == length - 1) {
                        i5++;
                        arrayList.add(str.substring(i6, length));
                    }
                    i3++;
                }
            }
            i4 = 0;
            i3++;
        }
        return arrayList;
    }
}
