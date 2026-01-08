package com.baidu.platform.comapi.util;

import com.baidu.platform.comapi.util.a.a;
import com.baidu.platform.comapi.util.a.b;
import com.baidu.vi.VIContext;

/* loaded from: classes.dex */
public class SysOSUtil {

    /* renamed from: a  reason: collision with root package name */
    private static SysOSUtil f1162a = new SysOSUtil();
    private b b = null;
    private a c = null;
    private boolean d = false;
    private String e = "";
    private String f = "";
    private String g = "";

    private SysOSUtil() {
    }

    public static SysOSUtil getInstance() {
        return f1162a;
    }

    public String getCompatibleSdcardPath() {
        b bVar = this.b;
        if (bVar != null) {
            return bVar.a();
        }
        return "";
    }

    public float getDensity() {
        a aVar = this.c;
        if (aVar != null) {
            return aVar.a();
        }
        return 1.0f;
    }

    public int getDensityDPI() {
        a aVar = this.c;
        if (aVar != null) {
            return aVar.b();
        }
        return 1;
    }

    public String getExternalFilesDir() {
        b bVar = this.b;
        if (bVar != null) {
            return bVar.b();
        }
        return "";
    }

    public String getGLRenderer() {
        return this.g;
    }

    public String getGLVersion() {
        return this.f;
    }

    public String getNetType() {
        return this.e;
    }

    public String getOutputCache() {
        b bVar = this.b;
        if (bVar != null) {
            return bVar.c();
        }
        return "";
    }

    public String getOutputDirPath() {
        b bVar = this.b;
        if (bVar != null) {
            return bVar.d();
        }
        return "";
    }

    public int getScreenHeight() {
        a aVar = this.c;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    public int getScreenWidth() {
        a aVar = this.c;
        if (aVar != null) {
            return aVar.d();
        }
        return 0;
    }

    public String getSdcardPath() {
        b bVar = this.b;
        if (bVar != null) {
            return bVar.e();
        }
        return "";
    }

    public void init(b bVar, a aVar) {
        if (!this.d) {
            this.b = bVar;
            this.c = aVar;
            if (bVar == null) {
                this.b = new b();
            }
            if (this.c == null) {
                this.c = new a();
            }
            this.b.a(VIContext.getContext());
            this.c.a(VIContext.getContext());
            try {
                NetworkUtil.registerNetwork(VIContext.getContext());
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.d = true;
        }
    }

    public void setGLInfo(String str, String str2) {
        if (!this.g.equals(str2) || !this.f.equals(str)) {
            this.f = str;
            this.g = str2;
        }
    }

    public void updateNetType(String str) {
        this.e = str;
    }
}
