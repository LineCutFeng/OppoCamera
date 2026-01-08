package com.oplus.aiunit.vision;

import android.app.SearchableInfo;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.regex.Pattern;

/* compiled from: SearchCommonUtils.java */
/* loaded from: classes8.dex */
public final class xij {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f12138a = Pattern.compile("((地(区|區))$|(地(区|區))\\s+)|(省$|省\\s+)|(市$|市\\s+)|((区|區)$|(区|區)\\s+)|(自治州$|自治州\\s+)|((自治(区|區))$|(自治(区|區))\\s+)|((特别行政(区|區))$|(特别行政(区|區))\\s+)");
    public static final Pattern b = Pattern.compile("(^\\d{4}年$)|(^\\d{1,2}月$)|(^(一|二|三|四|五|六|七|八|九|十|十一|十二)月$)|(^\\d{1,2}(日|号|號)$)|(^(一|二|三|四|五|六|七|八|九|十){1,3}(日|号|號)$)|(^\\d{4}年\\d{1,2}月$)|(^\\d{1,2}月\\d{1,2}(日|号|號)$)|(^\\d{4}年\\d{1,2}月\\d{1,2}(日|号|號)$)");
    public static final Pattern c = Pattern.compile("(^năm\\d{4}$)|(^tháng\\d{1,2}$)|(^ngày\\d{1,2}$)|(^ngày\\d{1,2}tháng\\d{1,2}năm\\d{4}$)");
    public static final Pattern d = Pattern.compile("(^\\d{4}年\\d{1,2}月\\d{1,2}日$)");
    public static final String[] e = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    public static String f;

    public static String a(int i, int i2) {
        int i3 = i2 - 1;
        if (i3 < 0) {
            return null;
        }
        String[] strArr = e;
        if (i2 > strArr.length) {
            return null;
        }
        if (xxb.f(zt4.f13129a)) {
            return String.format("%1$s年%2$s月", String.valueOf(i), String.valueOf(i2));
        }
        return strArr[i3] + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + i;
    }

    public static Cursor b(Context context, SearchableInfo searchableInfo, String str) {
        String[] strArr = null;
        if (searchableInfo == null) {
            kg8.I("SearchCommonUtils", "getSuggestions, searchableInfo is null, return null");
            return null;
        }
        String suggestAuthority = searchableInfo.getSuggestAuthority();
        if (suggestAuthority == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        return context.getContentResolver().query(fragment.build(), null, suggestSelection, strArr, null);
    }

    public static Bitmap c(Bitmap bitmap, int i) {
        if (i == 0 || i % 360 == 0) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postRotate((float) i);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        bitmap.recycle();
        return createBitmap;
    }
}
