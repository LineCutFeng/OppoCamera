package com.oplus.aiunit.vision;

import java.io.File;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.bm.Languages;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.OrFileFilter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class r45 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9272a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r45(Object obj, int i) {
        this.f9272a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f9272a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            case 1:
                return Languages.SomeLanguages.lambda$restrictTo$0((Languages.SomeLanguages) obj2, (String) obj);
            default:
                return OrFileFilter.c((File) obj2, (IOFileFilter) obj);
        }
    }
}
