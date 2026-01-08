package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.interconnect.share.sdk.ShareAgent;

/* compiled from: IEventCallback.kt */
/* loaded from: classes9.dex */
public interface u9a {
    int getCount();

    int i();

    void j(Bundle bundle);

    void k(boolean z);

    boolean l();

    int m();

    void onAgentFound(ShareAgent shareAgent);

    void onError(int i);
}
