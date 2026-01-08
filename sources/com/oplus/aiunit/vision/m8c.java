package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapTravelTabFragment.kt */
/* loaded from: classes8.dex */
public final class m8c implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MapTravelTabFragment f7078a;
    public final /* synthetic */ RecyclerView b;

    /* compiled from: MapTravelTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $changed;
        final /* synthetic */ MapTravelTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, MapTravelTabFragment mapTravelTabFragment) {
            super(0);
            this.$changed = z;
            this.this$0 = mapTravelTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("initViewPager layoutChanged ");
            sb.append(this.$changed);
            sb.append(", isSliding ");
            MapTravelTabFragment mapTravelTabFragment = this.this$0;
            int i = MapTravelTabFragment.C0;
            fma Z2 = mapTravelTabFragment.Z2();
            sb.append(Z2 != null ? Boolean.valueOf(Z2.h()) : null);
            return sb.toString();
        }
    }

    public m8c(MapTravelTabFragment mapTravelTabFragment, RecyclerView recyclerView) {
        this.f7078a = mapTravelTabFragment;
        this.b = recyclerView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        boolean z2 = true;
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            z = false;
        } else {
            z = true;
        }
        MapTravelTabFragment mapTravelTabFragment = this.f7078a;
        kg8.c("MapTravelTabFragment", 3, new a(z, mapTravelTabFragment));
        if (z) {
            int i9 = MapTravelTabFragment.C0;
            fma Z2 = mapTravelTabFragment.Z2();
            if (Z2 == null || Z2.h()) {
                z2 = false;
            }
            if (z2) {
                mapTravelTabFragment.B3();
                this.b.removeOnLayoutChangeListener(this);
            }
        }
    }
}
