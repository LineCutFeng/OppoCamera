package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.support.appcompat.R$attr;
import com.support.tips.R$id;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecycleAlbumEncryptBinding.kt */
@SourceDebugExtension({"SMAP\nRecycleAlbumEncryptBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleAlbumEncryptBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/RecycleAlbumEncryptBinding\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,179:1\n29#2:180\n29#2:182\n81#3:181\n81#3:183\n*S KotlinDebug\n*F\n+ 1 RecycleAlbumEncryptBinding.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/RecycleAlbumEncryptBinding\n*L\n132#1:180\n165#1:182\n132#1:181\n165#1:183\n*E\n"})
/* loaded from: classes8.dex */
public final class sji {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9959a;
    public final LifecycleCoroutineScope b;
    public tki c;

    public sji(Context context, LifecycleCoroutineScope lifecycleCoroutineScope) {
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "lifecycleScope");
        this.f9959a = context;
        this.b = lifecycleCoroutineScope;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static final void a(sji sji) {
        GalleryApplication galleryApplication;
        Object obj;
        Context context = sji.f9959a;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(yla.class);
            } else {
                obj = th;
            }
            yla yla = (yla) obj;
            if (yla != null) {
                try {
                    yla.B6();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
        }
    }

    public final void b(boolean z) {
        COUIDefaultTopTips cOUIDefaultTopTips;
        int i;
        int i2;
        int i3;
        tki tki = this.c;
        if (tki != null && (cOUIDefaultTopTips = tki.d) != null) {
            if (z) {
                i = R$drawable.recycle_password_button;
            } else {
                i = R$drawable.recycle_password_button_disable;
            }
            cOUIDefaultTopTips.setStartIcon(ResourcesCompat.getDrawable(cOUIDefaultTopTips.getResources(), i, cOUIDefaultTopTips.getContext().getTheme()));
            Context context = cOUIDefaultTopTips.getContext();
            if (z) {
                i2 = R$attr.couiColorLabelSecondary;
            } else {
                i2 = R$attr.couiColorLabelTertiary;
            }
            cOUIDefaultTopTips.setTipsTextColor(COUIContextUtil.getAttrColor(context, i2));
            Context context2 = cOUIDefaultTopTips.getContext();
            if (z) {
                i3 = R$attr.couiColorLabelTheme;
            } else {
                i3 = R$attr.couiColorDisable;
            }
            int attrColor = COUIContextUtil.getAttrColor(context2, i3);
            cOUIDefaultTopTips.setNegativeButtonColor(attrColor);
            cOUIDefaultTopTips.setPositiveButtonColor(attrColor);
            if (tki.g == null) {
                tki.g = cOUIDefaultTopTips.findViewById(R$id.action);
            }
            if (tki.h == null) {
                tki.h = cOUIDefaultTopTips.findViewById(R$id.ignore);
            }
            View view = tki.g;
            if (view != null) {
                view.setEnabled(z);
            }
            View view2 = tki.h;
            if (view2 != null) {
                view2.setEnabled(z);
            }
        }
    }

    public final void c(boolean z) {
        ViewGroup viewGroup;
        int i;
        tki tki = this.c;
        if (tki != null && (viewGroup = tki.c) != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
            kg8.i("RecycleHeadViewDataBinding", new wki(z), 2);
        }
    }
}
