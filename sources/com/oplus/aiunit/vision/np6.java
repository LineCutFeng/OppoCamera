package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.util.Size;
import com.oplus.aiunit.vision.i6i;
import com.oplus.aiunit.vision.is6;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneVM;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.concurrent.Executors;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorRingtoneState.kt */
/* loaded from: classes11.dex */
public final class np6 extends ee6<EditorRingtoneUIController> {
    public final Long l;
    public final Long m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public np6(BaseActivity baseActivity, EditorControlView editorControlView, Long l, Long l2) {
        super("EditorRingtoneState", baseActivity, editorControlView);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        this.l = l;
        this.m = l2;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        this.c.getEditorStateManager().c(this);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        i6i i6i;
        EditorRingtoneUIController editorRingtoneUIController = (EditorRingtoneUIController) this.f3646a;
        if (editorRingtoneUIController.r0() - editorRingtoneUIController.q0() == editorRingtoneUIController.E / 1000) {
            String str = ((egn) CollectionsKt.first(tgn.e.a().f().values())).f3678a;
            Intent intent = new Intent();
            intent.putExtra("ringtone_result", 1);
            intent.setData(Uri.parse(str));
            np6 np6 = editorRingtoneUIController.t;
            np6.getClass();
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            is6.b bVar = np6.c.getEditorStateManager().f;
            if (bVar != null) {
                EditorActivity editorActivity = (EditorActivity) bVar;
                editorActivity.h0.o(editorActivity, intent);
                return;
            }
            return;
        }
        i6i i6i2 = editorRingtoneUIController.H;
        if (i6i2 == null) {
            Context context = editorRingtoneUIController.s;
            i6i.a aVar = new i6i.a(context);
            aVar.i(R$string.videoeditor_ringtone_dialog_msg);
            aVar.e(false);
            aVar.f8573a.setPositiveButton((CharSequence) context.getResources().getString(17039360), (DialogInterface.OnClickListener) new e1d(editorRingtoneUIController, 1));
            i6i i6i3 = new i6i(aVar, aVar.e);
            i6i3.k();
            i6i3.i(-1, Integer.valueOf(context.getResources().getColor(R$color.videoeditor_ringtone_dialog_text_color)));
            editorRingtoneUIController.H = i6i3;
        } else if ((!i6i2.f()) && (i6i = editorRingtoneUIController.H) != null) {
            i6i.k();
        }
        EditorRingtoneVM o0 = editorRingtoneUIController.o0();
        long j = editorRingtoneUIController.G;
        ch6 ch6 = o0.f15787a;
        gpc p = ch6.p(((spa) ch6.t().getVideoTrackList().get(0)).s().get(0).getFilePath());
        kg8.c("EditorRingtoneVM", 3, new eq6(p, j));
        Executors.newSingleThreadExecutor().submit(new kkk(new qk7(ch6, new wcj(editorRingtoneUIController.q0() * 1000, editorRingtoneUIController.r0() * 1000, p.h, 1, new Size(p.f4694a, p.b), j, null, 1984), null, o0.l), 6));
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController' to match base method */
    @Override // com.oplus.aiunit.vision.ee6
    public final EditorRingtoneUIController Q() {
        long j;
        long j2;
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        Long l = this.l;
        if (l != null) {
            j = l.longValue();
        } else {
            j = 1000;
        }
        Long l2 = this.m;
        if (l2 != null) {
            j2 = l2.longValue();
        } else {
            j2 = 30000;
        }
        return new EditorRingtoneUIController(context, editorControlView, this, j, j2);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean e0() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean g0() {
        this.c.getEditorStateManager().c(this);
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }
}
