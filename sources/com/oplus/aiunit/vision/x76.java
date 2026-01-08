package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import com.oplus.gallery.albumsetpage.R$drawable;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.CoverLoadState;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditShortcutUtils.kt */
@SourceDebugExtension({"SMAP\nEditShortcutUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutUtils.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/utils/EditShortcutUtils\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,303:1\n29#2:304\n81#3:305\n*S KotlinDebug\n*F\n+ 1 EditShortcutUtils.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/utils/EditShortcutUtils\n*L\n128#1:304\n128#1:305\n*E\n"})
/* loaded from: classes8.dex */
public final class x76 implements oaa {
    public static final hw5 b(Context context, int i, vm0 vm0, StyleData styleData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm0, "thumbnailDispatcher");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        Drawable drawable = AppCompatResources.getDrawable(context, i);
        if (drawable == null) {
            return null;
        }
        return vm0.j(drawable, styleData);
    }

    @JvmStatic
    public static final hw5 c(Context context, AlbumViewData albumViewData, vm0 vm0, StyleData styleData) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm0, "thumbnailDispatcher");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        if (albumViewData == null) {
            return null;
        }
        int albumId = albumViewData.getAlbumId();
        if (albumId == pr4.u()) {
            i = R$drawable.cover_safe_box;
        } else if (albumId == pr4.f()) {
            i = R$drawable.cover_photo_clean;
        } else if (albumId == pr4.s()) {
            i = R$drawable.cover_recycle_bin;
        } else {
            i = 0;
        }
        if (i == 0) {
            return null;
        }
        return b(context, i, vm0, styleData);
    }

    public static final void d(BaseFragment baseFragment, int i, View view, float f, float f2) {
        String str;
        Bundle bundle;
        pkh pkh;
        View view2;
        View rootView;
        Resources resources;
        if (baseFragment != null) {
            Context context = baseFragment.getContext();
            Bitmap bitmap = null;
            if (context == null || (resources = context.getResources()) == null) {
                str = null;
            } else {
                str = resources.getString(R$string.main_title_card_case);
            }
            int[] iArr = new int[2];
            if (!(!baseFragment.i2() || (view2 = baseFragment.getView()) == null || (rootView = view2.getRootView()) == null)) {
                rootView.getLocationOnScreen(iArr);
            }
            pkh pkh2 = new pkh("router://main/card_case_fragment");
            int[] iArr2 = thj.n;
            Bundle bundle2 = new Bundle();
            String fue = t1l.G1.toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, true);
            Unit unit = Unit.INSTANCE;
            bundle2.putParcelable("albumViewData.key", new AlbumViewData(fue, 0, "/Local/CardCaseAlbum", true, 0, i, str, null, null, null, null, bundle3, pr4.e(), VideoUtils.VIDEO_RESOLUTION_1920, null));
            if (view != null) {
                SlotView slotView = (SlotView) view.findViewById(R$id.base_album_set_item);
                bundle = bundle2;
                pkh = pkh2;
                TriggerViewRectGetter triggerViewRectGetter = new TriggerViewRectGetter(view, iArr, f2, false, 8, null);
                float D = s58.D(slotView, f);
                if (slotView != null) {
                    bitmap = zln.e(slotView, 0, 3);
                }
                s58.L(bundle, triggerViewRectGetter, D, bitmap);
            } else {
                bundle = bundle2;
                pkh = pkh2;
            }
            BaseFragment.D2(baseFragment, null, 0, pkh, null, null, bundle, iArr2, 27);
        }
    }

    @JvmStatic
    public static final CoverLoadState e(AlbumViewData albumViewData) {
        String str;
        Object obj;
        Bundle supportedAbilities;
        CoverLoadState coverLoadState = null;
        if (albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null) {
            str = null;
        } else {
            str = supportedAbilities.getString("supportCoverLoadState");
        }
        if (str == null) {
            str = "";
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(CoverLoadState.valueOf(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m105isFailureimpl(obj)) {
            coverLoadState = obj;
        }
        return coverLoadState;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final EditGroupType f(EditGroupType editGroupType, AlbumViewData albumViewData) {
        String str;
        EditGroupType editGroupType2;
        Bundle supportedAbilities;
        Intrinsics.checkNotNullParameter(editGroupType, "defaultType");
        if (albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null) {
            str = null;
        } else {
            str = supportedAbilities.getString(AlbumViewData.SUPPORT_GROUP_TYPE);
        }
        if (str == null) {
            str = "";
        }
        try {
            Result.Companion companion = Result.Companion;
            editGroupType2 = Result.m99constructorimpl(EditGroupType.valueOf(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            editGroupType2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(editGroupType2);
        if (r0 != null) {
            kg8.m("EditShortcutUtils", 3, r0, w76.INSTANCE);
        }
        if (!Result.m105isFailureimpl(editGroupType2)) {
            editGroupType = editGroupType2;
        }
        return editGroupType;
    }

    @JvmStatic
    public static final boolean h(AlbumViewData albumViewData) {
        Bundle supportedAbilities;
        if (albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null || !supportedAbilities.getBoolean(AlbumViewData.SUPPORT_IS_ADDED)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void i(Context context, AlbumViewData albumViewData) {
        Integer num;
        int intValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        int albumId = albumViewData.getAlbumId();
        if (albumId == pr4.u()) {
            num = Integer.valueOf(R$string.main_title_safe_box);
        } else if (albumId == pr4.f()) {
            num = Integer.valueOf(R$string.main_title_photo_clean);
        } else if (albumId == pr4.s()) {
            num = Integer.valueOf(R$string.main_title_recycle);
        } else {
            num = null;
        }
        if (num != null && (intValue = num.intValue()) > 0) {
            albumViewData.setTitle(context.getString(intValue));
        }
    }

    @JvmStatic
    public static final void j(AlbumViewData albumViewData, EditGroupType editGroupType, boolean z) {
        Bundle supportedAbilities;
        Bundle supportedAbilities2;
        Bundle supportedAbilities3;
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        if (!(albumViewData == null || (supportedAbilities3 = albumViewData.getSupportedAbilities()) == null)) {
            supportedAbilities3.putString(AlbumViewData.SUPPORT_GROUP_TYPE, editGroupType.name());
        }
        if (!(albumViewData == null || (supportedAbilities2 = albumViewData.getSupportedAbilities()) == null)) {
            supportedAbilities2.putBoolean(AlbumViewData.SUPPORT_CAN_MOVE_OUT, !w56.f11563a.contains(Integer.valueOf(albumViewData.getAlbumId())));
        }
        if (albumViewData != null && (supportedAbilities = albumViewData.getSupportedAbilities()) != null) {
            supportedAbilities.putBoolean(AlbumViewData.SUPPORT_IS_ADDED, z);
        }
    }

    @Override // com.oplus.aiunit.vision.oaa
    public int a(GLCanvas gLCanvas, j4a j4a) {
        Intrinsics.checkNotNullParameter(j4a, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(gLCanvas, "canvas");
        return -1;
    }
}
