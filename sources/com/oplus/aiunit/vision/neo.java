package com.oplus.aiunit.vision;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@RequiresApi(33)
@SourceDebugExtension({"SMAP\nOnBackInvokedImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackInvokedImpl.kt\ncom/customer/feedback/common/api33/OnBackInvokedImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
/* loaded from: classes4.dex */
public final class neo {
    @JvmStatic
    @DoNotInline
    public static final OnBackInvokedCallback a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        return new OnBackInvokedCallback(runnable) { // from class: com.oplus.aiunit.vision.eeo

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Runnable f3654a;

            {
                this.f3654a = r1;
            }

            public final void onBackInvoked() {
                Runnable runnable2 = this.f3654a;
                Intrinsics.checkNotNullParameter(runnable2, "$runnable");
                runnable2.run();
            }
        };
    }

    @JvmStatic
    @DoNotInline
    public static final void b(Object obj, int i, Object obj2) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback = null;
        if (obj instanceof OnBackInvokedDispatcher) {
            onBackInvokedDispatcher = (OnBackInvokedDispatcher) obj;
        } else {
            onBackInvokedDispatcher = null;
        }
        if (obj2 instanceof OnBackInvokedCallback) {
            onBackInvokedCallback = (OnBackInvokedCallback) obj2;
        }
        if (onBackInvokedCallback != null && onBackInvokedDispatcher != null) {
            onBackInvokedDispatcher.registerOnBackInvokedCallback(i, onBackInvokedCallback);
        }
    }

    @JvmStatic
    @DoNotInline
    public static final void c(Object obj, Object obj2) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback = null;
        if (obj instanceof OnBackInvokedDispatcher) {
            onBackInvokedDispatcher = (OnBackInvokedDispatcher) obj;
        } else {
            onBackInvokedDispatcher = null;
        }
        if (obj2 instanceof OnBackInvokedCallback) {
            onBackInvokedCallback = (OnBackInvokedCallback) obj2;
        }
        if (onBackInvokedCallback != null && onBackInvokedDispatcher != null) {
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
        }
    }
}
