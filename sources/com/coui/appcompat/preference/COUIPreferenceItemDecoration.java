package com.coui.appcompat.preference;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes5.dex */
public class COUIPreferenceItemDecoration extends COUIRecyclerView.COUIDividerItemDecoration {
    private PreferenceScreen mPreferenceScreen;
    private final int[] mItemLocation = new int[2];
    private final int[] mChildLocation = new int[2];

    public COUIPreferenceItemDecoration(Context context, @NonNull PreferenceScreen preferenceScreen) {
        super(context);
        this.mPreferenceScreen = preferenceScreen;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
    public int getDividerInsetEnd(RecyclerView recyclerView, int i) {
        if (this.mPreferenceScreen == null) {
            return super.getDividerInsetEnd(recyclerView, i);
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof PreferenceGroupAdapter) {
            View childAt = recyclerView.getChildAt(i);
            Preference item = ((PreferenceGroupAdapter) adapter).getItem(recyclerView.getChildAdapterPosition(childAt));
            if (item != null && (item instanceof COUIRecyclerView.ICOUIDividerDecorationInterface)) {
                boolean z = true;
                if (childAt.getLayoutDirection() != 1) {
                    z = false;
                }
                COUIRecyclerView.ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (COUIRecyclerView.ICOUIDividerDecorationInterface) item;
                View dividerEndAlignView = iCOUIDividerDecorationInterface.getDividerEndAlignView();
                if (dividerEndAlignView == null) {
                    return iCOUIDividerDecorationInterface.getDividerEndInset();
                }
                childAt.getLocationInWindow(this.mItemLocation);
                dividerEndAlignView.getLocationInWindow(this.mChildLocation);
                if (z) {
                    return (dividerEndAlignView.getPaddingEnd() + this.mChildLocation[0]) - this.mItemLocation[0];
                }
                return (childAt.getWidth() + this.mItemLocation[0]) - ((dividerEndAlignView.getWidth() + this.mChildLocation[0]) - dividerEndAlignView.getPaddingEnd());
            }
        }
        return super.getDividerInsetStart(recyclerView, i);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
    public int getDividerInsetStart(RecyclerView recyclerView, int i) {
        if (this.mPreferenceScreen == null) {
            return super.getDividerInsetStart(recyclerView, i);
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof PreferenceGroupAdapter) {
            View childAt = recyclerView.getChildAt(i);
            Preference item = ((PreferenceGroupAdapter) adapter).getItem(recyclerView.getChildAdapterPosition(childAt));
            if (item != null && (item instanceof COUIRecyclerView.ICOUIDividerDecorationInterface)) {
                boolean z = true;
                if (childAt.getLayoutDirection() != 1) {
                    z = false;
                }
                COUIRecyclerView.ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (COUIRecyclerView.ICOUIDividerDecorationInterface) item;
                View dividerStartAlignView = iCOUIDividerDecorationInterface.getDividerStartAlignView();
                if (dividerStartAlignView == null) {
                    return iCOUIDividerDecorationInterface.getDividerStartInset();
                }
                childAt.getLocationInWindow(this.mItemLocation);
                dividerStartAlignView.getLocationInWindow(this.mChildLocation);
                if (z) {
                    return (childAt.getWidth() + this.mItemLocation[0]) - ((dividerStartAlignView.getWidth() + this.mChildLocation[0]) - dividerStartAlignView.getPaddingStart());
                }
                return (dividerStartAlignView.getPaddingStart() + this.mChildLocation[0]) - this.mItemLocation[0];
            }
        }
        return super.getDividerInsetStart(recyclerView, i);
    }

    public PreferenceScreen getPreferenceScreen() {
        return this.mPreferenceScreen;
    }

    public void onDestroy() {
        this.mPreferenceScreen = null;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
    public boolean shouldDrawDivider(RecyclerView recyclerView, int i) {
        Preference item;
        if (this.mPreferenceScreen == null) {
            return false;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (!(adapter instanceof PreferenceGroupAdapter) || (item = ((PreferenceGroupAdapter) adapter).getItem(recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i)))) == null || !(item instanceof COUIRecyclerView.ICOUIDividerDecorationInterface)) {
            return false;
        }
        return ((COUIRecyclerView.ICOUIDividerDecorationInterface) item).drawDivider();
    }
}
