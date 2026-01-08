package com.coloros.contacts.common;

import java.util.ArrayList;

/* loaded from: classes5.dex */
public class RetList extends ArrayList<ItemType> {
    private static final long serialVersionUID = 1;

    public RetList(ArrayList<ItemType> arrayList) {
        clear();
        addAll(arrayList);
    }

    public void addItem(ItemType itemType) {
        add(itemType);
    }

    public void addItemList(ArrayList<ItemType> arrayList) {
        addAll(arrayList);
    }

    public int getCount() {
        return size();
    }

    public ItemType getItemTypeByIndex(int i) {
        if (i < size() && i >= 0) {
            ItemType itemType = get(i);
            if (itemType instanceof ItemType) {
                return itemType;
            }
        }
        return null;
    }

    public RetList() {
        clear();
    }
}
