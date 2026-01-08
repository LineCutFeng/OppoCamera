package com.oplus.aiunit.vision;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class f86 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4033a;
    public final /* synthetic */ obe b;

    public /* synthetic */ f86(obe obe, int i) {
        this.f4033a = i;
        this.b = obe;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.f4033a;
        obe obe = this.b;
        switch (i9) {
            case 0:
                r86 r86 = (r86) obe;
                r86.getClass();
                if (i3 != i7 || i != i5 || i4 != i8 || i2 != i6) {
                    r86.E.I();
                    return;
                }
                return;
            default:
                LocationSuggestionFragment locationSuggestionFragment = (LocationSuggestionFragment) obe;
                Intrinsics.checkNotNullParameter(locationSuggestionFragment, "this$0");
                COUIRecyclerView cOUIRecyclerView = locationSuggestionFragment.D;
                if (cOUIRecyclerView == null) {
                    return;
                }
                if (!ViewCompat.isLaidOut(cOUIRecyclerView) || cOUIRecyclerView.isLayoutRequested()) {
                    cOUIRecyclerView.addOnLayoutChangeListener(new LocationSuggestionFragment.a.View$OnLayoutChangeListenerC0994a(i, i3, view));
                    return;
                } else if (i < cOUIRecyclerView.getPaddingLeft() || i3 > cOUIRecyclerView.getRight() - cOUIRecyclerView.getPaddingRight()) {
                    view.setVisibility(4);
                    return;
                } else {
                    view.setVisibility(0);
                    return;
                }
        }
    }
}
