package com.oplus.aiunit.vision;

import java.io.File;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import org.apache.commons.io.filefilter.IOFileFilter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class sk0 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9962a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sk0(Object obj, int i) {
        this.f9962a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f9962a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return tk0.invoke$lambda$0((Function1) obj2, obj);
            default:
                return ((IOFileFilter) obj2).accept((File) obj);
        }
    }
}
