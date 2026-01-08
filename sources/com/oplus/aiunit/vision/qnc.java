package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.RecoverableSecurityException;
import android.content.Context;
import android.content.IntentSender;

/* compiled from: MediaStorePermissionHelper.java */
/* loaded from: classes9.dex */
public final class qnc {

    /* compiled from: MediaStorePermissionHelper.java */
    /* loaded from: classes9.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RecoverableSecurityException f9072a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ int c;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(RecoverableSecurityException recoverableSecurityException, Activity activity, int i) {
            this.f9072a = recoverableSecurityException;
            this.b = activity;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IntentSender intentSender = this.f9072a.getUserAction().getActionIntent().getIntentSender();
            kg8.d("MediaStorePermissionHelper", "startIntentSenderForResult");
            try {
                this.b.startIntentSenderForResult(intentSender, this.c, null, 0, 0, 0);
            } catch (IntentSender.SendIntentException e) {
                kg8.o("MediaStorePermissionHelper", "run: ", e);
            }
        }
    }

    public static void a(Context context, RecoverableSecurityException recoverableSecurityException, int i) {
        sum.a("startIntentSenderForResult requestCode = ", i, "MediaStorePermissionHelper", null);
        if (context instanceof Activity) {
            kg8.e("MediaStorePermissionHelper", "startIntentSenderForResult context instanceof Activity ", null);
            Activity activity = (Activity) context;
            activity.runOnUiThread(new a(recoverableSecurityException, activity, i));
        }
    }
}
