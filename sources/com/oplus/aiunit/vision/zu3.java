package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncTrigger.kt */
/* loaded from: classes9.dex */
public final class zu3 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13139a = LazyKt.lazy(c.INSTANCE);

    /* compiled from: CloudSyncTrigger.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: CloudSyncTrigger.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Handler {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
        }

        public final void a(long j, String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "syncMode");
            Intrinsics.checkNotNullParameter(str2, "syncFrom");
            int hashCode = str.hashCode();
            removeMessages(hashCode);
            Message obtainMessage = obtainMessage(hashCode);
            Intrinsics.checkNotNullExpressionValue(obtainMessage, "obtainMessage(...)");
            Bundle bundle = new Bundle();
            bundle.putString("DATA", str);
            bundle.putString("TYPE", str2);
            obtainMessage.setData(bundle);
            sendMessageDelayed(obtainMessage, j);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            Bundle data = message.getData();
            int i = 0;
            if (data == null) {
                kg8.e("CloudSyncTrigger", "[handleMessage], unknow trigger source", null);
                h.z.getClass();
                h.c.a().l(0);
                return;
            }
            String string = data.getString("DATA");
            String str = "";
            if (string == null) {
                string = str;
            }
            String string2 = data.getString("TYPE");
            if (string2 != null) {
                str = string2;
            }
            kg8.e("CloudSyncTrigger", k03.b("[handleMessage] start ", string, " triggered by ", str), null);
            if (!Intrinsics.areEqual("sync_full", string) || !skh.c() || !nt.c()) {
                h.z.getClass();
                h a2 = h.c.a();
                if (Intrinsics.areEqual(str, "sync_type_start_album")) {
                    i = 64;
                } else if (Intrinsics.areEqual(str, "sync_type_background_download")) {
                    i = 512;
                }
                a2.l(i);
                return;
            }
            kg8.e("CloudSyncTrigger", k03.b("[handleMessage] delay ", string, " triggered by ", str), null);
            a(5000, string, str);
        }
    }

    /* compiled from: CloudSyncTrigger.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<b> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            HandlerThread handlerThread = new HandlerThread("CloudSyncTrigger", 11);
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            return new b(looper);
        }
    }

    static {
        new a();
    }
}
