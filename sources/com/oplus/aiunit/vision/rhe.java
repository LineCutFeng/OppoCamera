package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* compiled from: OplusNetServiceManager.java */
/* loaded from: classes9.dex */
public final class rhe {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f9484a = fo7.h("debug.gallery.videoeditor.test", false);
    public static final boolean b = fo7.h("debug.gallery.videoeditor.prepublish.test", false);

    /* compiled from: OplusNetServiceManager.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final rhe f9485a = new rhe();
    }

    public static String a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        e01.b().a();
        StringBuilder sb = new StringBuilder();
        ppj a2 = e01.b().a();
        if (a2 != null) {
            str2 = a2.b();
        } else {
            str2 = "";
        }
        return vdo.a(sb, str2, str);
    }

    public static String b() {
        if (f9484a || b) {
            return (String) voe.d(zt4.f13129a.getPackageName(), "com.oplus.gallery.testServerDataPubKey");
        }
        return (String) voe.d(zt4.f13129a.getPackageName(), "com.oplus.gallery.serverDataPubKey");
    }
}
