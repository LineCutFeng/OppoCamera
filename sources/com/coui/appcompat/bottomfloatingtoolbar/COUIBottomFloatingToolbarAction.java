package com.coui.appcompat.bottomfloatingtoolbar;

import com.oplus.aiunit.vision.lj2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class COUIBottomFloatingToolbarAction {
    private final COUIBottomFloatingToolbarActionData mActionData;
    private final ActionAnimationListener mAnimationListener;
    private final boolean mDoAnimation;
    private boolean mIsRollbackData;
    private boolean mIsSetRollbackData;
    private final COUIBottomFloatingToolbarActionData mRollbackActionData;

    /* loaded from: classes5.dex */
    public interface ActionAnimationListener {
        void onActionAnimationEnd();

        void onActionAnimationStart();
    }

    /* loaded from: classes5.dex */
    public static class Builder {
        private ActionAnimationListener mAnimationListener;
        private boolean mDoAnimation;
        private int mRemoveGroupId;
        private List<COUIBottomFloatingToolbarItem> mInsertGroupList = new ArrayList();
        private Map<COUIBottomFloatingToolbarItem, Integer> mInsertItemsMap = new LinkedHashMap();
        private List<COUIBottomFloatingToolbarItem> mRemoveItemsList = new ArrayList();
        private List<COUIBottomFloatingToolbarItem> mContentReplaceItemsList = new ArrayList();

        /* access modifiers changed from: private */
        public static /* synthetic */ int lambda$sortByValue$0(Map.Entry entry, Map.Entry entry2) {
            return ((Integer) entry.getValue()).compareTo((Integer) entry2.getValue());
        }

        private void sortByValue(Map<COUIBottomFloatingToolbarItem, Integer> map) {
            if (!map.isEmpty()) {
                ArrayList arrayList = new ArrayList(map.entrySet());
                Collections.sort(arrayList, new lj2(0));
                map.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    map.put((COUIBottomFloatingToolbarItem) entry.getKey(), (Integer) entry.getValue());
                }
            }
        }

        public Builder animate() {
            this.mDoAnimation = true;
            return this;
        }

        public COUIBottomFloatingToolbarAction build() {
            return new COUIBottomFloatingToolbarAction(this);
        }

        public Builder contentReplaceItems(List<COUIBottomFloatingToolbarItem> list) {
            this.mContentReplaceItemsList.addAll(list);
            return this;
        }

        public Builder insertGroup(int i, List<COUIBottomFloatingToolbarItem> list) {
            for (COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem : list) {
                if (cOUIBottomFloatingToolbarItem.getGroupId() == i) {
                    this.mInsertGroupList.add(cOUIBottomFloatingToolbarItem);
                }
            }
            return this;
        }

        public Builder insertItems(Map<COUIBottomFloatingToolbarItem, Integer> map) {
            this.mInsertItemsMap.putAll(map);
            sortByValue(this.mInsertItemsMap);
            return this;
        }

        public Builder removeGroup(int i) {
            this.mRemoveGroupId = i;
            return this;
        }

        public Builder removeItems(List<COUIBottomFloatingToolbarItem> list) {
            this.mRemoveItemsList.addAll(list);
            return this;
        }

        public Builder setActionAnimationListener(ActionAnimationListener actionAnimationListener) {
            this.mAnimationListener = actionAnimationListener;
            return this;
        }
    }

    public void changeActionDataStatus() {
        this.mIsRollbackData = !this.mIsRollbackData;
    }

    public COUIBottomFloatingToolbarActionData getActionData() {
        if (this.mIsRollbackData) {
            return this.mRollbackActionData;
        }
        return this.mActionData;
    }

    public ActionAnimationListener getAnimationListener() {
        return this.mAnimationListener;
    }

    public COUIBottomFloatingToolbarActionData getRollbackActionData() {
        return this.mRollbackActionData;
    }

    public boolean isDoAnimation() {
        return this.mDoAnimation;
    }

    public boolean isSetRollbackData() {
        return this.mIsSetRollbackData;
    }

    public void setSetRollbackData(boolean z) {
        this.mIsSetRollbackData = z;
    }

    private COUIBottomFloatingToolbarAction(Builder builder) {
        COUIBottomFloatingToolbarActionData cOUIBottomFloatingToolbarActionData = new COUIBottomFloatingToolbarActionData();
        this.mActionData = cOUIBottomFloatingToolbarActionData;
        this.mRollbackActionData = new COUIBottomFloatingToolbarActionData();
        cOUIBottomFloatingToolbarActionData.setInsertGroupList(builder.mInsertGroupList);
        cOUIBottomFloatingToolbarActionData.setRemoveGroupId(builder.mRemoveGroupId);
        cOUIBottomFloatingToolbarActionData.setInsertItemsMap(builder.mInsertItemsMap);
        cOUIBottomFloatingToolbarActionData.setRemoveItemsList(builder.mRemoveItemsList);
        cOUIBottomFloatingToolbarActionData.setContentReplaceItemsList(builder.mContentReplaceItemsList);
        this.mDoAnimation = builder.mDoAnimation;
        this.mAnimationListener = builder.mAnimationListener;
    }
}
