package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.view.View;
import com.google.android.material.search.SearchView;
import com.oplus.gallery.videoeditorpage.widget.EditTimelineView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedImageView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.StableColorPageAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class cnj implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2914a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cnj(Object obj, int i) {
        this.f2914a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z = false;
        int i = this.f2914a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((SearchView) obj).lambda$setupWithSearchBar$7(view);
                return;
            case 1:
                z8j z8j = (z8j) obj;
                Intrinsics.checkNotNullParameter(z8j, "this$0");
                if (z8j.w) {
                    if (z8j.t > 0) {
                        z = true;
                    }
                    if (z) {
                        ValueAnimator valueAnimator = z8j.l;
                        if (valueAnimator != null) {
                            valueAnimator.end();
                        }
                        z8j.b();
                        return;
                    }
                    return;
                }
                z8j.s = true;
                DialogInterface.OnClickListener onClickListener = z8j.g;
                if (onClickListener != null) {
                    onClickListener.onClick(z8j.b, -2);
                    return;
                }
                return;
            case 2:
                int i2 = EditTimelineView.e0;
                ((EditTimelineView) obj).getClass();
                return;
            default:
                StableColorPageAdapter stableColorPageAdapter = (StableColorPageAdapter) obj;
                Intrinsics.checkNotNullParameter(stableColorPageAdapter, "this$0");
                if (view instanceof DeToolkitCheckedImageView) {
                    DeToolkitCheckedImageView deToolkitCheckedImageView = (DeToolkitCheckedImageView) view;
                    Object tag = deToolkitCheckedImageView.getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                    int intValue = ((Integer) tag).intValue();
                    if (intValue != stableColorPageAdapter.c) {
                        if (!stableColorPageAdapter.A(intValue)) {
                            stableColorPageAdapter.c = intValue;
                            DeToolkitCheckedImageView deToolkitCheckedImageView2 = stableColorPageAdapter.i;
                            if (deToolkitCheckedImageView2 != null) {
                                deToolkitCheckedImageView2.setChecked(false);
                            }
                            stableColorPageAdapter.i = deToolkitCheckedImageView;
                            deToolkitCheckedImageView.setChecked(true);
                        }
                        Function1<? super Integer, Unit> function1 = stableColorPageAdapter.f;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(intValue));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
