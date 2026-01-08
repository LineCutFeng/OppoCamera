package com.oplus.sharealbum.state;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CloudKitSharedState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/sharealbum/state/CloudKitSharedState;", "", "", "code", "I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "SUCCESS", "FAIL", "METADATA_START", "METADATA_END", "IO_UPLOAD", "SPACE_NOT_ENOUGH", "SHARED_FILE_TOO_MANY", IndexProtocol.INDEX_STATE_NO_PERMISSION, "NOT_ATLAS_MEMBER", "SHARED_NETWORK_ERROR", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class CloudKitSharedState extends Enum<CloudKitSharedState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloudKitSharedState[] $VALUES;
    private final int code;
    public static final CloudKitSharedState SUCCESS = new CloudKitSharedState("SUCCESS", 0, 0);
    public static final CloudKitSharedState FAIL = new CloudKitSharedState("FAIL", 1, 100001);
    public static final CloudKitSharedState METADATA_START = new CloudKitSharedState("METADATA_START", 2, 100002);
    public static final CloudKitSharedState METADATA_END = new CloudKitSharedState("METADATA_END", 3, CloudHttpStatusCode.BizFocusServerCode.HTTP_CLIENT_NOT_LOGIN_IN);
    public static final CloudKitSharedState IO_UPLOAD = new CloudKitSharedState("IO_UPLOAD", 4, CloudHttpStatusCode.BizFocusServerCode.HTTP_CLIENT_NOT_ACCEPT_CTA);
    public static final CloudKitSharedState SPACE_NOT_ENOUGH = new CloudKitSharedState("SPACE_NOT_ENOUGH", 5, CloudHttpStatusCode.BizFocusServerCode.HTTP_CLIENT_CLOUD_SHUT_DOWN);
    public static final CloudKitSharedState SHARED_FILE_TOO_MANY = new CloudKitSharedState("SHARED_FILE_TOO_MANY", 6, 360201);
    public static final CloudKitSharedState NO_PERMISSION = new CloudKitSharedState(IndexProtocol.INDEX_STATE_NO_PERMISSION, 7, 360401);
    public static final CloudKitSharedState NOT_ATLAS_MEMBER = new CloudKitSharedState("NOT_ATLAS_MEMBER", 8, 360310);
    public static final CloudKitSharedState SHARED_NETWORK_ERROR = new CloudKitSharedState("SHARED_NETWORK_ERROR", 9, -99999);
    public static final a Companion = new a();

    /* compiled from: CloudKitSharedState.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    private static final /* synthetic */ CloudKitSharedState[] $values() {
        return new CloudKitSharedState[]{SUCCESS, FAIL, METADATA_START, METADATA_END, IO_UPLOAD, SPACE_NOT_ENOUGH, SHARED_FILE_TOO_MANY, NO_PERMISSION, NOT_ATLAS_MEMBER, SHARED_NETWORK_ERROR};
    }

    static {
        CloudKitSharedState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CloudKitSharedState(String str, int i, int i2) {
        this.code = i2;
    }

    public static EnumEntries<CloudKitSharedState> getEntries() {
        return $ENTRIES;
    }

    public static CloudKitSharedState valueOf(String str) {
        return (CloudKitSharedState) Enum.valueOf(CloudKitSharedState.class, str);
    }

    public static CloudKitSharedState[] values() {
        return (CloudKitSharedState[]) $VALUES.clone();
    }
}
