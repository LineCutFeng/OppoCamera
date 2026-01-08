package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.aiunit.vision.v7j;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;

/* compiled from: CTAHelper.kt */
/* loaded from: classes8.dex */
public final class yr2 implements v7j.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f12679a;

    public yr2(Activity activity) {
        this.f12679a = activity;
    }

    @Override // com.oplus.aiunit.vision.v7j.a
    public final void a() {
        CTAHelper.i.put(this.f12679a, Boolean.FALSE);
    }

    @Override // com.oplus.aiunit.vision.v7j.a
    public final void onClick() {
        CTAHelper.i.put(this.f12679a, Boolean.FALSE);
    }
}
