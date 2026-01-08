package com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.c95;
import com.oplus.aiunit.vision.kjd;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppResult.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0015\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0014J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0014H\u0016R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0005R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/AppResult;", "Landroid/os/Parcelable;", "apps", "", "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/AppData;", "(Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "", "getApps", "()Ljava/util/List;", "setApps", "extra", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "describeContents", "", "getAppRecommendTraceId", "", "getAppRecommendVersion", "toString", "", "writeToParcel", "", Downloads.Impl.COLUMN_FLAGS, "CREATOR", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AppResult implements Parcelable {
    public static final String BUNDLE_KEY_APP_RECOMMEND_VERSION = "app_recommend_version";
    public static final String BUNDLE_KEY_APP_RESULT = "app_result";
    public static final String BUNDLE_KEY_TRACE_ID = "app_recommend_trace_id";
    public static final CREATOR CREATOR = new CREATOR(null);
    private List<AppData> apps = new ArrayList();
    private Bundle extra;

    /* compiled from: AppResult.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u001d\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/AppResult$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/AppResult;", "()V", "BUNDLE_KEY_APP_RECOMMEND_VERSION", "", "BUNDLE_KEY_APP_RESULT", "BUNDLE_KEY_TRACE_ID", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/AppResult;", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class CREATOR implements Parcelable.Creator<AppResult> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private CREATOR() {
        }

        @Override // android.os.Parcelable.Creator
        public AppResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AppResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public AppResult[] newArray(int i) {
            return new AppResult[i];
        }
    }

    public AppResult(List<AppData> list) {
        Intrinsics.checkNotNullParameter(list, "apps");
        List<AppData> list2 = list;
        if (!list2.isEmpty()) {
            this.apps.addAll(list2);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getAppRecommendTraceId() {
        long currentTimeMillis = System.currentTimeMillis();
        Bundle bundle = this.extra;
        if (bundle == null) {
            return currentTimeMillis;
        }
        return bundle.getLong(BUNDLE_KEY_TRACE_ID, currentTimeMillis);
    }

    public final int getAppRecommendVersion() {
        Bundle bundle = this.extra;
        if (bundle == null) {
            return 0;
        }
        return bundle.getInt(BUNDLE_KEY_APP_RECOMMEND_VERSION, 0);
    }

    public final List<AppData> getApps() {
        return this.apps;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final void setApps(List<AppData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.apps = list;
    }

    public final void setExtra(Bundle bundle) {
        this.extra = bundle;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("AppResult{apps = ");
        sb.append(this.apps);
        sb.append(", extra = ");
        return kjd.a(sb, this.extra, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(c95.j(this.apps));
        parcel.writeBundle(this.extra);
    }

    public AppResult(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String readString = parcel.readString();
        this.extra = parcel.readBundle(AppResult.class.getClassLoader());
        Type type = new TypeToken<List<? extends AppData>>() { // from class: com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.AppResult$special$$inlined$genericType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        List list = (List) c95.c(readString, type);
        if (list != null) {
            getApps().addAll(list);
        }
    }
}
