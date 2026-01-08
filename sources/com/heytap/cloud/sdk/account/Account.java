package com.heytap.cloud.sdk.account;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes6.dex */
public class Account implements Parcelable {
    public static final String ACCOUNT_NAME_HEYTAP = "heytap";
    public static final String ACCOUNT_TYPE_HEYTAP = "heytap";
    public static final Parcelable.Creator<Account> CREATOR = new a();
    public static final int HASH_REFACTOR1 = 17;
    public static final int HASH_REFACTOR2 = 31;
    private static final int HIDE_MIDDLE_INFO_LEN2 = 2;
    private static final int HIDE_MIDDLE_INFO_LEN3 = 3;
    private final String mName;
    private final String mToken;
    private final String mType;

    /* loaded from: classes6.dex */
    public static class a implements Parcelable.Creator<Account> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Account createFromParcel(Parcel parcel) {
            return new Account(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final Account[] newArray(int i) {
            return new Account[i];
        }
    }

    public Account(String str, String str2) {
        this(str, str2, "");
    }

    private static String hideMiddleInfo(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length > 3) {
            return (str.charAt(1) + str.charAt(0)) + "***" + str.charAt(length - 2) + str.charAt(length - 1);
        } else if (length == 2 || length == 3) {
            return str.charAt(0) + "***" + str.charAt(length - 1);
        } else if (length == 1) {
            return str.concat("***");
        } else {
            return "";
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Account)) {
            return false;
        }
        Account account = (Account) obj;
        if (!this.mName.equals(account.mName) || !this.mType.equals(account.mType)) {
            return false;
        }
        return true;
    }

    public String getName() {
        return this.mName;
    }

    public String getToken() {
        return this.mToken;
    }

    public String getType() {
        return this.mType;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return this.mType.hashCode() + nl.b(this.mName, 527, 31);
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("Account {name=");
        sb.append(hideMiddleInfo(this.mName));
        sb.append(", type=");
        sb.append(this.mType);
        sb.append(", token=");
        return vdo.a(sb, hideMiddleInfo(this.mToken), "}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mName);
        parcel.writeString(this.mType);
        parcel.writeString(this.mToken);
    }

    public Account(String str, String str2, String str3) {
        str = TextUtils.isEmpty(str) ? "heytap" : str;
        str2 = TextUtils.isEmpty(str2) ? "heytap" : str2;
        this.mName = str;
        this.mType = str2;
        this.mToken = str3;
    }

    public Account(Parcel parcel) {
        this.mName = parcel.readString();
        this.mType = parcel.readString();
        this.mToken = parcel.readString();
    }
}
