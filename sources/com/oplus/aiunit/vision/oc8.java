package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.activity.FullyDrawnReporter;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import com.oplus.gallery.basebiz.dfm.IPictureEditorRouterRegister;
import com.oplus.gallery.basebiz.dfm.PluginName;
import com.oplus.gallery.basebiz.sidepane.PageLayoutDisabledAdjust;
import com.oplus.gallery.cshot_page.ui.section.cshotindicatorsection.CShotIndicatorSection;
import com.oplus.gallery.phoneclonepage.br.iosgallery.RecoveryIOSGalleryDataHelper;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photopagerindicator.PhotoPagerIndicator;
import com.oplus.gallery.pictureeditorpage.PhotoEditModule;
import com.oplus.tbl.exoplayer2.source.dash.DashMediaSource;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class oc8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7981a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oc8(Object obj, int i) {
        this.f7981a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.f7981a;
        Object obj = this.b;
        switch (i) {
            case 0:
                FullyDrawnReporter.reportRunnable$lambda$2((FullyDrawnReporter) obj);
                return;
            case 1:
                SidePaneLayout sidePaneLayout = (SidePaneLayout) obj;
                int i2 = SidePaneFragment.X0;
                Intrinsics.checkNotNullParameter(sidePaneLayout, "$this_apply");
                sidePaneLayout.r();
                return;
            case 2:
                epe.a((PageLayoutDisabledAdjust) obj);
                return;
            case 3:
                CShotIndicatorSection cShotIndicatorSection = (CShotIndicatorSection) obj;
                Intrinsics.checkNotNullParameter(cShotIndicatorSection, "this$0");
                PhotoPagerIndicator photoPagerIndicator = cShotIndicatorSection.d;
                if (photoPagerIndicator != null) {
                    int i3 = cShotIndicatorSection.D().Y().f.f;
                    PhotoPagerIndicator.a aVar = photoPagerIndicator.h;
                    aVar.getClass();
                    aVar.b = PhotoPagerIndicator.b.SCROLL_FROM_INDICATOR;
                    aVar.f15232a.c(i3);
                    return;
                }
                return;
            case 4:
                RecoveryIOSGalleryDataHelper.f14308a.e((File) obj);
                return;
            case 5:
                PhotoEditModule photoEditModule = (PhotoEditModule) obj;
                Intrinsics.checkNotNullParameter(photoEditModule, "this$0");
                photoEditModule.getClass();
                if (!zdh.a(IPictureEditorRouterRegister.class)) {
                    zdh.b(IPictureEditorRouterRegister.class);
                }
                aea aea = (aea) vgd.b.getValue();
                Application application = photoEditModule.f15340a;
                String resourceEntryName = application.getResources().getResourceEntryName(R$drawable.classic_double_reverse1);
                Intrinsics.checkNotNull(resourceEntryName);
                String pluginName = PluginName.PICTURE_EDITOR.getPluginName();
                Intrinsics.checkNotNullParameter(application, "context");
                Intrinsics.checkNotNullParameter(resourceEntryName, "resourceEntryName");
                Intrinsics.checkNotNullParameter(pluginName, "pluginName");
                Integer valueOf = Integer.valueOf(application.getResources().getIdentifier(resourceEntryName, "drawable", application.getPackageName()));
                boolean z2 = false;
                if (valueOf.intValue() == 0) {
                    if (pluginName.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = true;
                    }
                }
                if (!z2) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    valueOf.intValue();
                    if (application.getResources().getIdentifier(resourceEntryName, "drawable", application.getPackageName() + FilenameUtils.EXTENSION_SEPARATOR + pluginName) != 0) {
                        ghd.f4585a = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                DashMediaSource.b((DashMediaSource) obj);
                return;
        }
    }
}
