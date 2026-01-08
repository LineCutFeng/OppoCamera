package com.oplus.aiunit.vision;

import android.view.View;
import androidx.annotation.NonNull;
import com.heytap.cloudkit.libpay.coui.dialog.CloudAlertDialogBuilder;

/* compiled from: CloudAlertDialogBuilder.java */
/* loaded from: classes6.dex */
public final class nd3 implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudAlertDialogBuilder f7548a;

    public nd3(CloudAlertDialogBuilder cloudAlertDialogBuilder) {
        this.f7548a = cloudAlertDialogBuilder;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NonNull View view) {
        CloudAlertDialogBuilder cloudAlertDialogBuilder = this.f7548a;
        cloudAlertDialogBuilder.getContext().registerComponentCallbacks(cloudAlertDialogBuilder.f);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NonNull View view) {
        CloudAlertDialogBuilder cloudAlertDialogBuilder = this.f7548a;
        cloudAlertDialogBuilder.getContext().unregisterComponentCallbacks(cloudAlertDialogBuilder.f);
    }
}
