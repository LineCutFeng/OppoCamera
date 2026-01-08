package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.common.Animator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderUpdateListener.kt */
@SourceDebugExtension({"SMAP\nRenderUpdateListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderUpdateListener.kt\ncom/oplus/vfxsdk/common/RenderUpdateListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n1855#2,2:63\n*S KotlinDebug\n*F\n+ 1 RenderUpdateListener.kt\ncom/oplus/vfxsdk/common/RenderUpdateListener\n*L\n40#1:63,2\n*E\n"})
/* loaded from: classes4.dex */
public final class fsi {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Unit> f4268a;
    public final String b = "VFX:RenderUpdateListener";
    public final CopyOnWriteArrayList<Animator> c = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<Animator> d = new CopyOnWriteArrayList<>();
    public final ConcurrentHashMap<String, iv0> e = new ConcurrentHashMap<>();

    public fsi(ti2 ti2) {
        Intrinsics.checkNotNullParameter(ti2, "flush");
        this.f4268a = ti2;
    }
}
