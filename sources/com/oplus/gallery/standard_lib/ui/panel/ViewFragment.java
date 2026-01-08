package com.oplus.gallery.standard_lib.ui.panel;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.oplus.aiunit.vision.nf5;
import com.oplus.aiunit.vision.rf5;

/* loaded from: classes10.dex */
public class ViewFragment extends Fragment {
    public a d;
    public View e = null;

    /* loaded from: classes10.dex */
    public interface a {
    }

    public ViewFragment() {
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ViewGroup viewGroup2;
        a aVar = this.d;
        if (aVar != null) {
            this.e = ((rf5) ((nf5) aVar).f7574a).i;
        } else {
            this.e = super.onCreateView(layoutInflater, viewGroup, bundle);
        }
        View view = this.e;
        if (!(view == null || (viewGroup2 = (ViewGroup) view.getParent()) == null)) {
            viewGroup2.removeView(this.e);
        }
        return this.e;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.d = null;
    }

    public ViewFragment(nf5 nf5) {
        this.d = nf5;
    }
}
