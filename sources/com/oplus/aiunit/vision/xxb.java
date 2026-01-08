package com.oplus.aiunit.vision;

import android.content.Context;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;

/* compiled from: LocaleUtils.kt */
/* loaded from: classes9.dex */
public final class xxb {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f12312a = Pattern.compile("[一-龥]");
    public static final ArrayList<yxb> b = CollectionsKt.arrayListOf(new yxb(new Pair(101010100, 101011700), "北京市", "北京市"), new yxb(new Pair(101020100, 101021700), "上海市", "上海市"), new yxb(new Pair(101030100, 101031700), "天津市", "天津市"), new yxb(new Pair(101040100, 101044100), "重庆市", "重庆市"), new yxb(new Pair(101050101, 101050119), "黑龙江省", "哈尔滨市"), new yxb(new Pair(101060101, 101060111), "吉林省", "长春市"), new yxb(new Pair(101070101, 101070114), "辽宁省", "沈阳市"), new yxb(new Pair(101080101, 101080110), "内蒙古自治区", "呼和浩特市"), new yxb(new Pair(101090101, 101090123), "河北省", "石家庄市"), new yxb(new Pair(101100101, 101100111), "山西省", "太原市"), new yxb(new Pair(101110101, 101110114), "陕西省", "西安市"), new yxb(new Pair(101120101, 101120111), "山东省", "济南市"), new yxb(new Pair(101130101, 101130113), "新疆维吾尔自治区", "乌鲁木齐市"), new yxb(new Pair(101140101, 101140109), "西藏自治区", "拉萨市"), new yxb(new Pair(101150101, 101150108), "青海省", "西宁市"), new yxb(new Pair(101160101, 101160109), "甘肃省", "兰州市"), new yxb(new Pair(101170101, 101170107), "宁夏回族自治区", "银川市"), new yxb(new Pair(101180101, 101180113), "河南省", "郑州市"), new yxb(new Pair(101190101, 101190113), "江苏省", "南京市"), new yxb(new Pair(101200101, 101200114), "湖北省", "武汉市"), new yxb(new Pair(101210101, 101210115), "浙江省", "杭州市"), new yxb(new Pair(101220101, 101220110), "安徽省", "合肥市"), new yxb(new Pair(101230101, 101230114), "福建省", "福州市"), new yxb(new Pair(101240101, 101240110), "江西省", "南昌市"), new yxb(new Pair(101250101, 101250111), "湖南省", "长沙市"), new yxb(new Pair(101260101, 101260112), "贵州省", "贵阳市"), new yxb(new Pair(101270101, 101270121), "四川省", "成都市"), new yxb(new Pair(101280101, 101280112), "广东省", "广州市"), new yxb(new Pair(101280601, 101280610), "广东省", "深圳市"), new yxb(new Pair(101290101, 101290116), "云南省", "昆明市"), new yxb(new Pair(101300101, 101300113), "广西壮族自治区", "南宁市"), new yxb(new Pair(101310101, 101310105), "海南省", "海口市"), new yxb(new Pair(101320101, 101320120), "香港特别行政区", "香港特别行政区"), new yxb(new Pair(101330101, 101330111), "澳门特别行政区", "***"), new yxb(new Pair(101340101, 101340139), "台湾省", "高雄市"));

    static {
        CollectionsKt.arrayListOf(new mw4());
    }

    @JvmStatic
    public static final Locale a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
        return locale;
    }

    @JvmStatic
    public static final String b(Integer num) {
        Intrinsics.checkNotNullParameter(num, "number");
        String format = NumberFormat.getNumberInstance().format(num);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @JvmStatic
    public static final String c(Number number) {
        Intrinsics.checkNotNullParameter(number, "number");
        String format = NumberFormat.getPercentInstance().format(number);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @JvmStatic
    public static final boolean d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String languageTag = a(context).toLanguageTag();
        Intrinsics.checkNotNull(languageTag);
        if ((StringsKt__StringsKt.contains$default(languageTag, "zh-Hans", false, 2, (Object) null)) || (StringsKt__StringsJVMKt.equals(languageTag, "zh-CN", true))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale a2 = a(context);
        String language = a2.getLanguage();
        String country = a2.getCountry();
        return StringsKt__StringsJVMKt.equals("zh-TW", language + Soundex.SILENT_MARKER + country, true);
    }

    @JvmStatic
    public static final boolean f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (j(context) || k(context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale a2 = a(context);
        String language = a2.getLanguage();
        String country = a2.getCountry();
        return StringsKt__StringsJVMKt.equals("en-US", language + Soundex.SILENT_MARKER + country, true);
    }

    @JvmStatic
    public static final boolean h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return StringsKt__StringsJVMKt.equals(a(context).getLanguage(), "en", true);
    }

    @JvmStatic
    public static final boolean i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String locale = a(context).toString();
        Intrinsics.checkNotNullExpressionValue(locale, "toString(...)");
        return StringsKt.startsWith(locale, "in", true);
    }

    @JvmStatic
    public static final boolean j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String languageTag = a(context).toLanguageTag();
        Intrinsics.checkNotNull(languageTag);
        if ((StringsKt__StringsKt.contains$default(languageTag, "zh-Hans", false, 2, (Object) null)) || (StringsKt__StringsJVMKt.equals(languageTag, "zh-CN", true)) || (StringsKt__StringsJVMKt.equals(languageTag, "zh-SG", true)) || (StringsKt__StringsJVMKt.equals(languageTag, "zh-MY", true))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String languageTag = a(context).toLanguageTag();
        Intrinsics.checkNotNull(languageTag);
        if ((StringsKt__StringsKt.contains$default(languageTag, "zh-Hant", false, 2, (Object) null)) || (StringsKt__StringsJVMKt.equals(languageTag, "zh-HK", true)) || (StringsKt__StringsJVMKt.equals(languageTag, "zh-TW", true)) || (StringsKt__StringsJVMKt.equals(languageTag, "zh-MO", true))) {
            return true;
        }
        return false;
    }
}
