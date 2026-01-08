package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transform.TransformSection;
import java.util.List;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ws2 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11831a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ ws2(Function1 function1, int i) {
        this.f11831a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f11831a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (List) function1.invoke(obj);
            default:
                doj doj = TransformSection.g0;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (TransformSection.b) function1.invoke(obj);
        }
    }
}
