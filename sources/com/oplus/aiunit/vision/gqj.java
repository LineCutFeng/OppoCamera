package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import java.util.regex.Pattern;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class gqj implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4706a;

    public /* synthetic */ gqj(int i) {
        this.f4706a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4706a) {
            case 0:
                if (((Integer) obj).intValue() == 144) {
                    return true;
                }
                return false;
            default:
                String str = (String) obj;
                Pattern pattern = jyl.f6094a;
                if (str == null || str.isEmpty()) {
                    return false;
                }
                return true;
        }
    }
}
