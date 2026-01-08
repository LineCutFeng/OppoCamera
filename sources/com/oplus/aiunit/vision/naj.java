package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorNotificationActions.kt */
/* loaded from: classes10.dex */
public final class naj extends xf6 {
    public final Boolean o;
    public final Bundle p;

    /* compiled from: EditorNotificationActions.kt */
    /* loaded from: classes10.dex */
    public static final class a extends NotificationAction.a.C0771a {

        /* renamed from: a  reason: collision with root package name */
        public final Bundle f7513a;

        public a(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.f7513a = bundle;
        }
    }

    /* compiled from: EditorNotificationActions.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void a();

        void b(boolean z);

        void c(boolean z);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public naj(int r16, java.lang.Integer r17, java.lang.Integer r18, java.lang.Integer r19, java.lang.Integer r20, java.lang.Boolean r21, com.oplus.aiunit.vision.afe r22) {
        /*
            r15 = this;
            r13 = r15
            r0 = r22
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>()
            java.lang.String r1 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r1)
            java.lang.String r1 = "confirmCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            int r1 = com.support.dialog.R$style.COUIAlertDialog_List_Bottom
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r16)
            r10 = 0
            com.oplus.aiunit.vision.maj r11 = new com.oplus.aiunit.vision.maj
            r11.<init>(r0, r14)
            r12 = 7180(0x1c0c, float:1.0061E-41)
            r2 = 0
            r3 = 0
            r6 = 1
            r0 = r15
            r5 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0 = r21
            r13.o = r0
            r13.p = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.naj.<init>(int, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Boolean, com.oplus.aiunit.vision.afe):void");
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.a
    public final NotificationAction.a.C0771a a() {
        if (Intrinsics.areEqual(this.o, Boolean.TRUE)) {
            return new a(this.p);
        }
        return null;
    }
}
