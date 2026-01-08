package androidx.core.app;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.PendingIntentCompat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements PendingIntent.OnFinished {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PendingIntentCompat.GatedCallback f25a;

    public /* synthetic */ b(PendingIntentCompat.GatedCallback gatedCallback) {
        this.f25a = gatedCallback;
    }

    @Override // android.app.PendingIntent.OnFinished
    public final void onSendFinished(PendingIntent pendingIntent, Intent intent, int i, String str, Bundle bundle) {
        PendingIntentCompat.GatedCallback.a(this.f25a, pendingIntent, intent, i, str, bundle);
    }
}
