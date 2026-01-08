package com.oplus.aiunit.vision;

import java.nio.file.spi.FileSystemProvider;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.file.spi.FileSystemProviders;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class xh1 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12117a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xh1(Object obj, int i) {
        this.f12117a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f12117a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            default:
                return FileSystemProviders.a((String) obj2, (FileSystemProvider) obj);
        }
    }
}
