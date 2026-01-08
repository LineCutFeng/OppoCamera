package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseAlbumFragment.kt */
/* loaded from: classes8.dex */
public final class cl1 extends Lambda implements Function1<Integer, AutoCloseable> {
    final /* synthetic */ BaseAlbumFragment this$0;

    /* compiled from: BaseAlbumFragment.kt */
    @SourceDebugExtension({"SMAP\nBaseAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$getCacheAppAbility$1$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,2964:1\n29#2:2965\n29#2:2967\n81#3:2966\n81#3:2968\n*S KotlinDebug\n*F\n+ 1 BaseAlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment$getCacheAppAbility$1$1\n*L\n681#1:2965\n682#1:2967\n681#1:2966\n682#1:2968\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, AutoCloseable> {
        final /* synthetic */ int $type;
        final /* synthetic */ BaseAlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, BaseAlbumFragment baseAlbumFragment) {
            super(1);
            this.$type = i;
            this.this$0 = baseAlbumFragment;
        }

        public final AutoCloseable invoke(Integer num) {
            Context context;
            Intrinsics.checkNotNullParameter(num, "it");
            int i = this.$type;
            AutoCloseable autoCloseable = null;
            if (i == 1) {
                Context context2 = this.this$0.getContext();
                if (context2 == null) {
                    return null;
                }
                Context applicationContext = context2.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(g5a.class);
                }
                return (g5a) autoCloseable;
            } else if (i != 2 || (context = this.this$0.getContext()) == null) {
                return null;
            } else {
                Context applicationContext2 = context.getApplicationContext();
                GalleryApplication galleryApplication2 = applicationContext2 instanceof GalleryApplication ? (GalleryApplication) applicationContext2 : null;
                if (galleryApplication2 != null) {
                    autoCloseable = galleryApplication2.a(dka.class);
                }
                return (dka) autoCloseable;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cl1(BaseAlbumFragment baseAlbumFragment) {
        super(1);
        this.this$0 = baseAlbumFragment;
    }

    public static final AutoCloseable invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return (AutoCloseable) function1.invoke(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ AutoCloseable invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final AutoCloseable invoke(int i) {
        BaseAlbumFragment baseAlbumFragment = this.this$0;
        int i2 = BaseAlbumFragment.R1;
        return (AutoCloseable) ((Map) baseAlbumFragment.N1.getValue()).computeIfAbsent(Integer.valueOf(i), new bl1(new a(i, this.this$0), 0));
    }
}
