package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import androidx.fragment.app.Fragment;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.uzl;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class vp1 implements Interpolator, ListenerSet.Event, uzl.a {
    public static float a(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static String b(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static Throwable c(Throwable th) {
        return Result.m102exceptionOrNullimpl(Result.m99constructorimpl(ResultKt.createFailure(th)));
    }

    public static void d(String str, long j, String str2, int i) {
        kg8.b(str2, i, str + j);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f) {
        return Transition.c(f);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onSeekProcessed();
    }

    @Override // com.oplus.aiunit.vision.uzl.a
    public void onResult(int i) {
        int i2 = MemoriesActivity.s0;
    }
}
