package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;

/* compiled from: OrientationManager.java */
/* loaded from: classes10.dex */
public final class aje implements sga {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f1955a;

    public aje(FragmentActivity fragmentActivity) {
        this.f1955a = fragmentActivity;
    }

    @Override // com.oplus.aiunit.vision.sga
    public final boolean a() {
        if (this.f1955a.getResources().getConfiguration().orientation == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.sga
    public final int b() {
        int rotation = this.f1955a.getWindowManager().getDefaultDisplay().getRotation();
        hx2.b("rotation = ", rotation, "OrientationManager");
        return rotation;
    }
}
