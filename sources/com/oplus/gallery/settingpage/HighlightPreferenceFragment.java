package com.oplus.gallery.settingpage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.if3;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HighlightPreferenceFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/HighlightPreferenceFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHighlightPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HighlightPreferenceFragment.kt\ncom/oplus/gallery/settingpage/HighlightPreferenceFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
/* loaded from: classes10.dex */
public class HighlightPreferenceFragment extends BasePreferenceWithAppbarFragment {
    public RecyclerView.Adapter<?> g;
    public HighlightPreferenceGroupAdapter h;
    public boolean i;
    public boolean j;
    public final HighlightPreferenceFragment$dataSetObserver$1 k = new HighlightPreferenceFragment$dataSetObserver$1(this);

    public final void O1() {
        HighlightPreferenceGroupAdapter highlightPreferenceGroupAdapter;
        View view = getView();
        if (view != null && isAdded() && (highlightPreferenceGroupAdapter = this.h) != null) {
            RecyclerView listView = getListView();
            Intrinsics.checkNotNullParameter(view, "root");
            view.postDelayed(new bl3(3, highlightPreferenceGroupAdapter, listView), 300);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    @SuppressLint({"RestrictedApi"})
    public final void onBindPreferences() {
        if (!this.j) {
            RecyclerView.Adapter<?> adapter = this.g;
            HighlightPreferenceFragment$dataSetObserver$1 highlightPreferenceFragment$dataSetObserver$1 = this.k;
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(highlightPreferenceFragment$dataSetObserver$1);
            }
            RecyclerView.Adapter<?> adapter2 = getListView().getAdapter();
            this.g = adapter2;
            if (adapter2 != null) {
                adapter2.registerAdapterDataObserver(highlightPreferenceFragment$dataSetObserver$1);
            }
            this.j = true;
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        if (bundle != null) {
            z = bundle.getBoolean("android:preference_highlighted");
        } else {
            z = this.i;
        }
        this.i = z;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, androidx.preference.PreferenceFragmentCompat
    public final RecyclerView.Adapter<?> onCreateAdapter(PreferenceScreen preferenceScreen) {
        String str;
        Intent intent;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString(":settings:fragment_args_key");
        } else {
            str = null;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            intent = activity.getIntent();
        } else {
            intent = null;
        }
        if (TextUtils.isEmpty(str) && intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                str = extras.getString(":settings:fragment_args_key");
            } else {
                str = null;
            }
        }
        if3.b("[onCreateAdapter] key : ", str, "HighlightPreferenceFragment", null);
        if (preferenceScreen != null) {
            this.h = new HighlightPreferenceGroupAdapter(preferenceScreen, str, this.i, this.d);
        }
        HighlightPreferenceGroupAdapter highlightPreferenceGroupAdapter = this.h;
        Intrinsics.checkNotNull(highlightPreferenceGroupAdapter, "null cannot be cast to non-null type com.oplus.gallery.settingpage.HighlightPreferenceGroupAdapter");
        return highlightPreferenceGroupAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        O1();
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        HighlightPreferenceGroupAdapter highlightPreferenceGroupAdapter = this.h;
        if (highlightPreferenceGroupAdapter != null) {
            bundle.putBoolean("android:preference_highlighted", highlightPreferenceGroupAdapter.b);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    @SuppressLint({"RestrictedApi"})
    public final void onUnbindPreferences() {
        if (this.j) {
            RecyclerView.Adapter<?> adapter = this.g;
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.k);
            }
            this.g = null;
            this.j = false;
        }
    }
}
