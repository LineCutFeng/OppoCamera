package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class jm1 {

    /* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f5950a;

        public a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f5950a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f5950a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f5950a;
        }

        public final int hashCode() {
            return this.f5950a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f5950a.invoke(obj);
        }
    }

    public static final void a(String str, Function0 function0) {
        if (bi8.S()) {
            kg8.c(str, 3, new im1(function0));
        }
    }
}
