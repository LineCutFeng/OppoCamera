package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.preference.ListPreferenceDialogFragmentCompat;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.version.COUIVersionUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.support.appcompat.R$drawable;
import com.support.dialog.R$style;
import com.support.preference.R$bool;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$layout;

/* loaded from: classes5.dex */
public class COUIActivityDialogFragment extends ListPreferenceDialogFragmentCompat {
    private int mClickedDialogEntryIndex;
    private AppCompatDialog mDialog;

    /* loaded from: classes5.dex */
    public static class CheckedItemAdapter extends ArrayAdapter<CharSequence> {
        public CheckedItemAdapter(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return (long) i;
        }

        @Override // android.widget.Adapter, android.widget.BaseAdapter
        public boolean hasStableIds() {
            return true;
        }
    }

    /* access modifiers changed from: private */
    public COUIActivityDialogPreference getListPreference() {
        return (COUIActivityDialogPreference) getPreference();
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            try {
                return context.getApplicationContext().getResources().getDimensionPixelSize(identifier);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return -1;
    }

    private View getStatusBarView(Context context) {
        int statusBarHeight = getStatusBarHeight(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, statusBarHeight));
        return imageView;
    }

    public static COUIActivityDialogFragment newInstance(String str) {
        COUIActivityDialogFragment cOUIActivityDialogFragment = new COUIActivityDialogFragment();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        cOUIActivityDialogFragment.setArguments(bundle);
        return cOUIActivityDialogFragment;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        final AnonymousClass1 r13 = new AppCompatDialog(getActivity(), R$style.Theme_COUI_ActivityDialog) { // from class: com.coui.appcompat.preference.COUIActivityDialogFragment.1
            @Override // android.app.Dialog, android.view.Window.Callback
            public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
                if (menuItem.getItemId() != 16908332) {
                    return super.onMenuItemSelected(i2, menuItem);
                }
                dismiss();
                return true;
            }
        };
        this.mDialog = r13;
        if (r13.getWindow() != null) {
            Window window = r13.getWindow();
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(1024);
            window.setStatusBarColor(0);
            int systemUiVisibility = decorView.getSystemUiVisibility();
            int oSVersionCode = COUIVersionUtil.getOSVersionCode();
            boolean z = getResources().getBoolean(R$bool.list_status_white_enabled);
            if (oSVersionCode >= 6 || oSVersionCode == 0) {
                window.addFlags(Integer.MIN_VALUE);
                if (COUIDarkModeUtil.isNightMode(r13.getContext())) {
                    i = systemUiVisibility & -8193 & -17;
                } else if (!z) {
                    i = systemUiVisibility | 8192;
                } else {
                    i = systemUiVisibility | 256;
                }
                decorView.setSystemUiVisibility(i);
            }
        }
        View inflate = LayoutInflater.from(getActivity()).inflate(R$layout.coui_preference_listview, (ViewGroup) null);
        COUIToolbar cOUIToolbar = (COUIToolbar) inflate.findViewById(R$id.toolbar);
        cOUIToolbar.setNavigationIcon(ContextCompat.getDrawable(cOUIToolbar.getContext(), R$drawable.coui_back_arrow));
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.preference.COUIActivityDialogFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                COUIActivityDialogFragment.this.mDialog.dismiss();
            }
        });
        final AppBarLayout appBarLayout = (AppBarLayout) inflate.findViewById(R$id.abl);
        final ListView listView = (ListView) inflate.findViewById(R$id.coui_preference_listview);
        View findViewById = inflate.findViewById(R$id.divider_line);
        if (getResources().getBoolean(R$bool.is_dialog_preference_immersive)) {
            findViewById.setVisibility(8);
        }
        ViewCompat.setNestedScrollingEnabled(listView, true);
        View statusBarView = getStatusBarView(appBarLayout.getContext());
        appBarLayout.addView(statusBarView, 0, statusBarView.getLayoutParams());
        appBarLayout.post(new Runnable() { // from class: com.coui.appcompat.preference.COUIActivityDialogFragment.3
            @Override // java.lang.Runnable
            public void run() {
                if (COUIActivityDialogFragment.this.isAdded()) {
                    int dimensionPixelSize = COUIActivityDialogFragment.this.getResources().getDimensionPixelSize(R$dimen.support_preference_listview_margin_top) + appBarLayout.getMeasuredHeight();
                    View view = new View(appBarLayout.getContext());
                    view.setVisibility(4);
                    view.setLayoutParams(new AbsListView.LayoutParams(-1, dimensionPixelSize));
                    listView.addHeaderView(view);
                }
            }
        });
        if (getListPreference() != null) {
            this.mClickedDialogEntryIndex = getListPreference().findIndexOfValue(getListPreference().getValue());
            cOUIToolbar.setTitle(getListPreference().getDialogTitle());
            listView.setAdapter((ListAdapter) new CheckedItemAdapter(getActivity(), R$layout.coui_preference_listview_item, R$id.checkedtextview, getListPreference().getEntries()) { // from class: com.coui.appcompat.preference.COUIActivityDialogFragment.4
                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public View getView(final int i2, View view, ViewGroup viewGroup) {
                    View view2 = super.getView(i2, view, viewGroup);
                    if (i2 == COUIActivityDialogFragment.this.mClickedDialogEntryIndex) {
                        ListView listView2 = listView;
                        listView2.setItemChecked(listView2.getHeaderViewsCount() + i2, true);
                    }
                    View findViewById2 = view2.findViewById(R$id.item_divider);
                    int count = getCount();
                    if (findViewById2 != null) {
                        if (count == 1 || i2 == count - 1) {
                            findViewById2.setVisibility(8);
                        } else {
                            findViewById2.setVisibility(0);
                        }
                    }
                    view2.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.preference.COUIActivityDialogFragment.4.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view3) {
                            COUIActivityDialogFragment.this.mClickedDialogEntryIndex = i2;
                            COUIActivityDialogFragment.this.onClick(null, -1);
                            r13.dismiss();
                        }
                    });
                    COUICardListHelper.setItemCardBackground(view2, COUICardListHelper.getPositionInGroup(COUIActivityDialogFragment.this.getListPreference().getEntries().length, i2));
                    return view2;
                }
            });
        }
        listView.setChoiceMode(1);
        r13.setContentView(inflate);
        return r13;
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public void onDialogClosed(boolean z) {
        COUIActivityDialogPreference listPreference = getListPreference();
        if (z && this.mClickedDialogEntryIndex >= 0) {
            String charSequence = getListPreference().getEntryValues()[this.mClickedDialogEntryIndex].toString();
            if (listPreference.callChangeListener(charSequence)) {
                listPreference.setValue(charSequence);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getPreference() == null) {
            dismiss();
        }
    }
}
