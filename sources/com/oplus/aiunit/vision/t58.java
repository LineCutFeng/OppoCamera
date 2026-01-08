package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOQuadFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t58 implements Interpolator, IOQuadFunction {
    public static ViewModelProvider.Factory b(Fragment fragment, String str) {
        FragmentActivity requireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, str);
        return requireActivity.getDefaultViewModelProviderFactory();
    }

    public static void c(StringBuilder sb, String str, String str2, int i) {
        sb.append(str);
        kg8.b(str2, i, sb.toString());
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        return Files.setAttribute((Path) obj, (String) obj2, obj3, (LinkOption[]) obj4);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f) {
        return Transition.lambda$getInterpolator$6(f);
    }
}
