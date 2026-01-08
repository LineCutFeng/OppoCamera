package com.coloros.contacts.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class GroupParcelable extends CommonInfo implements IGroupInfo {
    public static final Parcelable.Creator<GroupParcelable> CREATOR = new a();
    private boolean mChecked = false;
    private ArrayList<IContactInfo> mContactsList = new ArrayList<>();
    private long mId;
    private String mName;

    /* loaded from: classes5.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            GroupParcelable groupParcelable = new GroupParcelable();
            groupParcelable.setGroupID(parcel.readLong());
            groupParcelable.setGroupName(parcel.readString());
            groupParcelable.addContactsList(parcel.createTypedArrayList(this));
            return groupParcelable;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new GroupParcelable[i];
        }
    }

    public GroupParcelable() {
        super(1);
    }

    public void addContact(IContactInfo iContactInfo) {
        this.mContactsList.add(iContactInfo);
    }

    public void addContactsList(ArrayList<IContactInfo> arrayList) {
        this.mContactsList.addAll(arrayList);
    }

    @Override // com.coloros.contacts.common.CommonInfo, android.os.Parcelable
    public int describeContents() {
        super.describeContents();
        return 0;
    }

    public boolean getChecked() {
        return this.mChecked;
    }

    @Override // com.coloros.contacts.common.IGroupInfo
    public IContactInfo getContactByIndex(int i, int i2) {
        if (i2 >= this.mContactsList.size() || i2 < 0) {
            return null;
        }
        return this.mContactsList.get(i2);
    }

    @Override // com.coloros.contacts.common.IGroupInfo
    public long getGroupID() {
        return this.mId;
    }

    @Override // com.coloros.contacts.common.IGroupInfo
    public int getGroupMembersCount() {
        return this.mContactsList.size();
    }

    @Override // com.coloros.contacts.common.IGroupInfo
    public String getGroupName() {
        return this.mName;
    }

    public void setChecked(boolean z) {
        this.mChecked = z;
    }

    public void setGroupID(long j) {
        this.mId = j;
    }

    public void setGroupName(String str) {
        this.mName = str;
    }

    @Override // com.coloros.contacts.common.CommonInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.mId);
        parcel.writeString(this.mName);
        parcel.writeTypedList(this.mContactsList);
    }
}
