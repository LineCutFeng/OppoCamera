package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingActionInterceptor.kt */
/* loaded from: classes10.dex */
public abstract class qs {

    /* renamed from: a  reason: collision with root package name */
    public final int f9140a;
    public final ps b;

    /* compiled from: OperatingActionInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends qs {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, ps psVar) {
            super(i, psVar);
            Intrinsics.checkNotNullParameter(psVar, "interceptor");
        }
    }

    /* compiled from: OperatingActionInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends qs {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, ps psVar) {
            super(i, psVar);
            Intrinsics.checkNotNullParameter(psVar, "interceptor");
        }
    }

    public qs(int i, ps psVar) {
        this.f9140a = i;
        this.b = psVar;
    }
}
