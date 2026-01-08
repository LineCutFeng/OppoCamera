package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Component.kt */
/* loaded from: classes8.dex */
public abstract class nn4<T> {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super nn4<?>, Unit> f7662a = a.INSTANCE;

    /* compiled from: Component.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<nn4<?>, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(nn4<?> nn4) {
            Intrinsics.checkNotNullParameter(nn4, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(nn4<?> nn4) {
            invoke(nn4);
            return Unit.INSTANCE;
        }
    }

    public abstract co4<T> a();
}
