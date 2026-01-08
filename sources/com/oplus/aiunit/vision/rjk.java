package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseShortcutRVSection.kt */
/* loaded from: classes8.dex */
public class rjk {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<LifecycleOwner> f9511a;
    public final Function0<Integer> b;
    public final Function1<Boolean, Unit> c;
    public final Function0<dj0> d;
    public final int e;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function0<? extends androidx.lifecycle.LifecycleOwner> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function0<? extends com.oplus.aiunit.vision.dj0> */
    /* JADX WARN: Multi-variable type inference failed */
    public rjk(Function0<? extends LifecycleOwner> function0, Function0<Integer> function02, Function1<? super Boolean, Unit> function1, Function0<? extends dj0> function03, int i) {
        Intrinsics.checkNotNullParameter(function0, "onLifecycleOwnerGet");
        Intrinsics.checkNotNullParameter(function02, "onParentWidthGet");
        Intrinsics.checkNotNullParameter(function03, "onAlbumSetScreenAdapterGet");
        this.f9511a = function0;
        this.b = function02;
        this.c = function1;
        this.d = function03;
        this.e = i;
    }
}
