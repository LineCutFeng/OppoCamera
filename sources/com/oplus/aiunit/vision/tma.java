package com.oplus.aiunit.vision;

import com.oplus.appability.impl.AppAbilityBrokerImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IAppAbilityBroker.kt */
/* loaded from: classes7.dex */
public interface tma {

    /* compiled from: IAppAbilityBroker.kt */
    /* loaded from: classes7.dex */
    public static class a implements tma {

        /* renamed from: a  reason: collision with root package name */
        public final long f10418a = 0;

        @Override // com.oplus.aiunit.vision.tma
        public final void a(AppAbilityBrokerImpl.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "task");
            fVar.a(this.f10418a);
        }
    }

    /* compiled from: IAppAbilityBroker.kt */
    /* loaded from: classes7.dex */
    public static final class b extends a {
        public static final b b = new b();
    }

    /* compiled from: IAppAbilityBroker.kt */
    /* loaded from: classes7.dex */
    public static final class c implements tma {

        /* renamed from: a  reason: collision with root package name */
        public static final c f10419a = new c();

        @Override // com.oplus.aiunit.vision.tma
        public final void a(AppAbilityBrokerImpl.f fVar) {
            Intrinsics.checkNotNullParameter(this, "this");
            Intrinsics.checkNotNullParameter(fVar, "task");
        }
    }

    void a(AppAbilityBrokerImpl.f fVar);
}
