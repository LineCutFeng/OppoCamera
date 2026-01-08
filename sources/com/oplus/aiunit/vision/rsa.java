package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.lz3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class rsa implements zk7 {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super zh7, Unit> f9599a = a.INSTANCE;

    /* compiled from: ImageEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<zh7, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(zh7 zh7) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zh7 zh7) {
            invoke(zh7);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.zk7
    public final void a(lz3.d.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f9599a = aVar;
    }
}
