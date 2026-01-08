package com.oplus.aiunit.vision;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import com.coui.appcompat.material.navigation.NavigationBarView;
import com.google.android.material.search.SearchBar;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.rtb;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photo_page.viewmodel.dataloading.e2;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.dataloading.y1;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSpliterator;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class uij implements AccessibilityManagerCompat.TouchExplorationStateChangeListener, fel.a, haa, e2.a, Toolbar.OnMenuItemClickListener, rtb.c, NvsStreamingContext.SeekingCallback, NavigationBarView.OnItemSelectedListener, bkl, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10827a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uij(Object obj, int i) {
        this.f10827a = i;
        this.b = obj;
    }

    public final void a(a.d dVar) {
        a aVar = (a) this.b;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(dVar, "it");
        a.c cVar = aVar.b;
        if (cVar != null) {
            j jVar = (j) ((xrd) cVar).f12239a;
            Intrinsics.checkNotNullParameter(jVar, "this$0");
            Intrinsics.checkNotNullParameter(dVar, "reloadType");
            jVar.getClass();
            j.y("performReload." + dVar, new y1(jVar, dVar));
        }
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) this.b;
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        integratePermissionManager.l();
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.c4.invoke$lambda$0((jle) this.b);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        int i = this.f10827a;
        Object obj = this.b;
        switch (i) {
            case 8:
                return mt4.b((String) obj);
            default:
                return ((IOSpliterator) obj).trySplit();
        }
    }

    @Override // com.oplus.aiunit.vision.rtb.c
    public final void i() {
        WatermarkPersonalizedEditSection.i.invoke$lambda$2$lambda$1$lambda$0((WatermarkPersonalizedEditSection) this.b);
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        ial ial = (ial) this.b;
        int i = ial.v;
        Intrinsics.checkNotNullParameter(ial, "this$0");
        ial.c(menuItem);
        return true;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarView.OnItemSelectedListener
    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        ((qt6) this.b).onNavigationItemSelected(menuItem);
        return true;
    }

    @Override // com.meicam.sdk.NvsStreamingContext.SeekingCallback
    public final void onSeekingTimelinePosition(NvsTimeline nvsTimeline, long j) {
        r6e r6e = (r6e) this.b;
        Intrinsics.checkNotNullParameter(r6e, "this$0");
        kg8.b("OliveVideoEngine", 3, "[onSeeking] position=" + j);
        r6e.getClass();
    }

    @Override // androidx.core.view.accessibility.AccessibilityManagerCompat.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        ((SearchBar) this.b).lambda$new$0(z);
    }
}
