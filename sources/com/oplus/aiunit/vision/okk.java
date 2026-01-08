package com.oplus.aiunit.vision;

import android.service.chooser.ChooserTarget;
import java.util.Comparator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class okk implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((ChooserTarget) obj2).getScore(), ((ChooserTarget) obj).getScore());
    }
}
