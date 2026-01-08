package com.oplus.gallery.sharedalbumpage.ui.binding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.a;
import com.oplus.aiunit.vision.gz5;
import com.oplus.aiunit.vision.n06;
import com.oplus.aiunit.vision.qui;
import com.oplus.aiunit.vision.rv1;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$drawable;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.sharealbum.bean.ActivityItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: DynamicInviteRecordViewDataBinding.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/binding/InviteRecordViewHolder;", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseListViewHolder;", "Lcom/oplus/aiunit/vision/rv1;", "Lcom/oplus/aiunit/vision/n06;", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class InviteRecordViewHolder extends BaseListViewHolder<rv1<n06>> {
    public final gz5 d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final ImageView h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public InviteRecordViewHolder(View view, gz5 gz5) {
        super(view, gz5);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(gz5, "dynamicViewDataBinding");
        this.d = gz5;
        this.e = (TextView) view.findViewById(R$id.tv_invite_username);
        this.f = (TextView) view.findViewById(R$id.tv_invite_content);
        this.g = (TextView) view.findViewById(R$id.tv_invite_time);
        this.h = (ImageView) view.findViewById(R$id.iv_invite_avatar);
    }

    public final void E(ActivityItem activityItem, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        JSONObject optJSONObject = jSONObject.optJSONObject("operator");
        String str4 = "";
        if (optJSONObject != null) {
            str = optJSONObject.optString("image");
            str2 = optJSONObject.optString("userName");
        } else {
            str2 = str4;
            str = str2;
        }
        qui<Drawable> k = a.f(this.d.f).k(str);
        int i = R$drawable.album_ic_default_user;
        k.n(i).f(i).D(this.h);
        this.e.setText(str2);
        JSONObject optJSONObject2 = jSONObject.optJSONObject("atlas");
        if (optJSONObject2 != null) {
            str3 = optJSONObject2.optString("atlasName");
        } else {
            str3 = null;
        }
        if (str3 == null) {
            str3 = str4;
        }
        Context context = this.itemView.getContext();
        String activityType = activityItem.getActivityType();
        if (activityType != null) {
            switch (activityType.hashCode()) {
                case 1477665:
                    if (activityType.equals("0012")) {
                        str4 = context.getString(R$string.shared_album_moved_out, str3);
                        Intrinsics.checkNotNullExpressionValue(str4, "getString(...)");
                        break;
                    }
                    break;
                case 1477666:
                    if (activityType.equals("0013")) {
                        str4 = context.getString(R$string.shared_album_joined, str3);
                        Intrinsics.checkNotNullExpressionValue(str4, "getString(...)");
                        break;
                    }
                    break;
                case 1477668:
                    if (activityType.equals("0015")) {
                        str4 = context.getString(R$string.shared_album_from_exit, str3);
                        Intrinsics.checkNotNullExpressionValue(str4, "getString(...)");
                        break;
                    }
                    break;
                case 1477696:
                    if (activityType.equals("0022")) {
                        str4 = context.getString(R$string.shared_album_disbanded, str3);
                        Intrinsics.checkNotNullExpressionValue(str4, "getString(...)");
                        break;
                    }
                    break;
                case 1477697:
                    if (activityType.equals("0023")) {
                        if (jSONObject.optInt("changeType") == 1) {
                            str4 = context.getString(R$string.shared_album_rename_to, jSONObject.optString("early"), jSONObject.optString("now"));
                        }
                        Intrinsics.checkNotNull(str4);
                        break;
                    }
                    break;
                case 1477727:
                    if (activityType.equals("0032")) {
                        str4 = context.getString(R$string.shared_album_upload_project_to, str3);
                        Intrinsics.checkNotNullExpressionValue(str4, "getString(...)");
                        break;
                    }
                    break;
                case 1477728:
                    if (activityType.equals("0033")) {
                        str4 = context.getString(R$string.shared_album_from_delete_project, str3);
                        Intrinsics.checkNotNullExpressionValue(str4, "getString(...)");
                        break;
                    }
                    break;
            }
        }
        this.f.setText(str4);
    }
}
