package com.customer.feedback.sdk;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.log.CustomerLogCallback;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.oplus.aiunit.vision.geo;
import com.oplus.aiunit.vision.gfo;
import com.oplus.aiunit.vision.zeo;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.HashMap;

/* loaded from: classes5.dex */
public final class feedbacka {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1358a = false;
    public static String b = "";
    public static boolean c = false;

    /* renamed from: feedbackf  reason: collision with root package name */
    public static Context f1359feedbackf = null;

    /* renamed from: feedbackg  reason: collision with root package name */
    public static String f1360feedbackg = "";
    public static String feedbackh = "";
    public static int feedbacki = 2;
    public static volatile feedbacka feedbackj = null;
    public static String feedbackk = "";
    public static boolean feedbackl = true;
    public static boolean feedbackm = true;
    public static boolean feedbackn = false;
    public static int feedbacko = 0;
    public static String feedbackp = "";
    public static String feedbackq = "";
    public static String feedbackr = "";
    public static Context feedbacks = null;
    public static CustomerLogCallback feedbackt = null;
    public static boolean feedbackv = false;
    public static boolean feedbackw = true;
    public static int feedbackx = -1;
    public static int feedbacky = -1;
    public static boolean feedbackz = false;
    public static feedbacke g;
    public final String feedbacka;
    public SoftReference<feedbackd> feedbackb;
    public SoftReference<feedbackc> feedbackc;
    public int feedbackd = 3;
    public int feedbacke = 2;
    public static final float[] feedbacku = {0.0f, 0.0f, 0.0f};
    public static final HashMap d = new HashMap();
    public static boolean e = false;
    public static FeedbackHelper.RequestMadeCallback f = null;

    /* renamed from: com.customer.feedback.sdk.feedbacka$feedbacka  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class RunnableC0070feedbacka implements Runnable {
        public final /* synthetic */ Context feedbacka;

        public RunnableC0070feedbacka(Context context) {
            this.feedbacka = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = feedbacka.f1359feedbackf;
            LogUtil.d("FeedbackHelper", "set LogPath");
            File file = new File(this.feedbacka.getFilesDir(), Environment.DIRECTORY_DOCUMENTS);
            if (!file.exists()) {
                file.mkdirs();
            }
            String str = file.getPath() + "/Oplus/Feedback/FbLog/" + feedbacka.this.feedbacka;
            zeo zeo = zeo.d;
            synchronized (zeo) {
                if (!TextUtils.isEmpty(str)) {
                    if (!str.endsWith("/")) {
                        zeo.f12967a = str.concat("/");
                    } else {
                        zeo.f12967a = str;
                    }
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface feedbackb<T> {
        void onResult(boolean z, String str, T t);
    }

    /* loaded from: classes5.dex */
    public interface feedbackc {
        void feedbacka(boolean z);
    }

    /* loaded from: classes5.dex */
    public interface feedbackd {
        void returnNetworkStatus(boolean z);
    }

    /* loaded from: classes5.dex */
    public interface feedbacke {
    }

    public feedbacka(Context context) {
        this.feedbacka = "";
        Context feedbacka = feedbacka(context);
        f1359feedbackf = feedbacka;
        this.feedbacka = HeaderInfoHelper.getAppCode(feedbacka);
        feedbackc(f1359feedbackf);
    }

    public static Context feedbacka(Context context) {
        return context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }

    public static feedbacka feedbackb(Context context) {
        if (feedbackj == null) {
            synchronized (feedbacka.class) {
                if (feedbackj == null) {
                    feedbackj = new feedbacka(context);
                }
            }
        }
        return feedbackj;
    }

    public final void feedbackc(Context context) {
        gfo.f4567a.execute(new RunnableC0070feedbacka(context));
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0115  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void feedbacka(android.content.Context r13, java.lang.String r14, com.customer.feedback.sdk.feedbacka.feedbackb r15) {
        /*
        // Method dump skipped, instructions count: 481
        */
        throw new UnsupportedOperationException("Method not decompiled: com.customer.feedback.sdk.feedbacka.feedbacka(android.content.Context, java.lang.String, com.customer.feedback.sdk.feedbacka$feedbackb):void");
    }

    @ColorInt
    public static int feedbackb() {
        float[] fArr = feedbacku;
        return Color.argb(1.0f, fArr[0], fArr[1], fArr[2]);
    }

    public static void feedbackb(Context context, String str, feedbackb<String> feedbackb2) {
        gfo.f4567a.execute(new geo(0, context, str, feedbackb2));
    }

    public static void feedbacka(Context context, boolean z, String str, String str2) {
        if (str == null) {
            str = HeaderInfoHelper.getAppCode(context.getApplicationContext());
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getApplicationContext().getPackageName(), "com.customer.feedback.sdk.activity.FeedbackActivity"));
        intent.setAction("com.customer.feedback.START");
        intent.putExtra("AppCode", str);
        intent.putExtra("redirect_to_feedback", z);
        intent.putExtra("target_page", str2);
        intent.putExtra("intent_app_version", HeaderInfoHelper.getAppVersion(context.getApplicationContext()));
        if (context instanceof Activity) {
            intent.setFlags(536870912);
            LogUtil.d("FeedbackHelper", " setFlag ,context instanceof activity");
        } else {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static String feedbacka() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 33; i++) {
            sb.append((char) ("osswt=((dofs)hwwh)dhj(dofs(o2(q5(".charAt(i) ^ 7));
        }
        return sb.toString();
    }
}
