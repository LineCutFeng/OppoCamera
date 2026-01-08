package com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.customer.feedback.sdk.model.RequestData;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.c95;
import com.oplus.aiunit.vision.kjd;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelResult.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0012H\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0004¨\u0006\u0019"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelResult;", "Landroid/os/Parcelable;", RequestData.TYPE_MODEL, "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelInfo;", "(Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelInfo;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "extra", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "getModel", "()Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelInfo;", "setModel", "describeContents", "", "toString", "", "writeToParcel", "", Downloads.Impl.COLUMN_FLAGS, "CREATOR", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ModelResult implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private Bundle extra;
    private ModelInfo model;

    /* compiled from: ModelResult.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelResult$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelResult;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelResult;", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class CREATOR implements Parcelable.Creator<ModelResult> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private CREATOR() {
        }

        @Override // android.os.Parcelable.Creator
        public ModelResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ModelResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ModelResult[] newArray(int i) {
            return new ModelResult[i];
        }
    }

    public ModelResult(ModelInfo modelInfo) {
        Intrinsics.checkNotNullParameter(modelInfo, RequestData.TYPE_MODEL);
        this.model = modelInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final ModelInfo getModel() {
        return this.model;
    }

    public final void setExtra(Bundle bundle) {
        this.extra = bundle;
    }

    public final void setModel(ModelInfo modelInfo) {
        this.model = modelInfo;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("ModelResult{model = ");
        sb.append(this.model);
        sb.append(", extra = ");
        return kjd.a(sb, this.extra, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(c95.j(this.model));
        parcel.writeBundle(this.extra);
    }

    public ModelResult(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String readString = parcel.readString();
        this.extra = parcel.readBundle(ModelResult.class.getClassLoader());
        Type type = new TypeToken<ModelInfo>() { // from class: com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.ModelResult$special$$inlined$genericType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        this.model = (ModelInfo) c95.c(readString, type);
    }
}
