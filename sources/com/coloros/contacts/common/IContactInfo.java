package com.coloros.contacts.common;

/* loaded from: classes5.dex */
public interface IContactInfo extends ItemType {
    String getEmailByIndex(int i);

    int getEmailCount();

    String getName();

    String getPhoneByIndex(int i);

    int getPhoneCount();
}
