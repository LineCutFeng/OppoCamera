package com.baidu.mapsdkplatform.comapi.a.a;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* compiled from: MapSDKUncaughtExceptionHandler.java */
/* loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    private static int f876a = 10240;
    private static volatile boolean b = false;
    private String c;
    private Thread.UncaughtExceptionHandler d;

    /* compiled from: MapSDKUncaughtExceptionHandler.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final a f877a = new a();
    }

    public static a a() {
        return b.f877a;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (!b) {
            b = true;
            a(th);
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.d;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    private a() {
        this.c = "";
        this.d = Thread.getDefaultUncaughtExceptionHandler();
    }

    public void a(String str) {
        this.c = str;
        if (!(Thread.getDefaultUncaughtExceptionHandler() instanceof a)) {
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    private void a(Throwable th) {
        String str;
        if (th != null) {
            try {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                Throwable cause = th.getCause();
                if (cause != null) {
                    cause.printStackTrace(printWriter);
                }
                printWriter.close();
                String obj = stringWriter.toString();
                if (!obj.isEmpty()) {
                    int length = obj.length();
                    int i = f876a;
                    if (length > i) {
                        obj = obj.substring(0, i);
                    }
                    if (!obj.contains("BDMapSDKException")) {
                        if ((obj.contains("com.baidu.platform") || obj.contains("com.baidu.mapsdkplatform") || obj.contains("com.baidu.baidunavis") || obj.contains("com.baidu.navisdk") || obj.contains("com.baidu.navcore")) && (str = this.c) != null && !str.isEmpty()) {
                            b.c().a(this.c + (System.currentTimeMillis() / 1000) + ".txt", obj);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
