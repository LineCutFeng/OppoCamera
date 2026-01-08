package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qub;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.framework.abilities.ocloudsync.R$dimen;
import com.oplus.gallery.framework.abilities.ocloudsync.R$plurals;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalAlbumPreference.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/LocalAlbumPreference;", "Lcom/coui/appcompat/preference/COUISwitchPreference;", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LocalAlbumPreference extends COUISwitchPreference {

    /* renamed from: a  reason: collision with root package name */
    public final qub f14216a;
    public Object b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LocalAlbumPreference(qub qub, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(qub, "albumEntry");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.f14216a = qub;
        wmc wmc = qub.f9172a;
        if (wmc != null) {
            str = wmc.E();
        } else {
            str = null;
        }
        setTitle(str);
        int i = qub.c;
        StringBuilder sb = new StringBuilder();
        int i2 = qub.d;
        int i3 = qub.g;
        if (i2 > 0 && i3 > 0) {
            sb.append(getContext().getResources().getQuantityString(R$plurals.cloudsync_sync_select_album_picture_state, i2, Integer.valueOf(i2)));
            sb.append(getContext().getResources().getString(R$string.cloudsync_runtime_permission_separator));
            sb.append(getContext().getResources().getQuantityString(R$plurals.cloudsync_sync_select_album_video_state, i3, Integer.valueOf(i3)));
        } else if (i2 > 0) {
            sb.append(getContext().getResources().getQuantityString(R$plurals.cloudsync_sync_select_album_picture_state, i2, Integer.valueOf(i2)));
        } else if (i3 > 0) {
            sb.append(getContext().getResources().getQuantityString(R$plurals.cloudsync_sync_select_album_video_state, i3, Integer.valueOf(i3)));
        }
        if (i == 1) {
            sb.append(getContext().getResources().getString(R$string.cloudsync_sync_select_album_default));
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        setSummary(sb2);
        wmc wmc2 = qub.f9172a;
        if (wmc2 != null) {
            str2 = wmc2.g();
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, c.class.getName())) {
            setIcon(R$drawable.common_ic_card_case);
            kg8.e("LocalAlbumPreference", "init dealCoverImage, mediaSet is CardCaseAlbum", null);
        } else {
            setIcon(R$drawable.common_album_default_cover_icon);
        }
        setChecked(qub.b);
    }

    @Override // com.coui.appcompat.preference.COUISwitchPreference, androidx.preference.SwitchPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        COUIRoundImageView cOUIRoundImageView;
        int i;
        Intrinsics.checkNotNullParameter(preferenceViewHolder, "viewHolder");
        super.onBindViewHolder(preferenceViewHolder);
        View findViewById = preferenceViewHolder.findViewById(16908294);
        if (findViewById instanceof COUIRoundImageView) {
            cOUIRoundImageView = (COUIRoundImageView) findViewById;
        } else {
            cOUIRoundImageView = null;
        }
        if (cOUIRoundImageView != null) {
            ViewGroup.LayoutParams layoutParams = cOUIRoundImageView.getLayoutParams();
            Resources resources = cOUIRoundImageView.getContext().getResources();
            int i2 = R$dimen.cloudsync_cloud_sync_album_item_image_width_height;
            layoutParams.width = resources.getDimensionPixelSize(i2);
            cOUIRoundImageView.getLayoutParams().height = cOUIRoundImageView.getContext().getResources().getDimensionPixelSize(i2);
            cOUIRoundImageView.setBorderRectRadius(cOUIRoundImageView.getContext().getResources().getDimensionPixelSize(R$dimen.cloudsync_cloud_sync_album_item_image_radius));
        }
        View findViewById2 = preferenceViewHolder.findViewById(16908352);
        if (findViewById2 != null) {
            if (this.f14216a.c == 1) {
                i = 8;
            } else {
                i = 0;
            }
            findViewById2.setVisibility(i);
        }
    }
}
