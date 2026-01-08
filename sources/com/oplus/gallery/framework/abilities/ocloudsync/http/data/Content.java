package com.oplus.gallery.framework.abilities.ocloudsync.http.data;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudAtlasInviteData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/Content;", "", "userId", "", "content", "Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/InternalContent;", "(Ljava/lang/String;Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/InternalContent;)V", "getContent", "()Lcom/oplus/gallery/framework/abilities/ocloudsync/http/data/InternalContent;", "getUserId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class Content {
    @SerializedName("content")
    private final InternalContent content;
    @SerializedName("userId")
    private final String userId;

    public Content(String str, InternalContent internalContent) {
        Intrinsics.checkNotNullParameter(str, "userId");
        Intrinsics.checkNotNullParameter(internalContent, "content");
        this.userId = str;
        this.content = internalContent;
    }

    public static /* synthetic */ Content copy$default(Content content, String str, InternalContent internalContent, int i, Object obj) {
        if ((i & 1) != 0) {
            str = content.userId;
        }
        if ((i & 2) != 0) {
            internalContent = content.content;
        }
        return content.copy(str, internalContent);
    }

    public final String component1() {
        return this.userId;
    }

    public final InternalContent component2() {
        return this.content;
    }

    public final Content copy(String str, InternalContent internalContent) {
        Intrinsics.checkNotNullParameter(str, "userId");
        Intrinsics.checkNotNullParameter(internalContent, "content");
        return new Content(str, internalContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Content)) {
            return false;
        }
        Content content = (Content) obj;
        if (Intrinsics.areEqual(this.userId, content.userId) && Intrinsics.areEqual(this.content, content.content)) {
            return true;
        }
        return false;
    }

    public final InternalContent getContent() {
        return this.content;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return this.content.hashCode() + (this.userId.hashCode() * 31);
    }

    public String toString() {
        return "Content(userId=" + this.userId + ", content=" + this.content + ')';
    }
}
