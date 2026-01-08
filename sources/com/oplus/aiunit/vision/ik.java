package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h8i;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbilityZygoteFactory.kt */
/* loaded from: classes7.dex */
public final class ik implements AppAbilityBrokerImpl.e {

    /* compiled from: AbilityZygoteFactory.kt */
    /* loaded from: classes7.dex */
    public static final class a implements AppAbilityBrokerImpl.e.a {

        /* renamed from: a  reason: collision with root package name */
        public final Class<? extends m3a> f5528a;

        public a(Class<? extends m3a> cls) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            this.f5528a = cls;
        }

        @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.e.a
        public final m3a newInstance() {
            Object newInstance = this.f5528a.newInstance();
            Intrinsics.checkNotNullExpressionValue(newInstance, "clazz.newInstance()");
            return (m3a) newInstance;
        }
    }

    /* compiled from: AbilityZygoteFactory.kt */
    /* loaded from: classes7.dex */
    public static final class b implements AppAbilityBrokerImpl.e.a {

        /* renamed from: a  reason: collision with root package name */
        public final m3a f5529a;

        public b(m3a m3a) {
            Intrinsics.checkNotNullParameter(m3a, "instance");
            this.f5529a = m3a;
        }

        @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.e.a
        public final m3a newInstance() {
            return this.f5529a;
        }
    }

    /* compiled from: AbilityZygoteFactory.kt */
    /* loaded from: classes7.dex */
    public static final class c implements AppAbilityBrokerImpl.e.a {

        /* renamed from: a  reason: collision with root package name */
        public final h8i.a<m3a> f5530a;

        public c(h8i.a<m3a> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "instanceSupplier");
            this.f5530a = aVar;
        }

        @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.e.a
        public final m3a newInstance() {
            return this.f5530a.get();
        }
    }

    @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.e
    public final AppAbilityBrokerImpl.e.a get(Object obj) {
        h8i.a aVar;
        Intrinsics.checkNotNullParameter(obj, "input");
        if (obj instanceof m3a) {
            return new b((m3a) obj);
        }
        if (obj instanceof Class) {
            Class cls = (Class) obj;
            if (m3a.class.isAssignableFrom(cls)) {
                return new a(cls);
            }
        }
        if (obj instanceof h8i.a) {
            aVar = (h8i.a) obj;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return new c((h8i.a) obj);
        }
        throw new IllegalArgumentException("Ability must be instance of " + m3a.class + "or the class that implements " + m3a.class);
    }
}
