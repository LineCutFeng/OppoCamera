package com.oplus.sharealbum.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumRequest.kt */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "", "()V", "source", "", "(I)V", "uniqueId", "", "getUniqueId", "setUniqueId", "", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public class SharedAlbumRequest {
    private int source;
    private String uniqueId;

    public SharedAlbumRequest() {
        this.source = 5;
        this.uniqueId = UUID.randomUUID().toString();
    }

    public final String getUniqueId() {
        if (TextUtils.isEmpty(this.uniqueId)) {
            this.uniqueId = UUID.randomUUID().toString();
        }
        return this.uniqueId;
    }

    public final void setUniqueId(String str) {
        Intrinsics.checkNotNullParameter(str, "uniqueId");
        this.uniqueId = str;
    }

    public SharedAlbumRequest(int i) {
        this.source = i;
    }
}
