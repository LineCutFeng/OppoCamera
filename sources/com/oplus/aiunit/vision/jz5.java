package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DynamicMapCover.kt */
@SourceDebugExtension({"SMAP\nDynamicMapCover.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicMapCover.kt\ncom/oplus/gallery/albumsetpage/map/DynamicMapCover$canDynamicMapCover$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,439:1\n29#2:440\n81#3:441\n*S KotlinDebug\n*F\n+ 1 DynamicMapCover.kt\ncom/oplus/gallery/albumsetpage/map/DynamicMapCover$canDynamicMapCover$2\n*L\n98#1:440\n98#1:441\n*E\n"})
/* loaded from: classes8.dex */
public final class jz5 extends Lambda implements Function0<Boolean> {
    public static final jz5 INSTANCE = new jz5();

    /* compiled from: DynamicMapCover.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$result = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "canDynamicMapCover " + this.$result;
        }
    }

    public jz5() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean x6;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
        IMapAbility iMapAbility = (IMapAbility) (galleryApplication != null ? galleryApplication.a(IMapAbility.class) : th);
        if (iMapAbility != null) {
            try {
                x6 = iMapAbility.x6();
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            x6 = false;
        }
        kg8.c("DynamicMapCover", 3, new a(x6));
        return Boolean.valueOf(x6);
    }
}
