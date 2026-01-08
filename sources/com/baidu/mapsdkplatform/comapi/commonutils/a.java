package com.baidu.mapsdkplatform.comapi.commonutils;

import android.text.TextUtils;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.engine.NAEngine;

/* compiled from: BMapSDKLogStatistics.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f897a = true;
    private static boolean b = false;

    /* compiled from: BMapSDKLogStatistics.java */
    /* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0027a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f898a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        public RunnableC0027a(c cVar, String str, String str2) {
            this.f898a = cVar;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NAEngine.a(this.f898a.ordinal(), this.b, this.c);
        }
    }

    /* compiled from: BMapSDKLogStatistics.java */
    /* loaded from: classes.dex */
    public enum b {
        eMonitorConsole(1),
        eMonitorNative(2),
        eMonitorNet(4);
        
        private int e;

        b(int i) {
            this.e = i;
        }

        public int a() {
            return this.e;
        }
    }

    /* compiled from: BMapSDKLogStatistics.java */
    /* loaded from: classes.dex */
    public enum c {
        eNone,
        eMonitorVerbose,
        eMonitorDebug,
        eMonitorInfo,
        eMonitorWarn,
        eMonitorError,
        eMonitorRealTime
    }

    /* compiled from: BMapSDKLogStatistics.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private static final a f901a = new a(null);
    }

    /* compiled from: BMapSDKLogStatistics.java */
    /* loaded from: classes.dex */
    public enum e {
        SDK_MAP,
        Net,
        Engine
    }

    public /* synthetic */ a(RunnableC0027a aVar) {
        this();
    }

    public static a a() {
        return d.f901a;
    }

    private void d() {
        NAEngine.a(new String[]{e.SDK_MAP.name(), e.Engine.name()});
    }

    public void b() {
        boolean isMapLogEnable = OpenLogUtil.isMapLogEnable();
        f897a = isMapLogEnable;
        if (isMapLogEnable && !b) {
            String mapLogFilePath = OpenLogUtil.getMapLogFilePath();
            if (TextUtils.isEmpty(mapLogFilePath)) {
                mapLogFilePath = SysOSUtil.getInstance().getExternalFilesDir();
            }
            NAEngine.a(false);
            NAEngine.a(mapLogFilePath);
            NAEngine.b(b.eMonitorNative.a());
            NAEngine.a(c.eMonitorError.ordinal());
            d();
            NAEngine.a(true);
            b = true;
        }
    }

    public void c() {
        if (f897a && b) {
            b = false;
            f897a = false;
            NAEngine.a(false);
        }
    }

    private a() {
    }

    public void a(String str) {
        a(c.eMonitorRealTime, e.SDK_MAP.name(), str);
    }

    private void a(c cVar, String str, String str2) {
        if (f897a) {
            MapTaskManager.getSingleThreadPool().submit(new RunnableC0027a(cVar, str, str2));
        }
    }
}
