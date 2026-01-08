package com.oplus.aiunit.vision;

import java.io.File;
import java.util.function.Predicate;
import org.apache.commons.io.filefilter.WildcardFilter;
import org.apache.commons.io.monitor.FileAlterationListener;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class q3o implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8802a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q3o(Object obj, int i) {
        this.f8802a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f8802a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return WildcardFilter.c((File) obj2, (String) obj);
            default:
                return ((FileAlterationListener) obj2).equals((FileAlterationListener) obj);
        }
    }
}
