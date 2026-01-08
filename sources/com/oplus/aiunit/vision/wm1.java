package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IAllocator.kt */
/* loaded from: classes9.dex */
public abstract class wm1<T> implements g3a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Object f11756a = new Object();

    /* compiled from: IAllocator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "allocateNotifyAll";
        }
    }

    public final void c() {
        synchronized (this.f11756a) {
            f96.a(kg8.f6299a, e(), a.INSTANCE);
            this.f11756a.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void d() {
        synchronized (this.f11756a) {
            f96.a(kg8.f6299a, e(), new xm1(100));
            Result.Companion companion = Result.Companion;
            this.f11756a.wait(100);
            Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
            if (r1 != null) {
                f96.b(kg8.f6299a, e(), new ym1(r1));
            }
        }
    }

    public abstract String e();
}
