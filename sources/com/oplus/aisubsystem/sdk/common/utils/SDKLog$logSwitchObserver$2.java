package com.oplus.aisubsystem.sdk.common.utils;

import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.p31;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/oplus/aisubsystem/sdk/common/utils/SDKLog$logSwitchObserver$2$1", "invoke", "()Lcom/oplus/aisubsystem/sdk/common/utils/SDKLog$logSwitchObserver$2$1;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SDKLog$logSwitchObserver$2 extends Lambda implements Function0<AnonymousClass1> {
    public static final SDKLog$logSwitchObserver$2 INSTANCE = new SDKLog$logSwitchObserver$2();

    public SDKLog$logSwitchObserver$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final AnonymousClass1 invoke() {
        return new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.oplus.aisubsystem.sdk.common.utils.SDKLog$logSwitchObserver$2.1
            public static final void a() {
                SDKLog.refreshLogSwitch$aiunit_sdk_aisubsystem_release();
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                new Thread(new p31(1)).start();
            }
        };
    }
}
