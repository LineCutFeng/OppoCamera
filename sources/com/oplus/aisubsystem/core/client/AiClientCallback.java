package com.oplus.aisubsystem.core.client;

import androidx.core.app.NotificationCompat;
import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import com.oplus.aiunit.core.IUnit;
import com.oplus.aiunit.core.callback.IUnitStatusListener;
import com.oplus.aiunit.core.data.ConfigKt;
import com.oplus.aiunit.vision.xdo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003J\u0016\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ(\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0003J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0010\u001a\u00020\u0006H&J\u0016\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0003J\b\u0010\u0013\u001a\u00020\u0006H&J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/oplus/aisubsystem/core/client/AiClientCallback;", "Lcom/oplus/aiunit/core/callback/IUnitStatusListener$Stub;", TriggerEvent.NOTIFICATION_TAG, "", "(Ljava/lang/String;)V", "onDestroy", "", "detectName", ConfigKt.COLUMN_UNIT_NAME, "onFail", "errCode", "", "onFailSpec", NotificationCompat.CATEGORY_MESSAGE, "onFailure", NotificationCompat.CATEGORY_ERROR, "onStart", "unit", "Lcom/oplus/aiunit/core/IUnit;", "onStop", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class AiClientCallback extends IUnitStatusListener.Stub {
    private final String tag;

    public AiClientCallback(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.tag = str;
    }

    public abstract void onDestroy();

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onDestroy(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(str2, ConfigKt.COLUMN_UNIT_NAME);
        String str3 = this.tag;
        SDKLog.i(str3, "onDestroy: detectName = " + str + ", unitName = " + str2);
        onDestroy();
    }

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onFail(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        String str2 = this.tag;
        SDKLog.e(str2, "onFail: detectName = " + str + ", errCode = " + i);
        onFailure(i, str);
    }

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onFailSpec(String str, String str2, int i, String str3) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(str2, ConfigKt.COLUMN_UNIT_NAME);
        String str4 = this.tag;
        StringBuilder a2 = xdo.a("onFailSpec: detectName = ", str, ", unitName = ", str2, ", errCode = ");
        a2.append(i);
        a2.append(", msg = ");
        a2.append(str3);
        SDKLog.e(str4, a2.toString());
        onFailure(i, str3);
    }

    public abstract void onFailure(int i, String str);

    public abstract void onStart();

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onStart(IUnit iUnit, String str) {
        Intrinsics.checkNotNullParameter(iUnit, "unit");
        Intrinsics.checkNotNullParameter(str, "detectName");
        String str2 = this.tag;
        SDKLog.i(str2, "onStart: detectName = " + str);
        onStart();
    }

    public abstract void onStop();

    @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
    public final void onStop(String str) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        String str2 = this.tag;
        SDKLog.i(str2, "onStop: detectName = " + str);
        onStop();
    }
}
