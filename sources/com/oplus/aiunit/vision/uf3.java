package com.oplus.aiunit.vision;

import com.cv.imageapi.model.CvClassifyLabel;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class uf3 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10781a;

    public /* synthetic */ uf3(int i) {
        this.f10781a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f10781a) {
            case 0:
                if (((Map.Entry) obj).getValue() != null) {
                    return true;
                }
                return false;
            case 1:
                HashMap hashMap = nb7.f7519a;
                if (((Integer) obj).intValue() == 131072) {
                    return true;
                }
                return false;
            default:
                if (((CvClassifyLabel) obj).mId < 1635) {
                    return true;
                }
                return false;
        }
    }
}
