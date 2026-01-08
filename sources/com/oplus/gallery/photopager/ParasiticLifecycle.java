package com.oplus.gallery.photopager;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.oplus.aiunit.vision.bte;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ParasiticLifecycle.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photopager/ParasiticLifecycle;", "Landroidx/lifecycle/LifecycleOwner;", "<init>", "()V", "photopager_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nParasiticLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParasiticLifecycle.kt\ncom/oplus/gallery/photopager/ParasiticLifecycle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
/* loaded from: classes10.dex */
public final class ParasiticLifecycle implements LifecycleOwner {

    /* renamed from: a  reason: collision with root package name */
    public LifecycleOwner f15175a;
    public LifecycleEventObserver b;
    public LifecycleRegistry c = new LifecycleRegistry(this);
    public final bte d = new bte(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }
}
