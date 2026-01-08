package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.Gson;
import com.heytap.cloudkit.libcommon.config.CloudLogLevel;
import com.heytap.cloudkit.libcommon.log.CloudLogConfigMsg;
import com.heytap.cloudkit.libcommon.log.CloudPushLogMsg;
import com.oplus.gallery.business_lib.api.IPushDM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: LogPushProcessor.kt */
/* loaded from: classes9.dex */
public final class vzb implements IPushDM.a {
    @Override // com.oplus.gallery.business_lib.api.IPushDM.a
    public final boolean a(Context context, IPushDM.b bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "pushMessage");
        String str = bVar.b;
        if (!(StringsKt__StringsKt.contains$default(str, "\"action\":\"enable_log_upload", false, 2, (Object) null))) {
            return false;
        }
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        kg8.e("LogPushProcessor", "processLogPushMessage", null);
        CloudLogConfigMsg content = ((CloudPushLogMsg) new Gson().fromJson(str, (Class<Object>) CloudPushLogMsg.class)).getContent();
        String tracePkg = content.getTracePkg();
        if (tracePkg == null) {
            tracePkg = "";
        }
        CloudLogLevel cloudLogLevel = el3.f3734a;
        boolean areEqual = Intrinsics.areEqual("com.heytap.cloudkit.sdk", tracePkg);
        y41 y41 = y41.f12395a;
        if (areEqual) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new tzb(context2, null), 2, null);
        } else if (Intrinsics.areEqual(tracePkg, context2.getPackageName())) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new uzb(this, content, null), 2, null);
        }
        return true;
    }
}
