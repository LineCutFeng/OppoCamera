package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.text.InputFilter;
import android.text.TextUtils;
import android.widget.EditText;
import androidx.webkit.ProxyConfig;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.tblplayer.Constants;
import java.io.File;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.apache.commons.io.FilenameUtils;

/* compiled from: TextUtil.java */
/* loaded from: classes9.dex */
public final class jyl {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f6094a = Pattern.compile("⭕|⭐|[☀-⟿]|[^\u0000-￿]|[🀀-🏿]|[🐀-🟿]|[🤐-🤠]");
    public static final Pattern b = Pattern.compile("[\\\\/*:?<>|\"]");
    public static final Pattern c = Pattern.compile("[!#$%&()*?@[\\\\]^`{}~<>=]");

    public static void a(EditText editText, InputFilter inputFilter) {
        InputFilter[] inputFilterArr;
        InputFilter[] filters = editText.getFilters();
        int i = 0;
        if (filters == null) {
            inputFilterArr = new InputFilter[1];
        } else {
            int length = filters.length;
            InputFilter[] inputFilterArr2 = new InputFilter[length + 1];
            System.arraycopy(filters, 0, inputFilterArr2, 0, length);
            i = length;
            inputFilterArr = inputFilterArr2;
        }
        inputFilterArr[i] = inputFilter;
        editText.setFilters(inputFilterArr);
    }

    public static boolean b(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return false;
        }
        return f6094a.matcher(charSequence).find();
    }

    public static String c(String str) {
        if (ps7.h()) {
            return str;
        }
        char decimalSeparator = new DecimalFormatSymbols(xxb.a(zt4.f13129a)).getDecimalSeparator();
        if (decimalSeparator == '.') {
            return str.replace(FileHighlighter.PARAMS_DIVIDER, decimalSeparator);
        }
        if (decimalSeparator == ',') {
            return str.replace(FilenameUtils.EXTENSION_SEPARATOR, decimalSeparator);
        }
        return str;
    }

    public static String d(String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArr = {"\\", "$", "(", ")", ProxyConfig.MATCH_ALL_SCHEMES, "+", ".", "[", "]", Constants.STRING_VALUE_UNSET, "^", "{", "}", "|"};
            for (int i = 0; i < 14; i++) {
                String str2 = strArr[i];
                if (str.contains(str2)) {
                    str = str.replace(str2, "\\" + str2);
                }
            }
        }
        return str;
    }

    public static String e(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            return str.substring(str.lastIndexOf(File.separator) + 1);
        } catch (Exception e) {
            kg8.n("TextUtil", "getPathSuffix error, path = " + str + "exception: " + e);
            return null;
        }
    }

    public static String f(Context context, int i) {
        try {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(new Locale("zh"));
            return context.createConfigurationContext(configuration).getResources().getString(i);
        } catch (Exception e) {
            kg8.l("TextUtil", 3, "getStringForLocal, fail:", e);
            return "";
        }
    }

    public static boolean g(Character ch) {
        if (ch == null) {
            return false;
        }
        if (ch.charValue() == "\"".charAt(0) || ch.charValue() == "“".charAt(0) || ch.charValue() == "”".charAt(0)) {
            return true;
        }
        return false;
    }

    public static String h(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            for (String str2 : (List) Arrays.stream(str.split("\\\\u")).filter(new gqj(1)).collect(Collectors.toList())) {
                sb.append((char) Integer.parseInt(str2, 16));
            }
        } catch (Exception e) {
            kg8.o("TextUtil", "unicodeToString, fail:", e);
        }
        return sb.toString();
    }
}
