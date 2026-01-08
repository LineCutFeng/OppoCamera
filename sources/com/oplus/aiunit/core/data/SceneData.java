package com.oplus.aiunit.core.data;

import android.os.Bundle;
import com.oplus.aiunit.vision.mu7;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u0010H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/core/data/SceneData;", "", "()V", "downloadType", "Lcom/oplus/aiunit/core/data/DownloadType;", "getDownloadType", "()Lcom/oplus/aiunit/core/data/DownloadType;", "setDownloadType", "(Lcom/oplus/aiunit/core/data/DownloadType;)V", "fullDownloadSize", "", "getFullDownloadSize", "()J", "setFullDownloadSize", "(J)V", "sceneName", "", "getSceneName", "()Ljava/lang/String;", "setSceneName", "(Ljava/lang/String;)V", "support", "", "getSupport", "()I", "setSupport", "(I)V", "build", "bundle", "Landroid/os/Bundle;", "toString", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SceneData {
    private long fullDownloadSize;
    private int support;
    private String sceneName = "";
    private DownloadType downloadType = DownloadType.DOWNLOAD_NONE;

    public final SceneData build(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString(ParamsKt.PARAM_KEY_SCENE_NAME, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.sceneName = string;
        this.support = bundle.getInt(ParamsKt.PARAM_KEY_SCENE_SUPPORT, 0);
        this.downloadType = DownloadType.Companion.find(bundle.getInt(ParamsKt.PARAM_KEY_SCENE_DOWNLOAD_TYPE, 0));
        this.fullDownloadSize = bundle.getLong(ParamsKt.PARAM_KEY_SCENE_DOWNLOAD_SIZE, 0);
        return this;
    }

    public final DownloadType getDownloadType() {
        return this.downloadType;
    }

    public final long getFullDownloadSize() {
        return this.fullDownloadSize;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final int getSupport() {
        return this.support;
    }

    public final void setDownloadType(DownloadType downloadType) {
        Intrinsics.checkNotNullParameter(downloadType, "<set-?>");
        this.downloadType = downloadType;
    }

    public final void setFullDownloadSize(long j) {
        this.fullDownloadSize = j;
    }

    public final void setSceneName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sceneName = str;
    }

    public final void setSupport(int i) {
        this.support = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SceneData(");
        sb.append(this.sceneName);
        sb.append(", ");
        sb.append(this.support);
        sb.append(", ");
        sb.append(this.downloadType);
        sb.append(", ");
        return mu7.a(sb, this.fullDownloadSize, ')');
    }
}
