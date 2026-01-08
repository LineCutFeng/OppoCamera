package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ALog.kt */
/* loaded from: classes8.dex */
public final class dj {

    /* renamed from: a  reason: collision with root package name */
    public static final b f3296a = b.INSTANCE;

    /* compiled from: ALog.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(5);
        }

        public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "<anonymous parameter 4>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
            invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ALog.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "";
        }
    }
}
