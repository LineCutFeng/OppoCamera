package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.LocationManager;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.explorepage.ExplorerTabFragment;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerTabFragment.kt */
/* loaded from: classes8.dex */
public final class zf7 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ConstraintLayout $mapConstraintLayout;
    final /* synthetic */ ImageView $mapImageView;
    final /* synthetic */ ExplorerTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zf7(ConstraintLayout constraintLayout, ExplorerTabFragment explorerTabFragment, ImageView imageView) {
        super(1);
        this.$mapConstraintLayout = constraintLayout;
        this.this$0 = explorerTabFragment;
        this.$mapImageView = imageView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        Intrinsics.checkNotNull(num);
        if (num.intValue() <= 0 || !bq4.e("feature_is_support_map_page", false, 6)) {
            this.$mapConstraintLayout.setVisibility(4);
            return;
        }
        ExplorerTabFragment explorerTabFragment = this.this$0;
        Context requireContext = explorerTabFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        int i = ExplorerTabFragment.q0;
        if (((ContextCompat.checkSelfPermission(requireContext, "android.permission.ACCESS_FINE_LOCATION") == 0) || (ContextCompat.checkSelfPermission(requireContext, "android.permission.ACCESS_COARSE_LOCATION") == 0)) && ((LocationManager) explorerTabFragment.m0.getValue()).isLocationEnabled()) {
            ExplorerTabFragment explorerTabFragment2 = this.this$0;
            if (!explorerTabFragment2.k0) {
                explorerTabFragment2.k0 = true;
                z7c B3 = explorerTabFragment2.B3();
                IMapAbility iMapAbility = B3.f12872a;
                if (iMapAbility != null) {
                    IMapAbility.c.a(iMapAbility, B3.b, true, null, 4);
                }
            }
        } else {
            this.this$0.k0 = false;
            this.$mapImageView.setImageResource(R$drawable.map_entrance);
        }
        this.$mapConstraintLayout.setVisibility(0);
    }
}
