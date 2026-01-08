package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: InnerAlbumViewAction.kt */
/* loaded from: classes8.dex */
public final class q1b extends fln {
    public final String b = "InnerAlbumViewAction";

    /* compiled from: InnerAlbumViewAction.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onHandleIntent] startFragment:router://picture3d/picture_fragment";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q1b(ViewGalleryActivity viewGalleryActivity, l6b l6b) {
        super(viewGalleryActivity, l6b);
        Intrinsics.checkNotNullParameter(viewGalleryActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final String b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final boolean d(ka7 ka7, Intent intent) {
        Intrinsics.checkNotNullParameter(ka7, "ensuredIntent");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        f(extras, "router://picture3d/picture_fragment");
        kg8.i(this.b, a.INSTANCE, 2);
        return true;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final void e(l6b l6b) {
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        l6b.a("com.coloros.gallery.action.INNER_ALBUM");
        l6b.c("*/*");
    }
}
