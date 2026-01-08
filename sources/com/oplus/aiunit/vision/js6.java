package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$string;

/* compiled from: EditorStateMenuManager.java */
/* loaded from: classes10.dex */
public final class js6 {

    /* renamed from: a  reason: collision with root package name */
    public final String f6020a;
    public final String b;
    public boolean c;
    public String d;
    public boolean e = false;
    public boolean f = false;
    public boolean g;
    public final Context h;

    public js6(BaseActivity baseActivity) {
        this.h = baseActivity;
        Resources resources = baseActivity.getResources();
        this.f6020a = resources.getString(R$string.picture3d_button_save);
        this.b = resources.getString(com.oplus.gallery.basebiz.R$string.picture3d_share);
    }

    public final String a() {
        boolean z;
        String str = this.d;
        boolean z2 = false;
        if (TextUtils.equals(str, "ai_repair") || TextUtils.equals(str, "doodle")) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.c) {
            z2 = true;
        }
        if (!z2) {
            return null;
        }
        if (this.e) {
            return this.b;
        }
        if (this.f) {
            return this.f6020a;
        }
        return null;
    }
}
