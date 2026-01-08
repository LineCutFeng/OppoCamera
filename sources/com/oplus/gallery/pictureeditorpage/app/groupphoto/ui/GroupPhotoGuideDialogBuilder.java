package com.oplus.gallery.pictureeditorpage.app.groupphoto.ui;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.plk;
import com.oplus.gallery.pictureeditorpage.R$id;
import com.oplus.gallery.pictureeditorpage.R$layout;
import com.support.dialog.R$style;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoGuideDialogBuilder.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/groupphoto/ui/GroupPhotoGuideDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGroupPhotoGuideDialogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoGuideDialogBuilder.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/ui/GroupPhotoGuideDialogBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
/* loaded from: classes10.dex */
public final class GroupPhotoGuideDialogBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int d = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f15297a;
    public final View b;
    public AlertDialog c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupPhotoGuideDialogBuilder(Context context, boolean z) {
        super(context, R$style.COUIAlertDialog_Custom);
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15297a = context;
        View inflate = LayoutInflater.from(context).inflate(R$layout.picture3d_editor_group_photo_guide_layout, (ViewGroup) null);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) inflate.findViewById(R$id.pager_group_photo);
        if (z) {
            adapter = new GroupPhotoGuidePagerAdapter();
        } else {
            adapter = new GroupPhotoResolutionGuidePagerAdapter();
        }
        cOUIViewPager2.setAdapter(adapter);
        COUIButton cOUIButton = (COUIButton) inflate.findViewById(R$id.btn_introduction_ok);
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new plk(this, 1));
        }
        this.b = inflate;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Context context = this.f15297a;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        setView(this.b);
        setBlurBackgroundDrawable(false);
        AlertDialog show = super.show();
        this.c = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(true);
        }
        return this.c;
    }
}
