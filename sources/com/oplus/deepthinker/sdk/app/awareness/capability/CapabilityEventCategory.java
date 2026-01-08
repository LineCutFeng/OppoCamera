package com.oplus.deepthinker.sdk.app.awareness.capability;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CapabilityEventCategory.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0011\b\b\u0018\u0000 %2\u00020\u0001:\u0001&B\u0019\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\"\u0010$J\u0016\u0010\u0005\u001a\u00020\u0004*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\f\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0002J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0013\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0006HÆ\u0001J\t\u0010\u0017\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/CapabilityEventCategory;", "Landroid/os/Parcelable;", "Landroid/os/Bundle;", "other", "", "checkEquals", "", "calHashCode", "Landroid/os/Parcel;", "parcel", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "", "equals", "hashCode", "component1", "component2", "eventId", "eventMode", "copy", "", "toString", "I", "getEventId", "()I", "getEventMode", "capabilityArgs", "Landroid/os/Bundle;", "getCapabilityArgs", "()Landroid/os/Bundle;", "setCapabilityArgs", "(Landroid/os/Bundle;)V", "<init>", "(II)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes7.dex */
public final class CapabilityEventCategory implements Parcelable {
    public static final int CAPABILITY_EVENT_MODE_OPTIONAL = 1;
    public static final int CAPABILITY_EVENT_MODE_REQUIRED = 2;
    public static final a CREATOR = new a();
    private static final int HASH_NUM = 31;
    private Bundle capabilityArgs;
    private final int eventId;
    private final int eventMode;

    /* compiled from: CapabilityEventCategory.kt */
    /* loaded from: classes7.dex */
    public static final class a implements Parcelable.Creator<CapabilityEventCategory> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CapabilityEventCategory createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CapabilityEventCategory(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final CapabilityEventCategory[] newArray(int i) {
            return new CapabilityEventCategory[i];
        }
    }

    public CapabilityEventCategory(int i, int i2) {
        this.eventId = i;
        this.eventMode = i2;
    }

    private final int calHashCode(Bundle bundle) {
        int i;
        int i2 = 1;
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            int i3 = i2 * 31;
            if (obj == null) {
                i = 0;
            } else {
                i = obj.hashCode();
            }
            i2 = i3 + i;
        }
        return i2;
    }

    private final boolean checkEquals(Bundle bundle, Bundle bundle2) {
        boolean z;
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<String> keySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "this.keySet()");
        linkedHashSet.addAll(keySet);
        Set<String> keySet2 = bundle2.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet2, "other.keySet()");
        linkedHashSet.addAll(keySet2);
        Iterator it = linkedHashSet.iterator();
        do {
            z = true;
            if (!it.hasNext()) {
                return true;
            }
            String str = (String) it.next();
            if (!bundle.containsKey(str) || !bundle2.containsKey(str)) {
                break;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle) && !checkEquals((Bundle) obj, (Bundle) obj2)) {
                return false;
            }
            if (obj == null && obj2 != null) {
                return false;
            }
            if (obj == null || obj.equals(obj2)) {
                z = false;
                continue;
            }
        } while (!z);
        return false;
    }

    public static /* synthetic */ CapabilityEventCategory copy$default(CapabilityEventCategory capabilityEventCategory, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = capabilityEventCategory.eventId;
        }
        if ((i3 & 2) != 0) {
            i2 = capabilityEventCategory.eventMode;
        }
        return capabilityEventCategory.copy(i, i2);
    }

    public final int component1() {
        return this.eventId;
    }

    public final int component2() {
        return this.eventMode;
    }

    public final CapabilityEventCategory copy(int i, int i2) {
        return new CapabilityEventCategory(i, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        boolean z;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapabilityEventCategory)) {
            return false;
        }
        CapabilityEventCategory capabilityEventCategory = (CapabilityEventCategory) obj;
        if (capabilityEventCategory.eventId != this.eventId) {
            return false;
        }
        Bundle bundle = capabilityEventCategory.capabilityArgs;
        if (!(bundle == null && this.capabilityArgs == null)) {
            if (bundle != null && !checkEquals(bundle, this.capabilityArgs)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return false;
            }
        }
        return true;
    }

    public final Bundle getCapabilityArgs() {
        return this.capabilityArgs;
    }

    public final int getEventId() {
        return this.eventId;
    }

    public final int getEventMode() {
        return this.eventMode;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int a2 = l65.a(this.eventId, 31, 31);
        Bundle bundle = this.capabilityArgs;
        if (bundle == null) {
            i = 0;
        } else {
            i = calHashCode(bundle);
        }
        return a2 + i;
    }

    public final void setCapabilityArgs(Bundle bundle) {
        this.capabilityArgs = bundle;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("CapabilityEventCategory(eventId=");
        sb.append(this.eventId);
        sb.append(", eventMode=");
        return kj1.a(sb, this.eventMode, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.eventId);
        parcel.writeInt(this.eventMode);
        parcel.writeBundle(this.capabilityArgs);
    }

    public /* synthetic */ CapabilityEventCategory(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? 2 : i2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public CapabilityEventCategory(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.capabilityArgs = parcel.readBundle(CapabilityEventCategory.class.getClassLoader());
    }
}
