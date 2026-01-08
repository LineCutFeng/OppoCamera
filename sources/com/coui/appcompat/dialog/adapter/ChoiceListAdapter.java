package com.coui.appcompat.dialog.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.support.dialog.R$id;

/* loaded from: classes5.dex */
public class ChoiceListAdapter extends BaseAdapter {
    private boolean[] mCheckBoxStates;
    private Context mContext;
    private boolean[] mDisableStatus;
    private Drawable[] mDrawables;
    private int[] mIcons;
    private boolean mIsBottom;
    private boolean mIsMultiChoice;
    private boolean mIsTop;
    private CharSequence[] mItems;
    private int mLayoutResId;
    private MaxCheckedListener mMaxCheckedListener;
    private int mMaxCheckedNum;
    private MultiChoiceItemClickListener mMultiChoiceItemClickListener;
    private CharSequence[] mSummaries;

    /* loaded from: classes5.dex */
    public interface MaxCheckedListener {
        void maxCheckedNotice(int i);
    }

    /* loaded from: classes5.dex */
    public interface MultiChoiceItemClickListener {
        void onClick(int i, boolean z);
    }

    /* loaded from: classes5.dex */
    public static class ViewHolder {
        COUICheckBox checkBox;
        ImageView divider;
        ImageView icon;
        TextView itemText;
        RadioButton radioButton;
        FrameLayout radioLayout;
        TextView summaryText;
        LinearLayout textLayout;
    }

    public ChoiceListAdapter(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean z) {
        this(context, i, charSequenceArr, charSequenceArr2, zArr, null, z);
    }

    /* access modifiers changed from: private */
    public int getCheckedNum() {
        int i = 0;
        for (boolean z : this.mCheckBoxStates) {
            if (z) {
                i++;
            }
        }
        return i;
    }

    private void initCheckboxStates(boolean[] zArr) {
        for (int i = 0; i < zArr.length; i++) {
            boolean[] zArr2 = this.mCheckBoxStates;
            if (i < zArr2.length) {
                zArr2[i] = zArr[i];
            } else {
                return;
            }
        }
    }

    private void initCheckboxStatesDisable(boolean[] zArr) {
        for (int i = 0; i < zArr.length; i++) {
            boolean[] zArr2 = this.mDisableStatus;
            if (i < zArr2.length) {
                zArr2[i] = zArr[i];
            } else {
                return;
            }
        }
    }

    private void setPaddingBottom(View view, int i) {
        if (view != null) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
        }
    }

    public boolean[] getCheckBoxStates() {
        return this.mCheckBoxStates;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        CharSequence[] charSequenceArr = this.mItems;
        if (charSequenceArr == null) {
            return 0;
        }
        return charSequenceArr.length;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return (long) i;
    }

    public MultiChoiceItemClickListener getMultiChoiceItemClickListener() {
        return this.mMultiChoiceItemClickListener;
    }

    public CharSequence getSummary(int i) {
        CharSequence[] charSequenceArr = this.mSummaries;
        if (charSequenceArr != null && i < charSequenceArr.length) {
            return charSequenceArr[i];
        }
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        int i2;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = LayoutInflater.from(this.mContext).inflate(this.mLayoutResId, viewGroup, false);
            viewHolder.icon = (ImageView) view2.findViewById(R$id.alertdialog_choice_icon);
            viewHolder.textLayout = (LinearLayout) view2.findViewById(R$id.text_layout);
            viewHolder.itemText = (TextView) view2.findViewById(16908308);
            viewHolder.summaryText = (TextView) view2.findViewById(R$id.summary_text2);
            viewHolder.divider = (ImageView) view2.findViewById(R$id.item_divider);
            if (this.mIsMultiChoice) {
                viewHolder.checkBox = (COUICheckBox) view2.findViewById(R$id.checkbox);
            } else {
                viewHolder.radioLayout = (FrameLayout) view2.findViewById(R$id.radio_layout);
                viewHolder.radioButton = (RadioButton) view2.findViewById(R$id.radio_button);
            }
            if (this.mDisableStatus[i]) {
                viewHolder.itemText.setEnabled(false);
                viewHolder.summaryText.setEnabled(false);
                if (this.mIsMultiChoice) {
                    viewHolder.checkBox.setEnabled(false);
                } else {
                    viewHolder.radioButton.setEnabled(false);
                }
                view2.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.dialog.adapter.ChoiceListAdapter.1
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view3, MotionEvent motionEvent) {
                        return true;
                    }
                });
            }
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        if (this.mIsMultiChoice) {
            if (this.mCheckBoxStates[i]) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            viewHolder.checkBox.setState(i2);
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.dialog.adapter.ChoiceListAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    View findViewById = view3.findViewById(R$id.checkbox);
                    boolean z = true;
                    if (findViewById instanceof COUICheckBox) {
                        COUICheckBox cOUICheckBox = (COUICheckBox) findViewById;
                        if (cOUICheckBox.getState() == 2) {
                            cOUICheckBox.setState(0);
                            ChoiceListAdapter.this.mCheckBoxStates[i] = false;
                        } else if (ChoiceListAdapter.this.mMaxCheckedNum <= 0 || ChoiceListAdapter.this.mMaxCheckedNum > ChoiceListAdapter.this.getCheckedNum()) {
                            cOUICheckBox.setState(2);
                            ChoiceListAdapter.this.mCheckBoxStates[i] = true;
                        } else if (ChoiceListAdapter.this.mMaxCheckedListener != null) {
                            ChoiceListAdapter.this.mMaxCheckedListener.maxCheckedNotice(ChoiceListAdapter.this.mMaxCheckedNum);
                        }
                        if (ChoiceListAdapter.this.mMultiChoiceItemClickListener != null) {
                            MultiChoiceItemClickListener multiChoiceItemClickListener = ChoiceListAdapter.this.mMultiChoiceItemClickListener;
                            int i3 = i;
                            if (cOUICheckBox.getState() != 2) {
                                z = false;
                            }
                            multiChoiceItemClickListener.onClick(i3, z);
                        }
                    } else if (findViewById instanceof CheckBox) {
                        CheckBox checkBox = (CheckBox) findViewById;
                        checkBox.setChecked(!checkBox.isChecked());
                        if (ChoiceListAdapter.this.mMultiChoiceItemClickListener != null) {
                            ChoiceListAdapter.this.mMultiChoiceItemClickListener.onClick(i, checkBox.isChecked());
                        }
                    }
                }
            });
        } else {
            viewHolder.radioButton.setChecked(this.mCheckBoxStates[i]);
        }
        CharSequence item = getItem(i);
        CharSequence summary = getSummary(i);
        viewHolder.itemText.setText(item);
        if (TextUtils.isEmpty(summary)) {
            viewHolder.summaryText.setVisibility(8);
        } else {
            viewHolder.summaryText.setVisibility(0);
            viewHolder.summaryText.setText(summary);
        }
        if (viewHolder.divider != null) {
            if (getCount() == 1 || i == getCount() - 1) {
                viewHolder.divider.setVisibility(8);
            } else {
                viewHolder.divider.setVisibility(0);
            }
        }
        int[] iArr = this.mIcons;
        if (iArr == null || i >= iArr.length) {
            Drawable[] drawableArr = this.mDrawables;
            if (drawableArr == null || i >= drawableArr.length) {
                viewHolder.icon.setVisibility(8);
            } else {
                Drawable drawable = drawableArr[i];
                if (drawable != null) {
                    viewHolder.icon.setVisibility(0);
                    viewHolder.icon.setImageDrawable(drawable);
                } else {
                    viewHolder.icon.setVisibility(8);
                }
            }
        } else {
            Drawable drawable2 = AppCompatResources.getDrawable(this.mContext, iArr[i]);
            if (drawable2 != null) {
                viewHolder.icon.setVisibility(0);
                viewHolder.icon.setImageDrawable(drawable2);
            } else {
                viewHolder.icon.setVisibility(8);
            }
        }
        return view2;
    }

    public void setCheckboxState(int i, int i2, @NonNull ListView listView) {
        View childAt;
        COUICheckBox cOUICheckBox;
        boolean z;
        int firstVisiblePosition = i2 - listView.getFirstVisiblePosition();
        if (firstVisiblePosition >= 0 && (childAt = listView.getChildAt(firstVisiblePosition)) != null) {
            ViewHolder viewHolder = (ViewHolder) childAt.getTag();
            if (this.mIsMultiChoice && (cOUICheckBox = viewHolder.checkBox) != null) {
                cOUICheckBox.setState(i);
                boolean[] zArr = this.mCheckBoxStates;
                if (i == 2) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[i2] = z;
            }
        }
    }

    public void setDrawables(Drawable[] drawableArr) {
        this.mDrawables = drawableArr;
    }

    public void setIcons(int[] iArr) {
        this.mIcons = iArr;
    }

    public void setIsBottom(boolean z) {
        this.mIsBottom = z;
    }

    public void setIsTop(boolean z) {
        this.mIsTop = z;
    }

    public void setMaxCheckedListener(MaxCheckedListener maxCheckedListener) {
        this.mMaxCheckedListener = maxCheckedListener;
    }

    public void setMultiChoiceItemClickListener(MultiChoiceItemClickListener multiChoiceItemClickListener) {
        this.mMultiChoiceItemClickListener = multiChoiceItemClickListener;
    }

    public ChoiceListAdapter(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean[] zArr2, boolean z) {
        this(context, i, charSequenceArr, charSequenceArr2, zArr, zArr2, z, 0);
    }

    @Override // android.widget.Adapter
    public CharSequence getItem(int i) {
        CharSequence[] charSequenceArr = this.mItems;
        if (charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[i];
    }

    public ChoiceListAdapter(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, boolean[] zArr, boolean[] zArr2, boolean z, int i2) {
        this.mIsTop = false;
        this.mIsBottom = false;
        this.mContext = context;
        this.mLayoutResId = i;
        this.mItems = charSequenceArr;
        this.mSummaries = charSequenceArr2;
        this.mIsMultiChoice = z;
        this.mCheckBoxStates = new boolean[charSequenceArr.length];
        if (zArr != null) {
            initCheckboxStates(zArr);
        }
        this.mDisableStatus = new boolean[this.mItems.length];
        if (zArr2 != null) {
            initCheckboxStatesDisable(zArr2);
        }
        this.mMaxCheckedNum = i2;
    }

    public ChoiceListAdapter(Context context, int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2) {
        this(context, i, charSequenceArr, charSequenceArr2, null, false);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return i;
    }
}
