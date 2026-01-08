package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import com.oplus.aiunit.vision.vdo;
import java.io.File;

/* compiled from: StorageInformation.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f951a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;

    public d(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null || !externalFilesDir.exists()) {
            this.b = context.getFilesDir().getPath();
        } else {
            this.b = externalFilesDir.getPath();
        }
        this.f951a = false;
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        this.c = vdo.a(sb, File.separator, "BaiduMapSDKNew");
        this.d = context.getCacheDir().getAbsolutePath();
        this.e = "";
        this.f = "";
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        return vdo.a(sb, File.separator, "BaiduMapSDKNew");
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !d.class.isInstance(obj)) {
            return false;
        }
        return this.b.equals(((d) obj).b);
    }
}
