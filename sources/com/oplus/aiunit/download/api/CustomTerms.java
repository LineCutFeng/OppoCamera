package com.oplus.aiunit.download.api;

import android.os.Bundle;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dR$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\t¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/download/api/CustomTerms;", "", "()V", "aliasName", "", "getAliasName$annotations", "getAliasName", "()Ljava/lang/String;", "setAliasName", "(Ljava/lang/String;)V", "complete", "getComplete", "setComplete", "description", "getDescription", "setDescription", "downloadRetry", "getDownloadRetry", "setDownloadRetry", "downloading", "getDownloading", "setDownloading", "installRetry", "getInstallRetry", "setInstallRetry", "title", "getTitle", "setTitle", "fillBody", "Landroid/os/Bundle;", TtmlNode.TAG_BODY, "Companion", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CustomTerms {
    public static final Companion Companion = new Companion(null);
    private String aliasName = "";
    private String title = "";
    private String description = "";
    private String downloadRetry = "";
    private String installRetry = "";
    private String downloading = "";
    private String complete = "";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/download/api/CustomTerms$Companion;", "", "()V", "buildTerms", "Lcom/oplus/aiunit/download/api/CustomTerms;", TtmlNode.TAG_BODY, "Landroid/os/Bundle;", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final CustomTerms buildTerms(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, TtmlNode.TAG_BODY);
            CustomTerms customTerms = new CustomTerms();
            String string = bundle.getString(DownloadRequest.PARAM_KEY_DOWNLOAD_ALIAS_NAME, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            customTerms.setAliasName(string);
            String string2 = bundle.getString(DownloadRequest.PARAM_KEY_DOWNLOAD_TITLE, "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            customTerms.setTitle(string2);
            String string3 = bundle.getString(DownloadRequest.PARAM_KEY_DOWNLOAD_DESCRIPTION, "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            customTerms.setDescription(string3);
            String string4 = bundle.getString(DownloadRequest.PARAM_KEY_DOWNLOAD_FAIL_RETRY, "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            customTerms.setDownloadRetry(string4);
            String string5 = bundle.getString(DownloadRequest.PARAM_KEY_DOWNLOAD_INSTALL_FAIL_RETRY, "");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            customTerms.setInstallRetry(string5);
            String string6 = bundle.getString(DownloadRequest.PARAM_KEY_DOWNLOAD_DOWNLOADING, "");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            customTerms.setDownloading(string6);
            String string7 = bundle.getString(DownloadRequest.PARAM_KEY_DOWNLOAD_COMPLETE, "");
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            customTerms.setComplete(string7);
            return customTerms;
        }
    }

    @JvmStatic
    public static final CustomTerms buildTerms(Bundle bundle) {
        return Companion.buildTerms(bundle);
    }

    public final Bundle fillBody(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, TtmlNode.TAG_BODY);
        bundle.putString(DownloadRequest.PARAM_KEY_DOWNLOAD_ALIAS_NAME, this.aliasName);
        bundle.putString(DownloadRequest.PARAM_KEY_DOWNLOAD_TITLE, this.title);
        bundle.putString(DownloadRequest.PARAM_KEY_DOWNLOAD_DESCRIPTION, this.description);
        bundle.putString(DownloadRequest.PARAM_KEY_DOWNLOAD_FAIL_RETRY, this.downloadRetry);
        bundle.putString(DownloadRequest.PARAM_KEY_DOWNLOAD_INSTALL_FAIL_RETRY, this.installRetry);
        bundle.putString(DownloadRequest.PARAM_KEY_DOWNLOAD_DOWNLOADING, this.downloading);
        bundle.putString(DownloadRequest.PARAM_KEY_DOWNLOAD_COMPLETE, this.complete);
        return bundle;
    }

    public final String getAliasName() {
        return this.aliasName;
    }

    public final String getComplete() {
        return this.complete;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDownloadRetry() {
        return this.downloadRetry;
    }

    public final String getDownloading() {
        return this.downloading;
    }

    public final String getInstallRetry() {
        return this.installRetry;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAliasName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aliasName = str;
    }

    public final void setComplete(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.complete = str;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setDownloadRetry(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadRetry = str;
    }

    public final void setDownloading(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloading = str;
    }

    public final void setInstallRetry(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.installRetry = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    @Deprecated(message = "不再使用")
    public static /* synthetic */ void getAliasName$annotations() {
    }
}
