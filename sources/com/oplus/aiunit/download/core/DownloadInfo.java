package com.oplus.aiunit.download.core;

import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/download/core/DownloadInfo;", "", "()V", "fullSize", "", "getFullSize", "()J", "setFullSize", "(J)V", "groupName", "", "getGroupName", "()Ljava/lang/String;", "setGroupName", "(Ljava/lang/String;)V", "offsetSize", "getOffsetSize", "setOffsetSize", "state", "", "getState", "()I", "setState", "(I)V", "toString", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DownloadInfo {
    private long fullSize;
    private long offsetSize;
    private String groupName = "";
    private int state = -1;

    public final long getFullSize() {
        return this.fullSize;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final long getOffsetSize() {
        return this.offsetSize;
    }

    public final int getState() {
        return this.state;
    }

    public final void setFullSize(long j) {
        this.fullSize = j;
    }

    public final void setGroupName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupName = str;
    }

    public final void setOffsetSize(long j) {
        this.offsetSize = j;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DownloadInfo(");
        sb.append(this.groupName);
        sb.append(", ");
        return kj1.a(sb, this.state, ')');
    }
}
