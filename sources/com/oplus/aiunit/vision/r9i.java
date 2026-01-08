package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import org.apache.commons.io.file.DeleteOption;
import org.apache.commons.io.file.PathUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class r9i implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9342a;

    public /* synthetic */ r9i(int i) {
        this.f9342a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f9342a) {
            case 0:
                y9i y9i = (y9i) obj;
                return nb7.g(y9i.b, y9i.d, y9i.c);
            default:
                return PathUtils.lambda$overrideReadOnly$2((DeleteOption) obj);
        }
    }
}
