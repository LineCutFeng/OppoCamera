package com.oplus.gallery.pictureeditorpage.picture;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PictureExtendActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/picture/PictureExtendActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PictureExtendActivity extends BaseActivity {
    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.main_activity_picture_extend);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        String g = p7b.g(intent, "key_id");
        String g2 = p7b.g(intent, "key_title");
        String g3 = p7b.g(intent, "key_model_type");
        Intrinsics.checkNotNull(g);
        Intrinsics.checkNotNull(g3);
        AlbumViewData albumViewData = new AlbumViewData(g, 0, g3, true, 0, 0, g2, null, null, null, null, null, 0, 8064, null);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int i = R$id.base_fragment_container;
        pkh pkh = new pkh("router://main/album_fragment");
        String cls = BaseAlbumFragment.class.toString();
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("albumViewData.key", albumViewData);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
        int[] iArr = BaseFragment.B;
        Intrinsics.checkNotNull(supportFragmentManager);
        Intrinsics.checkNotNull(cls);
        i58.e(supportFragmentManager, 1, i, pkh, cls, null, bundle2, this, true, iArr, 0, 528);
    }
}
