package com.oppo.gallery3d.app;

import android.os.Bundle;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.R$anim;
import com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity;
import kotlin.Metadata;

/* compiled from: ViewGalleryInner.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oppo/gallery3d/app/ViewGalleryInner;", "Lcom/oplus/gallery/basebiz/viewgallery/ViewGalleryActivity;", "<init>", "()V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ViewGalleryInner extends ViewGalleryActivity {
    @Override // com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity, com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(R$anim.inner_view_gallery_open_enter_anim, 0);
    }
}
