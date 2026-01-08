package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import com.oplus.gallery.videoeditorpage.video.business.transform.RotationOrientation;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class nm2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7649a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nm2(Object obj, int i) {
        this.f7649a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.dfi> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Activity activity;
        int i = this.f7649a;
        boolean z = true;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIUserStatementDialog.initViewHolderBind$lambda$16$lambda$15((COUIUserStatementDialog) obj, view);
                return;
            case 1:
                WatermarkCameraSection watermarkCameraSection = (WatermarkCameraSection) obj;
                int i2 = WatermarkCameraSection.a1;
                Intrinsics.checkNotNullParameter(watermarkCameraSection, "this$0");
                watermarkCameraSection.C0();
                return;
            case 2:
                TextView textView = (TextView) obj;
                Intrinsics.checkNotNullParameter(textView, "$this_apply");
                if (e01.b().a() != null) {
                    str = "https://beian.miit.gov.cn";
                } else {
                    str = null;
                }
                if (!(str == null || str.length() == 0)) {
                    z = false;
                }
                if (z) {
                    kg8.e("SettingFlingBottomPreference", "filingInfoHost is invalid return", null);
                    return;
                }
                Context context = textView.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (activity == null) {
                    return;
                }
                if (activity.isFinishing() || activity.isDestroyed()) {
                    kg8.e("SettingFlingBottomPreference", "activity is not ready", null);
                    return;
                }
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                activity.startActivity(intent);
                return;
            case 3:
                MemoriesActivity memoriesActivity = (MemoriesActivity) obj;
                int i3 = MemoriesActivity.s0;
                kg8.e("MemoriesActivity", "PlayBtn.onClick isPlaying = " + memoriesActivity.S.L1(), null);
                if (memoriesActivity.S.L1()) {
                    memoriesActivity.S.m2();
                } else {
                    memoriesActivity.S.F2();
                }
                memoriesActivity.v0();
                return;
            default:
                EditorTransformUIController editorTransformUIController = (EditorTransformUIController) obj;
                Intrinsics.checkNotNullParameter(editorTransformUIController, "this$0");
                editorTransformUIController.l0().n();
                EditorTransformVM m0 = editorTransformUIController.m0();
                if (!m0.E()) {
                    kg8.H("EditorTransformVM", 3, new pv6(m0));
                    return;
                }
                m0.g.setValue(RotationOrientation.TOP);
                m0.f.setValue(Double.valueOf(0.0d));
                m0.h.setValue(Boolean.FALSE);
                m0.l.setValue(CollectionsKt.firstOrNull((List<? extends Object>) m0.k));
                ((rsh) m0.c).e(true);
                return;
        }
    }
}
