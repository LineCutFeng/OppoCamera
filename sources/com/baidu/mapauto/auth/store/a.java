package com.baidu.mapauto.auth.store;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mapauto.auth.base.d;

/* loaded from: classes.dex */
public final class a implements d {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f866a;
    public final SharedPreferences.Editor b;

    public a(Context context) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editor = null;
        if (context == null) {
            sharedPreferences = null;
        } else {
            sharedPreferences = context.getSharedPreferences("license_auth", 0);
        }
        this.f866a = sharedPreferences;
        this.b = sharedPreferences != null ? sharedPreferences.edit() : editor;
    }
}
