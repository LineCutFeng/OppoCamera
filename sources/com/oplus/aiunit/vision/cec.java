package com.oplus.aiunit.vision;

import android.net.Uri;
import com.google.android.material.color.utilities.DynamicScheme;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class cec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2758a;

    public /* synthetic */ cec(int i) {
        this.f2758a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f2758a) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            default:
                CpuFrequencyManager.Action action = muc.k;
                Uri d = j45.d(fue.b((String) obj));
                if (d != null) {
                    return d.toString();
                }
                return null;
        }
    }
}
