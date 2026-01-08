package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuEditActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuEditActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuEditActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuEditActionRule$taskManageAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1799:1\n29#2:1800\n81#3:1801\n*S KotlinDebug\n*F\n+ 1 PhotoMenuEditActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuEditActionRule$taskManageAbility$2\n*L\n232#1:1800\n232#1:1801\n*E\n"})
/* loaded from: classes8.dex */
public final class u8g extends Lambda implements Function0<eoa> {
    final /* synthetic */ x6g this$0;

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[taskManageAbility]init taskManageAbility failed , taskManageAbility is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u8g(x6g x6g) {
        super(0);
        this.this$0 = x6g;
    }

    @Override // kotlin.jvm.functions.Function0
    public final eoa invoke() {
        Context applicationContext = this.this$0.l.getApplicationContext();
        AutoCloseable autoCloseable = null;
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa == null) {
            kg8.x("PhotoMenuEditActionRule", 3, a.INSTANCE);
        }
        return eoa;
    }
}
