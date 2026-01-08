package com.oplus.gallery.sharedalbumpage.view;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.gbf;
import com.oplus.aiunit.vision.nbd;
import com.oplus.aiunit.vision.pqa;
import com.oplus.aiunit.vision.ref;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumStatementBuilder.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/view/SharedAlbumStatementBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", com.baidu.mapauto.auth.net.a.b, "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class SharedAlbumStatementBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f15447a;
    public View b;
    public AlertDialog c;
    public a d;

    /* compiled from: SharedAlbumStatementBuilder.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SharedAlbumStatementBuilder(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15447a = context;
        View inflate = LayoutInflater.from(context).inflate(R$layout.dialog_shared_album_member_invite, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.iv_account);
        ImageView imageView2 = (ImageView) inflate.findViewById(R$id.iv_wechat);
        imageView.setOnClickListener(new gbf(this, 2));
        imageView2.setOnClickListener(new ref(this, 2));
        Intrinsics.checkNotNull(imageView);
        pqa pqa = new pqa(imageView);
        pqa.f8612a.setOnTouchListener(new nbd(pqa, 1));
        Intrinsics.checkNotNull(imageView2);
        pqa pqa2 = new pqa(imageView2);
        pqa2.f8612a.setOnTouchListener(new nbd(pqa2, 1));
        this.b = inflate;
    }

    public final boolean a() {
        Activity activity;
        Context context = this.f15447a;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        if (a()) {
            return null;
        }
        setView(this.b);
        AlertDialog show = super.show();
        this.c = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        return this.c;
    }
}
