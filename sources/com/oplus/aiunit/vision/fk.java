package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbilityLog.kt */
/* loaded from: classes7.dex */
public final class fk {

    /* renamed from: a  reason: collision with root package name */
    public static Function3<? super String, ? super Throwable, ? super Function0<String>, Unit> f4172a;
    public static Function3<? super String, ? super Throwable, ? super Function0<String>, Unit> b;
    public static Function3<? super String, ? super Throwable, ? super Function0<String>, Unit> c;
    public static Function3<? super String, ? super Throwable, ? super Function0<String>, Unit> d;
    public static Function3<? super String, ? super Throwable, ? super Function0<String>, Unit> e;
    public static Function3<? super String, ? super Throwable, ? super Function0<String>, Unit> f;

    /* compiled from: AbilityLog.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function3<String, Throwable, Function0<? extends String>, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(3);
        }

        public final void invoke(String str, Throwable th, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(str, "$noName_0");
            Intrinsics.checkNotNullParameter(function0, "$noName_2");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, Throwable th, Function0<? extends String> function0) {
            invoke(str, th, (Function0<String>) function0);
            return Unit.INSTANCE;
        }
    }

    static {
        a aVar = a.INSTANCE;
        f4172a = aVar;
        b = aVar;
        c = aVar;
        d = aVar;
        e = aVar;
        f = aVar;
    }

    public static void a(Function0 function0) {
        Intrinsics.checkNotNullParameter("AppAbilityBrokerImpl", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        b.invoke("AppAbilityBrokerImpl", null, function0);
    }

    public static void b(Function0 function0) {
        Intrinsics.checkNotNullParameter("AppAbilityBrokerImpl", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        e.invoke("AppAbilityBrokerImpl", null, function0);
    }
}
