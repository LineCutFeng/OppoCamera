package com.coui.appcompat.chip;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import com.coui.appcompat.chip.COUICheckable;
import com.oplus.aiunit.vision.tg0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@UiThread
/* loaded from: classes5.dex */
public class COUICheckableGroup<T extends COUICheckable<T>> {
    private final Map<Integer, T> mCheckables = new HashMap();
    private final Set<Integer> mCheckedIds = new HashSet();
    private OnCheckedStateChangeListener mOnCheckedStateChangeListener;
    private boolean mSelectionRequired;
    private boolean mSingleSelection;

    /* loaded from: classes5.dex */
    public interface OnCheckedStateChangeListener {
        void onCheckedStateChanged(@NonNull Set<Integer> set);
    }

    private boolean checkInternal(@NonNull COUICheckable<T> cOUICheckable) {
        int id = cOUICheckable.getId();
        if (this.mCheckedIds.contains(Integer.valueOf(id))) {
            return false;
        }
        T t = this.mCheckables.get(Integer.valueOf(getSingleCheckedId()));
        if (t != null) {
            uncheckInternal(t, false);
        }
        boolean add = this.mCheckedIds.add(Integer.valueOf(id));
        if (!cOUICheckable.isChecked()) {
            cOUICheckable.setChecked(true);
        }
        return add;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$addCheckable$0(COUICheckable cOUICheckable, boolean z) {
        if (z) {
            if (!checkInternal(cOUICheckable)) {
                return;
            }
        } else if (!uncheckInternal(cOUICheckable, this.mSelectionRequired)) {
            return;
        }
        onCheckedStateChanged();
    }

    private void onCheckedStateChanged() {
        OnCheckedStateChangeListener onCheckedStateChangeListener = this.mOnCheckedStateChangeListener;
        if (onCheckedStateChangeListener != null) {
            onCheckedStateChangeListener.onCheckedStateChanged(getCheckedIds());
        }
    }

    private boolean uncheckInternal(@NonNull COUICheckable<T> cOUICheckable, boolean z) {
        int id = cOUICheckable.getId();
        if (!this.mCheckedIds.contains(Integer.valueOf(id))) {
            return false;
        }
        if (!z || this.mCheckedIds.size() != 1 || !this.mCheckedIds.contains(Integer.valueOf(id))) {
            boolean remove = this.mCheckedIds.remove(Integer.valueOf(id));
            if (cOUICheckable.isChecked()) {
                cOUICheckable.setChecked(false);
            }
            return remove;
        }
        cOUICheckable.setChecked(true);
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: T extends com.coui.appcompat.chip.COUICheckable<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public void addCheckable(T t) {
        this.mCheckables.put(Integer.valueOf(t.getId()), t);
        if (t.isChecked()) {
            checkInternal(t);
        }
        t.setInternalOnCheckedChangeListener(new tg0(this, 0));
    }

    public void check(@IdRes int i) {
        T t = this.mCheckables.get(Integer.valueOf(i));
        if (t != null && checkInternal(t)) {
            onCheckedStateChanged();
        }
    }

    public void clearCheck() {
        boolean z = !this.mCheckedIds.isEmpty();
        for (T t : this.mCheckables.values()) {
            uncheckInternal(t, false);
        }
        if (z) {
            onCheckedStateChanged();
        }
    }

    @NonNull
    public Set<Integer> getCheckedIds() {
        return new HashSet(this.mCheckedIds);
    }

    @NonNull
    public List<Integer> getCheckedIdsSortedByChildOrder(@NonNull ViewGroup viewGroup) {
        Set<Integer> checkedIds = getCheckedIds();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof COUICheckable) && checkedIds.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    @IdRes
    public int getSingleCheckedId() {
        if (!this.mSingleSelection || this.mCheckedIds.isEmpty()) {
            return -1;
        }
        return this.mCheckedIds.iterator().next().intValue();
    }

    public boolean isSelectionRequired() {
        return this.mSelectionRequired;
    }

    public boolean isSingleSelection() {
        return this.mSingleSelection;
    }

    public void removeCheckable(T t) {
        t.setInternalOnCheckedChangeListener(null);
        this.mCheckables.remove(Integer.valueOf(t.getId()));
        this.mCheckedIds.remove(Integer.valueOf(t.getId()));
    }

    public void setOnCheckedStateChangeListener(@Nullable OnCheckedStateChangeListener onCheckedStateChangeListener) {
        this.mOnCheckedStateChangeListener = onCheckedStateChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.mSelectionRequired = z;
    }

    public void setSingleSelection(boolean z) {
        if (this.mSingleSelection != z) {
            this.mSingleSelection = z;
            clearCheck();
        }
    }

    public void uncheck(@IdRes int i) {
        T t = this.mCheckables.get(Integer.valueOf(i));
        if (t != null && uncheckInternal(t, this.mSelectionRequired)) {
            onCheckedStateChanged();
        }
    }
}
