package com.oplus.gallery.pictureeditorpage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.xi8;
import com.oplus.aiunit.vision.zya;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.photoeditor.R$layout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryActionTransitActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/GalleryActionTransitActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GalleryActionTransitActivity extends BasePermissionsActivity {

    /* compiled from: GalleryActionTransitActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends zya {
        public final /* synthetic */ GalleryActionTransitActivity b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GalleryActionTransitActivity galleryActionTransitActivity) {
            super(galleryActionTransitActivity);
            this.b = galleryActionTransitActivity;
        }

        @Override // com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
        public final void n() {
            super.n();
            GalleryActionTransitActivity galleryActionTransitActivity = this.b;
            galleryActionTransitActivity.y(0);
            if (galleryActionTransitActivity.v()) {
                galleryActionTransitActivity.t();
            } else {
                galleryActionTransitActivity.J();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.aiunit.vision.gao.b
    public final void E(boolean z) {
        if (z) {
            t();
        } else {
            J();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final Context Z(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context Z = super.Z(context);
        Intrinsics.checkNotNullParameter(this, "activity");
        return Z;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new a(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.picture3d_crop_image);
        if (p7b.b("set-as-wallpaper", false, getIntent())) {
            new a7l.a((Object) this, (Bundle) null, new pkh("router://picture/set_as_wallpaper_activity"), (Integer) null, (Bundle) null, false, false, (Function1) new xi8(this), 250).a();
            finish();
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        i58.e(supportFragmentManager, null, R$id.base_fragment_container, new pkh("router://picture3d/crop_image_fragment"), null, null, null, this, true, null, 0, 825);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }
}
