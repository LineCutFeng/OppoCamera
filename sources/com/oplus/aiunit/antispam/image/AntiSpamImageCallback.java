package com.oplus.aiunit.antispam.image;

import kotlin.Metadata;

/* compiled from: AntiSpamImageCallback.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/antispam/image/AntiSpamImageCallback;", "", "onFailure", "", "errCode", "", "errMsg", "", "onSuccess", "result", "Lcom/oplus/aiunit/antispam/image/AntiSpamImageResult;", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface AntiSpamImageCallback {
    void onFailure(int i, String str);

    void onSuccess(AntiSpamImageResult antiSpamImageResult);
}
