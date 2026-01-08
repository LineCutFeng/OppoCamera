package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.List;

/* compiled from: ActivityManagerUtils.java */
/* loaded from: classes9.dex */
public final class tt {

    /* renamed from: a  reason: collision with root package name */
    public static volatile ActivityManager f10497a;

    public static void a() {
        kg8.K("ActivityManagerUtils", "forceStopGallery", null);
        try {
            Process.killProcess(Process.myPid());
            System.exit(0);
        } catch (Exception e) {
            mq1.b("forceStopGallery exception:", e, "ActivityManagerUtils", null);
        }
    }

    public static String b(Activity activity) {
        if (activity == null || activity.getIntent() == null) {
            kg8.n("ActivityManagerUtils", "getCallPackage--activity or intent is null");
            return null;
        }
        Uri referrer = activity.getReferrer();
        if (referrer != null) {
            return referrer.getAuthority();
        }
        return null;
    }

    public static ActivityManager.MemoryInfo c() {
        if (f10497a == null) {
            synchronized (ActivityManager.class) {
                if (f10497a == null) {
                    f10497a = (ActivityManager) zt4.f13129a.getSystemService("activity");
                }
            }
        }
        ActivityManager activityManager = f10497a;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    public static String d(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Field declaredField = Class.forName("android.app.Activity").getDeclaredField("mReferrer");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                return (String) declaredField.get(activity);
            }
        } catch (Exception unused) {
            kg8.n("ActivityManagerUtils", "reflectGetReferrer error");
        }
        return null;
    }

    public static void e(Context context) {
        ActivityManager.RecentTaskInfo taskInfo;
        ComponentName componentName;
        if (context == null) {
            kg8.G(3, "ActivityManagerUtils", "[setExcludeFromRecent] Context is null");
            return;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
            String name = context.getClass().getName();
            for (ActivityManager.AppTask appTask : appTasks) {
                if (!(appTask == null || (taskInfo = appTask.getTaskInfo()) == null || (componentName = taskInfo.topActivity) == null || !TextUtils.equals(componentName.getClassName(), name))) {
                    appTask.setExcludeFromRecents(true);
                    return;
                }
            }
        }
    }
}
