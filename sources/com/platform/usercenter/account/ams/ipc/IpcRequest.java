package com.platform.usercenter.account.ams.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.dmp.sdk.BusinessConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpcRequest.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0010H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/IpcRequest;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "basicInfo", "", "getBasicInfo", "()Ljava/lang/String;", "setBasicInfo", "(Ljava/lang/String;)V", "paramsJson", "getParamsJson", "setParamsJson", BusinessConstants.REQUEST_TYPE, "", "getRequestType", "()I", "setRequestType", "(I)V", "traceId", "getTraceId", "setTraceId", "describeContents", "writeToParcel", "", Downloads.Impl.COLUMN_FLAGS, "CREATOR", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class IpcRequest implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private String basicInfo;
    private String paramsJson;
    private int requestType;
    private String traceId;

    /* compiled from: IpcRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/platform/usercenter/account/ams/ipc/IpcRequest$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/platform/usercenter/account/ams/ipc/IpcRequest;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/platform/usercenter/account/ams/ipc/IpcRequest;", "account-service-ipc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class CREATOR implements Parcelable.Creator<IpcRequest> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private CREATOR() {
        }

        @Override // android.os.Parcelable.Creator
        public IpcRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IpcRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public IpcRequest[] newArray(int i) {
            return new IpcRequest[i];
        }
    }

    public IpcRequest() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getBasicInfo() {
        return this.basicInfo;
    }

    public final String getParamsJson() {
        return this.paramsJson;
    }

    public final int getRequestType() {
        return this.requestType;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final void setBasicInfo(String str) {
        this.basicInfo = str;
    }

    public final void setParamsJson(String str) {
        this.paramsJson = str;
    }

    public final void setRequestType(int i) {
        this.requestType = i;
    }

    public final void setTraceId(String str) {
        this.traceId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.requestType);
        parcel.writeString(this.basicInfo);
        parcel.writeString(this.paramsJson);
        parcel.writeString(this.traceId);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public IpcRequest(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.requestType = parcel.readInt();
        this.basicInfo = parcel.readString();
        this.paramsJson = parcel.readString();
        this.traceId = parcel.readString();
    }
}
