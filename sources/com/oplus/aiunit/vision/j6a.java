package com.oplus.aiunit.vision;

import com.oplus.appability.impl.AppAbilityBrokerImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IAppAbilityBroker.kt */
/* loaded from: classes7.dex */
public interface j6a {

    /* compiled from: IAppAbilityBroker.kt */
    /* loaded from: classes7.dex */
    public static class a implements j6a {

        /* renamed from: a  reason: collision with root package name */
        public final long f5772a;

        public /* synthetic */ a() {
            this(30000);
        }

        @Override // com.oplus.aiunit.vision.j6a
        public final void a(AppAbilityBrokerImpl.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "task");
            fVar.a(this.f5772a);
        }

        public a(long j) {
            this.f5772a = j;
        }
    }

    /* compiled from: IAppAbilityBroker.kt */
    /* loaded from: classes7.dex */
    public static final class b extends a {
        public static final b b = new b();

        public b() {
            super(0);
        }
    }

    /* compiled from: IAppAbilityBroker.kt */
    /* loaded from: classes7.dex */
    public static final class c implements j6a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f5773a = new c();

        @Override // com.oplus.aiunit.vision.j6a
        public final void a(AppAbilityBrokerImpl.f fVar) {
            Intrinsics.checkNotNullParameter(this, "this");
            Intrinsics.checkNotNullParameter(fVar, "task");
        }
    }

    void a(AppAbilityBrokerImpl.f fVar);
}
