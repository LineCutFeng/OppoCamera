package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class ir implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5606a;

    public /* synthetic */ ir(int i) {
        this.f5606a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f5606a) {
            case 0:
                if (((Map.Entry) obj).getValue() != null) {
                    return true;
                }
                return false;
            default:
                CpuFrequencyManager.Action action = muc.k;
                return !TextUtils.isEmpty((String) obj);
        }
    }
}
