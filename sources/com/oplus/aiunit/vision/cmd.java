package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.provider.Settings;
import androidx.annotation.StringRes;
import com.oplus.gallery.foundation.ui.R$string;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NotificationHelper.kt */
@SourceDebugExtension({"SMAP\nNotificationHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationHelper.kt\ncom/oplus/gallery/standard_lib/ui/notifacation/NotificationHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
/* loaded from: classes10.dex */
public final class cmd {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f2898a = LazyKt.lazy(b.INSTANCE);

    /* compiled from: NotificationHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f2899a;
        public final int b;
        public final boolean c;
        public final boolean d;
        public final Uri e;
        public final AudioAttributes f;

        public /* synthetic */ a(int i, int i2) {
            this(i, i2, false, false, null, null);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f2899a == (aVar = (a) obj).f2899a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = rd5.a(this.d, rd5.a(this.c, l65.a(this.b, Integer.hashCode(this.f2899a) * 31, 31), 31), 31);
            int i2 = 0;
            Uri uri = this.e;
            if (uri == null) {
                i = 0;
            } else {
                i = uri.hashCode();
            }
            int i3 = (a2 + i) * 31;
            AudioAttributes audioAttributes = this.f;
            if (audioAttributes != null) {
                i2 = audioAttributes.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "ChannelInfo(channelNameId=" + this.f2899a + ", channelImportance=" + this.b + ", lights=" + this.c + ", vibrationEnabled=" + this.d + ", sound=" + this.e + ", audioAttributes=" + this.f + ')';
        }

        public a(@StringRes int i, int i2, boolean z, boolean z2, Uri uri, AudioAttributes audioAttributes) {
            this.f2899a = i;
            this.b = i2;
            this.c = z;
            this.d = z2;
            this.e = uri;
            this.f = audioAttributes;
        }
    }

    /* compiled from: NotificationHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Map<String, ? extends a>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.util.Map<java.lang.String, com.oplus.aiunit.vision.cmd$a>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Map<String, ? extends a> invoke() {
            Pair pair = TuplesKt.to("channelId", new a(R$string.scan_memories_notification_channel_name, 2));
            int i = R$string.base_important_notification_channel_name;
            return MapsKt.mapOf(pair, TuplesKt.to("importance_high", new a(i, 4, true, true, Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT)), TuplesKt.to("download", new a(R$string.download_notification_channel_name, 3)), TuplesKt.to("scan", new a(i, 3)));
        }
    }

    /* compiled from: NotificationHelper.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $channelId;
        final /* synthetic */ String $channelName;
        final /* synthetic */ a $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, a aVar) {
            super(0);
            this.$channelId = str;
            this.$channelName = str2;
            this.$this_run = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "registerChannel a channel, channelId = " + this.$channelId + ", channelName = " + this.$channelName + ", channelImportance = " + this.$this_run.b;
        }
    }

    @JvmStatic
    public static final void a(Context context, int i, String str) {
        NotificationManager notificationManager;
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            notificationManager = (NotificationManager) systemService;
        } else {
            notificationManager = null;
        }
        if (notificationManager != null) {
            notificationManager.cancel(str, i);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.K("NotificationHelper", "cancelNotification, notification manager is null", null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007d  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(android.content.Context r6, java.lang.String r7, int r8, java.lang.String r9, kotlin.jvm.functions.Function1 r10) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r1 = "channelId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.lang.String r2 = "notificationBuilder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            boolean r2 = c(r6, r7)
            if (r2 == 0) goto L_0x008d
            java.lang.String r2 = "notification"
            java.lang.Object r3 = r6.getSystemService(r2)
            boolean r4 = r3 instanceof android.app.NotificationManager
            r5 = 0
            if (r4 == 0) goto L_0x0023
            android.app.NotificationManager r3 = (android.app.NotificationManager) r3
            goto L_0x0024
        L_0x0023:
            r3 = r5
        L_0x0024:
            java.lang.String r4 = "NotificationHelper"
            if (r3 == 0) goto L_0x0085
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.lang.Object r0 = r6.getSystemService(r2)
            boolean r1 = r0 instanceof android.app.NotificationManager
            if (r1 == 0) goto L_0x0039
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            goto L_0x003a
        L_0x0039:
            r0 = r5
        L_0x003a:
            if (r0 == 0) goto L_0x005c
            boolean r1 = r0.areNotificationsEnabled()
            if (r1 != 0) goto L_0x0043
            goto L_0x0061
        L_0x0043:
            android.app.NotificationChannel r0 = r0.getNotificationChannel(r7)
            if (r0 == 0) goto L_0x0054
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getImportance()
            if (r0 == 0) goto L_0x0061
            r0 = 1
            goto L_0x0062
        L_0x0054:
            java.lang.String r0 = "isPostNotificationEnable, NotificationChannel("
            java.lang.String r1 = ") is null"
            com.oplus.aiunit.vision.nd8.a(r0, r7, r1, r4, r5)
            goto L_0x0061
        L_0x005c:
            java.lang.String r0 = "isPostNotificationEnable, notification manager is null"
            com.oplus.aiunit.vision.kg8.K(r4, r0, r5)
        L_0x0061:
            r0 = 0
        L_0x0062:
            if (r0 == 0) goto L_0x007d
            android.app.Notification$Builder r0 = new android.app.Notification$Builder
            r0.<init>(r6, r7)
            android.content.pm.ApplicationInfo r6 = r6.getApplicationInfo()
            int r6 = r6.icon
            r0.setSmallIcon(r6)
            r10.invoke(r0)
            android.app.Notification r6 = r0.build()
            r3.notify(r9, r8, r6)
            return
        L_0x007d:
            java.lang.String r6 = "postNotification fail, disable post notification"
            com.oplus.aiunit.vision.kg8.K(r4, r6, r5)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            goto L_0x0086
        L_0x0085:
            r6 = r5
        L_0x0086:
            if (r6 != 0) goto L_0x008d
            java.lang.String r6 = "postNotification fail, can not get notificationManager"
            com.oplus.aiunit.vision.kg8.K(r4, r6, r5)
        L_0x008d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cmd.b(android.content.Context, java.lang.String, int, java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    @JvmStatic
    public static final boolean c(Context context, String str) {
        Unit unit;
        a aVar;
        NotificationManager notificationManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "channelId");
        Map map = (Map) f2898a.getValue();
        if (!map.containsKey(str)) {
            map = null;
        }
        if (map == null || (aVar = (a) map.get(str)) == null) {
            unit = null;
        } else {
            String string = context.getString(aVar.f2899a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            kg8.c("NotificationHelper", 3, new c(str, string, aVar));
            Object systemService = context.getSystemService("notification");
            if (systemService instanceof NotificationManager) {
                notificationManager = (NotificationManager) systemService;
            } else {
                notificationManager = null;
            }
            if (notificationManager != null) {
                NotificationChannel notificationChannel = new NotificationChannel(str, string, aVar.b);
                notificationChannel.enableLights(aVar.c);
                notificationChannel.enableVibration(aVar.d);
                notificationChannel.setSound(aVar.e, aVar.f);
                notificationManager.createNotificationChannel(notificationChannel);
                return true;
            }
            kg8.K("NotificationHelper", "registerChannel fail, can not get notificationManager", null);
            unit = Unit.INSTANCE;
        }
        if (unit != null) {
            return false;
        }
        kg8.K("NotificationHelper", "registerChannel fail, Channel information must be added to the channels", null);
        return false;
    }
}
