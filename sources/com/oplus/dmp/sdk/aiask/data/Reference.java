package com.oplus.dmp.sdk.aiask.data;

import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Reference.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/dmp/sdk/aiask/data/Reference;", "Lcom/oplus/dmp/sdk/aiask/data/AbsHighlight;", "dataType", "Lcom/oplus/dmp/sdk/aiask/data/QueryScope;", SearchProtocol.DOC_ID_FIELD_NAME, "", "originMetadata", "", "(Lcom/oplus/dmp/sdk/aiask/data/QueryScope;ILjava/lang/String;)V", "getDataType", "()Lcom/oplus/dmp/sdk/aiask/data/QueryScope;", "getDocID", "()I", "getOriginMetadata", "()Ljava/lang/String;", "setOriginMetadata", "(Ljava/lang/String;)V", "aiask_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class Reference extends AbsHighlight {
    private final QueryScope dataType;
    private final int docID;
    private String originMetadata;

    public /* synthetic */ Reference(QueryScope queryScope, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(queryScope, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? "" : str);
    }

    public final QueryScope getDataType() {
        return this.dataType;
    }

    public int getDocID() {
        return this.docID;
    }

    public final String getOriginMetadata() {
        return this.originMetadata;
    }

    public final void setOriginMetadata(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originMetadata = str;
    }

    public Reference(QueryScope queryScope, int i, String str) {
        Intrinsics.checkNotNullParameter(queryScope, "dataType");
        Intrinsics.checkNotNullParameter(str, "originMetadata");
        this.dataType = queryScope;
        this.docID = i;
        this.originMetadata = str;
    }
}
