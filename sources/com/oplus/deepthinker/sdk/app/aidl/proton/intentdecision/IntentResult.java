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

/* compiled from: IntentResult.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0015\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0014H\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005¨\u0006\u001b"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/IntentResult;", "Landroid/os/Parcelable;", "intents", "", "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/Intent;", "(Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "extra", "Landroid/os/Bundle;", "getExtra", "()Landroid/os/Bundle;", "setExtra", "(Landroid/os/Bundle;)V", "", "getIntents", "()Ljava/util/List;", "setIntents", "describeContents", "", "toString", "", "writeToParcel", "", Downloads.Impl.COLUMN_FLAGS, "CREATOR", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class IntentResult implements Parcelable {
    public static final String BUNDLE_KEY_INTENT_RESULT = "intent_result";
    public static final String BUNDLE_KEY_TOP_K_INTENT = "top_k_intent";
    public static final CREATOR CREATOR = new CREATOR(null);
    private Bundle extra;
    private List<Intent> intents = new ArrayList();

    /* compiled from: IntentResult.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\u001d\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/IntentResult$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/IntentResult;", "()V", "BUNDLE_KEY_INTENT_RESULT", "", "BUNDLE_KEY_TOP_K_INTENT", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/IntentResult;", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class CREATOR implements Parcelable.Creator<IntentResult> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private CREATOR() {
        }

        @Override // android.os.Parcelable.Creator
        public IntentResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IntentResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public IntentResult[] newArray(int i) {
            return new IntentResult[i];
        }
    }

    public IntentResult(List<Intent> list) {
        Intrinsics.checkNotNullParameter(list, "intents");
        List<Intent> list2 = list;
        if (!list2.isEmpty()) {
            this.intents.addAll(list2);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final List<Intent> getIntents() {
        return this.intents;
    }

    public final void setExtra(Bundle bundle) {
        this.extra = bundle;
    }

    public final void setIntents(List<Intent> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.intents = list;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("IntentResult{intents = ");
        sb.append(this.intents);
        sb.append(", extra = ");
        return kjd.a(sb, this.extra, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(c95.j(this.intents));
        parcel.writeBundle(this.extra);
    }

    public IntentResult(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String readString = parcel.readString();
        this.extra = parcel.readBundle(IntentResult.class.getClassLoader());
        Type type = new TypeToken<List<? extends Intent>>() { // from class: com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision.IntentResult$special$$inlined$genericType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        List list = (List) c95.c(readString, type);
        if (list != null) {
            getIntents().addAll(list);
        }
    }
}
