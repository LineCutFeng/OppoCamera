package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ProcessUtil.kt */
/* loaded from: classes11.dex */
public final class h5i {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f4924a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(h5i.class), "isMainProcess", "isMainProcess()Z"))};
    public static final h5i d = new h5i();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);
    public static volatile String c = "";

    /* compiled from: ProcessUtil.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'boolean' to match base method */
        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String packageName = h79.b().getPackageName();
            h5i.d.getClass();
            return Intrinsics.areEqual(packageName, h5i.b());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public static String a() {
        String b2 = b();
        try {
            Result.Companion companion = Result.Companion;
            int c2 = s6o.c(Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) b2, EventType.EventAssociationExtra.JOINT, 0, false, 6, (Object) null)));
            if (c2 <= 0) {
                return b2;
            }
            int i = c2 + 1;
            if (b2 != null) {
                String substring = b2.substring(i);
                Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
                return new Regex(EventType.EventAssociationExtra.JOINT).replace(substring, "_");
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Object r0 = Result.m99constructorimpl(ResultKt.createFailure(th));
            if (!Result.m105isFailureimpl(r0)) {
                b2 = r0;
            }
            return b2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0118  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String b() {
        /*
        // Method dump skipped, instructions count: 379
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h5i.b():java.lang.String");
    }

    public static boolean c() {
        KProperty kProperty = f4924a[0];
        return ((Boolean) b.getValue()).booleanValue();
    }
}
