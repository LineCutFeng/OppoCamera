package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.f6k;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zya;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.api.ISharedAlbumPageDM;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.ShareToCloudAlbumActivity;
import com.support.dialog.R$anim;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareToCloudAlbumActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/ShareToCloudAlbumActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ShareToCloudAlbumActivity extends BaseActivity {
    public static final /* synthetic */ int A = 0;

    /* compiled from: ShareToCloudAlbumActivity.kt */
    /* loaded from: classes9.dex */
    public static final class a extends zya {
        public final /* synthetic */ ShareToCloudAlbumActivity b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ShareToCloudAlbumActivity shareToCloudAlbumActivity) {
            super(shareToCloudAlbumActivity);
            this.b = shareToCloudAlbumActivity;
        }

        @Override // com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
        public final void n() {
            super.n();
            this.b.y(0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new a(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Uri uri = null;
        if (f6k.b(this)) {
            kg8.e("ShareToCloudAlbumActivity", "onCreate show off shelf tip !", null);
            f6k.e(this, new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.z8k
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    int i = ShareToCloudAlbumActivity.A;
                    ShareToCloudAlbumActivity shareToCloudAlbumActivity = ShareToCloudAlbumActivity.this;
                    Intrinsics.checkNotNullParameter(shareToCloudAlbumActivity, "this$0");
                    shareToCloudAlbumActivity.finish();
                    shareToCloudAlbumActivity.overridePendingTransition(0, R$anim.coui_center_dialog_exit);
                }
            });
            return;
        }
        Intent intent = getIntent();
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1173264947) {
                if (hashCode == -58484670 && str.equals("android.intent.action.SEND_MULTIPLE")) {
                    Intent intent2 = getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                    ArrayList<? extends Parcelable> parcelableArrayListExtra = intent2.getParcelableArrayListExtra("android.intent.extra.STREAM");
                    if (parcelableArrayListExtra != null) {
                        ISharedAlbumPageDM k = e01.k();
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("media-uri-list", parcelableArrayListExtra);
                        Unit unit = Unit.INSTANCE;
                        k.f(this, bundle2);
                    }
                }
            } else if (str.equals("android.intent.action.SEND")) {
                Intent intent3 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
                Parcelable parcelableExtra = intent3.getParcelableExtra("android.intent.extra.STREAM");
                if (parcelableExtra instanceof Uri) {
                    uri = (Uri) parcelableExtra;
                }
                if (uri != null) {
                    ArrayList<? extends Parcelable> arrayListOf = CollectionsKt.arrayListOf(uri);
                    ISharedAlbumPageDM k2 = e01.k();
                    Bundle bundle3 = new Bundle();
                    bundle3.putParcelableArrayList("media-uri-list", arrayListOf);
                    Unit unit2 = Unit.INSTANCE;
                    k2.f(this, bundle3);
                }
            }
        }
        finish();
    }
}
