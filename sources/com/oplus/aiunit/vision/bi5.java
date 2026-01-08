package com.oplus.aiunit.vision;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.app.AlertDialog;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business_lib.util.DialogExtKt$addBackCallback$backCallback$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogExt.kt */
/* loaded from: classes8.dex */
public final class bi5 {
    public static final void a(AlertDialog alertDialog, Function0 function0) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(function0, Constants.METHOD_CALLBACK);
        DialogExtKt$addBackCallback$backCallback$1 dialogExtKt$addBackCallback$backCallback$1 = new OnBackPressedCallback(function0) { // from class: com.oplus.gallery.business_lib.util.DialogExtKt$addBackCallback$backCallback$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function0<Unit> f13711a;

            {
                this.f13711a = r1;
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                this.f13711a.invoke();
            }
        };
        if (alertDialog != null && (onBackPressedDispatcher = alertDialog.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.addCallback(alertDialog, dialogExtKt$addBackCallback$backCallback$1);
        }
    }
}
