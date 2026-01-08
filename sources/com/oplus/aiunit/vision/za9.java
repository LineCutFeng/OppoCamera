package com.oplus.aiunit.vision;

import com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient$faceDetector$1;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class za9 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12906a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ za9(Function1 function1, int i) {
        this.f12906a = i;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f12906a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                return GroupPhotoBestFaceClient$faceDetector$1.run$lambda$10$lambda$9(function1, obj);
            default:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
        }
    }
}
