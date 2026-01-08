package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.supertext.core.data.LinkType;
import com.videoeditor.requestconverter.utils.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextReportHelper.kt */
@SourceDebugExtension({"SMAP\nSuperTextReportHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextReportHelper.kt\ncom/oplus/supertext/core/utils/SuperTextReportHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,598:1\n1#2:599\n*E\n"})
/* loaded from: classes5.dex */
public final class gjl {

    /* renamed from: a  reason: collision with root package name */
    public static Context f4611a = null;
    public static String b = "";
    public static long c = 0;
    public static String d = "";
    public static final SimpleDateFormat e = new SimpleDateFormat(TimeUtil.FULL_FORMAT, Locale.getDefault());

    /* compiled from: SuperTextReportHelper.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4612a;

        static {
            int[] iArr = new int[LinkType.values().length];
            try {
                iArr[LinkType.Email.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkType.Web.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LinkType.Phone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4612a = iArr;
        }
    }

    public static void a(Context context, String str, HashMap hashMap) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            c0c.a("SuperTextReportHelper", "[General] " + str + " \n " + hashMap);
            yhe.b(applicationContext, "20148", "2014811", str, hashMap);
        }
    }

    public static void b(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        HashMap hashMap = new HashMap();
        hashMap.put(str, str2);
        a(context, "recognize_text_extract", hashMap);
    }

    public static void c(String str, HashMap hashMap) {
        Context context;
        Context context2 = f4611a;
        if (context2 != null) {
            context = context2.getApplicationContext();
        } else {
            context = null;
        }
        if (context != null) {
            c0c.a("SuperTextReportHelper", "[Ai] " + str + " \n " + hashMap);
            cqe cqe = yhe.f12559a;
            zl4 zl4 = new zl4(context);
            zl4.e = "2014812";
            zl4.a("logTag", "2014812");
            zl4.f = str;
            zl4.a("eventID", str);
            zl4.d(hashMap);
            yhe.c(zl4);
        }
    }

    public static void d(Context context, String str, String str2) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(str, "pure_text")) {
            str3 = "task_do_1";
        } else {
            str3 = "task_do_2";
        }
        if (Intrinsics.areEqual(str, "pure_text")) {
            str4 = "dynamic_text_toolbar_path";
        } else {
            str4 = "dynamic_hyperlink_path";
        }
        String packageName = context.getPackageName();
        String format = e.format(new Date());
        if (TextUtils.isEmpty(b)) {
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            b = uuid;
        }
        String str5 = b;
        String a2 = i3c.a(0, new StringBuilder(), "ms");
        HashMap hashMap = new HashMap();
        hashMap.put("oper_info", str4);
        if (str2 != null) {
            hashMap.put("path_end", str2);
        }
        hashMap.put("text_type", str);
        Intrinsics.checkNotNull(packageName);
        hashMap.put("pack_name", packageName);
        hashMap.put("app_name", "扫一扫");
        Intrinsics.checkNotNull(format);
        hashMap.put("act_time", format);
        hashMap.put("test_id", "");
        if (str5 != null) {
            hashMap.put("session_id", str5);
        }
        hashMap.put("task_dur", a2);
        c(str3, hashMap);
    }

    public static void e(long j, String str, String str2, boolean z) {
        String format = e.format(new Date());
        if (TextUtils.isEmpty(b)) {
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            b = uuid;
        }
        String str3 = b;
        if (str3 == null) {
            str3 = "";
        }
        String a2 = i3c.a(j, new StringBuilder(), "ms");
        HashMap hashMap = new HashMap();
        hashMap.put("path_start", str);
        hashMap.put("path_end", str2);
        hashMap.put("pack_name", "OcrScanner");
        hashMap.put("app_name", "扫一扫");
        if (!TextUtils.isEmpty(str3)) {
            hashMap.put("session_id", str3);
        }
        Intrinsics.checkNotNull(format);
        hashMap.put("act_time", format);
        hashMap.put("test_id", "");
        hashMap.put("path_dur", a2);
        c("path_conver", hashMap);
    }

    public static void f(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -493339875) {
            if (hashCode != -145288364) {
                if (hashCode == 556687918 && str.equals("com.oplus.intent.action.SHARE_FOR_TEXT_SWIPE_VIEW")) {
                    e(c, "e", "f6", false);
                }
            } else if (str.equals("com.oplus.intent.action.COPY_FOR_TEXT_SWIPE_VIEW")) {
                e(c, "e", "f5", false);
            }
        } else if (str.equals("com.oplus.intent.action.SELECT_ALL_FOR_TEXT_SWIPE_VIEW")) {
            e(c, "e", "f7", false);
        }
    }

    public static void g(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "value");
        HashMap hashMap = new HashMap();
        hashMap.put("type", str);
        a(context, "recognize_text_hyperchain", hashMap);
    }
}
