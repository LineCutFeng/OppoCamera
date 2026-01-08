package com.oplus.deepthinker.sdk.app.feature;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.DeviceEventResult;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventCallback;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppSwitchCallback.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/feature/AppSwitchCallback;", "Lcom/oplus/deepthinker/sdk/app/aidl/eventfountain/IEventCallback$Stub;", "Lcom/oplus/deepthinker/sdk/app/feature/AppSwitchCallback$a;", "event", "", "onAppSwitchEvent", "", "code", "", NotificationCompat.CATEGORY_MESSAGE, "onSuccess", "onFailure", "Lcom/oplus/deepthinker/sdk/app/aidl/eventfountain/DeviceEventResult;", "deviceEventResult", "onEventStateChanged", TriggerEvent.NOTIFICATION_TAG, "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "b", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public abstract class AppSwitchCallback extends IEventCallback.Stub {
    private static final String ACTIVITY_FILTER = "activity_filter";
    private static final String APP_FILTER = "app_filter";
    public static final b Companion = new b();
    private static final String DISPATCH_DELAY = "dispatch_delay";
    public static final int EVENT_ACTIVITY_ENTER = 4;
    public static final int EVENT_ACTIVITY_EXIT = 8;
    public static final int EVENT_APP_ENTER = 1;
    public static final int EVENT_APP_EXIT = 2;
    private static final String EVENT_TYPE = "event";
    private static final String FEATURE = "AtomFeature";
    private static final String FIRST_START = "first";
    private static final String IS_RESUMING_FIRST_START = "is_resuming_first_start";
    private static final String IS_RESUMING_MULTI_APP = "is_resuming_multi_app";
    public static final int LISTEN_ALL = 15;
    public static final int LISTEN_EVENT_ACTIVITY = 12;
    public static final int LISTEN_EVENT_APP = 3;
    private static final String MULTI_APP = "multi";
    private static final String RESUMING_ACTIVITY_NAME = "resuming_activity_name";
    private static final String RESUMING_PACKAGE_NAME = "resuming_package_name";
    private static final String TAG = "AppSwitchCallback";
    private static final String TARGET_NAME = "target";
    private static final String TIMESTAMP = "timestamp";
    private static final String WINDOW_MODE = "windowMode";
    private final String tag;

    /* compiled from: AppSwitchCallback.kt */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f13289a;
        public final int b;
        public final String c;
        public final boolean d;
        public final boolean e;
        public final int f;
        public final String g;
        public final String h;
        public final boolean i;
        public final boolean j;

        public a(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "b");
            long j = bundle.getLong("timestamp");
            int i = bundle.getInt("event");
            String string = bundle.getString("target");
            boolean z = bundle.getBoolean(AppSwitchCallback.FIRST_START);
            boolean z2 = bundle.getBoolean(AppSwitchCallback.MULTI_APP);
            int i2 = bundle.getInt(AppSwitchCallback.WINDOW_MODE);
            String string2 = bundle.getString(AppSwitchCallback.RESUMING_PACKAGE_NAME);
            String string3 = bundle.getString(AppSwitchCallback.RESUMING_ACTIVITY_NAME);
            boolean z3 = bundle.getBoolean(AppSwitchCallback.IS_RESUMING_MULTI_APP);
            boolean z4 = bundle.getBoolean(AppSwitchCallback.IS_RESUMING_FIRST_START);
            this.f13289a = j;
            this.b = i;
            this.c = string;
            this.d = z;
            this.e = z2;
            this.f = i2;
            this.g = string2;
            this.h = string3;
            this.i = z3;
            this.j = z4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f13289a == aVar.f13289a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && Intrinsics.areEqual(this.g, aVar.g) && Intrinsics.areEqual(this.h, aVar.h) && this.i == aVar.i && this.j == aVar.j) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int a2 = l65.a(this.b, Long.hashCode(this.f13289a) * 31, 31);
            int i3 = 0;
            String str = this.c;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i4 = (a2 + i) * 31;
            int i5 = 1;
            boolean z = this.d;
            if (z) {
                z = true;
            }
            int i6 = z ? 1 : 0;
            int i7 = z ? 1 : 0;
            int i8 = z ? 1 : 0;
            int i9 = (i4 + i6) * 31;
            boolean z2 = this.e;
            if (z2) {
                z2 = true;
            }
            int i10 = z2 ? 1 : 0;
            int i11 = z2 ? 1 : 0;
            int i12 = z2 ? 1 : 0;
            int a3 = l65.a(this.f, (i9 + i10) * 31, 31);
            String str2 = this.g;
            if (str2 == null) {
                i2 = 0;
            } else {
                i2 = str2.hashCode();
            }
            int i13 = (a3 + i2) * 31;
            String str3 = this.h;
            if (str3 != null) {
                i3 = str3.hashCode();
            }
            int i14 = (i13 + i3) * 31;
            boolean z3 = this.i;
            if (z3) {
                z3 = true;
            }
            int i15 = z3 ? 1 : 0;
            int i16 = z3 ? 1 : 0;
            int i17 = z3 ? 1 : 0;
            int i18 = (i14 + i15) * 31;
            boolean z4 = this.j;
            if (!z4) {
                i5 = z4 ? 1 : 0;
            }
            return i18 + i5;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AppSwitchEvent(timeStamp=");
            sb.append(this.f13289a);
            sb.append(", eventType=");
            sb.append(this.b);
            sb.append(", targetName=");
            sb.append((Object) this.c);
            sb.append(", firstStart=");
            sb.append(this.d);
            sb.append(", multiApp=");
            sb.append(this.e);
            sb.append(", windowMode=");
            sb.append(this.f);
            sb.append(", resumingPackageName=");
            sb.append((Object) this.g);
            sb.append(", resumingActivityName=");
            sb.append((Object) this.h);
            sb.append(", isResumingMultiApp=");
            sb.append(this.i);
            sb.append(", isResumingFirstStart=");
            return lg2.c(sb, this.j, ')');
        }
    }

    /* compiled from: AppSwitchCallback.kt */
    /* loaded from: classes7.dex */
    public static final class b {
    }

    public AppSwitchCallback(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.tag = str;
    }

    public void onAppSwitchEvent(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "event");
    }

    @Override // com.oplus.deepthinker.sdk.app.aidl.eventfountain.IEventCallback
    public final void onEventStateChanged(DeviceEventResult deviceEventResult) {
        Bundle extraData;
        if (deviceEventResult != null && deviceEventResult.getEventType() == 3) {
            int eventStateType = deviceEventResult.getEventStateType();
            if (eventStateType == 0) {
                Bundle extraData2 = deviceEventResult.getExtraData();
                Intrinsics.checkNotNullExpressionValue(extraData2, "deviceEventResult.extraData");
                Intrinsics.checkNotNullParameter(extraData2, "<this>");
                int i = extraData2.getInt("rep_code");
                Bundle extraData3 = deviceEventResult.getExtraData();
                Intrinsics.checkNotNullExpressionValue(extraData3, "deviceEventResult.extraData");
                Intrinsics.checkNotNullParameter(extraData3, "<this>");
                onFailure(i, extraData3.getString("rep_msg"));
            } else if (eventStateType == 1) {
                Bundle extraData4 = deviceEventResult.getExtraData();
                Intrinsics.checkNotNullExpressionValue(extraData4, "deviceEventResult.extraData");
                Intrinsics.checkNotNullParameter(extraData4, "<this>");
                int i2 = extraData4.getInt("rep_code");
                Bundle extraData5 = deviceEventResult.getExtraData();
                Intrinsics.checkNotNullExpressionValue(extraData5, "deviceEventResult.extraData");
                Intrinsics.checkNotNullParameter(extraData5, "<this>");
                onSuccess(i2, extraData5.getString("rep_msg"));
            } else if (eventStateType == 2 && (extraData = deviceEventResult.getExtraData()) != null) {
                onAppSwitchEvent(new a(extraData));
            }
        }
    }

    public void onFailure(int i, String str) {
    }

    public void onSuccess(int i, String str) {
    }
}
