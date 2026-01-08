package com.oplus.gallery.foundation.util.ext;

import com.oplus.aiunit.vision.vnl;
import com.oplus.aiunit.vision.wa1;
import com.oplus.aiunit.vision.wu8;
import com.oplus.gallery.foundation.util.ext.LazyObservable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;

/* compiled from: DelegatesEx.kt */
/* loaded from: classes9.dex */
public final class a {

    /* compiled from: DelegatesEx.kt */
    /* renamed from: com.oplus.gallery.foundation.util.ext.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public /* synthetic */ class C0780a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14060a;

        static {
            int[] iArr = new int[LazyObservable.Type.values().length];
            try {
                iArr[LazyObservable.Type.GENERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LazyObservable.Type.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LazyObservable.Type.SYNCHRONIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14060a = iArr;
        }
    }

    public static final <T> LazyObservable<T> a(Delegates delegates, Function0<? extends T> function0, LazyObservable.Type type, Function2<? super T, ? super T, Unit> function2) {
        Intrinsics.checkNotNullParameter(delegates, "<this>");
        Intrinsics.checkNotNullParameter(function0, "initializer");
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0780a.f14060a[type.ordinal()];
        if (i == 1) {
            return new wu8(function0, function2);
        }
        if (i == 2) {
            return new wa1(function0, function2);
        }
        if (i == 3) {
            return new vnl(function0, function2);
        }
        throw new NoWhenBranchMatchedException();
    }
}
