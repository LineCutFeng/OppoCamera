package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.webkit.ProxyConfig;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.HashMap;
import java.util.Map;

/* compiled from: EditorBeautyState.java */
/* loaded from: classes10.dex */
public final class ue6 extends zd6 implements w9e {
    public xe6 p;

    public ue6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Beauty", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void C() {
        super.C();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void E(boolean z) {
        xe6 xe6 = this.p;
        xe6.R = z;
        if (Thread.currentThread().getId() == xe6.c.getMainLooper().getThread().getId()) {
            xe6.A0(!z);
            return;
        }
        ViewGroup viewGroup = xe6.f;
        if (viewGroup != null) {
            viewGroup.post(new Runnable(z) { // from class: com.oplus.aiunit.vision.ve6
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2 = this.b;
                    xe6 xe62 = xe6.this;
                    xe62.A0(!z2);
                    xe62.o.setEnabled(z2);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void F(boolean z) {
        super.F(z);
        O(true);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void G() {
        super.G();
        O(false);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void N(boolean z) {
        super.N(z);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        kg8.d("EditorBeautyState", "clickCancel, name = Beauty, this = " + this);
        xe6 xe6 = this.p;
        if (xe6 != null) {
            xe6.getClass();
        }
        super.n(view);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        String str;
        int i;
        pe6 pe6 = this.h;
        if (!(pe6 instanceof xe6)) {
            kg8.o("EditorBeautyState", "clickDone: Controller is not BeautyUIController! ", null);
            return;
        }
        xe6 xe6 = (xe6) pe6;
        HashMap hashMap = xe6.A;
        if (hashMap.isEmpty()) {
            kg8.o("EditorBeautyUIController", "doOneKeyBeautyStatistic: config map is null!", null);
        } else {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : hashMap.entrySet()) {
                BeautyEntry beautyEntry = (BeautyEntry) entry.getValue();
                if (!(beautyEntry == null || beautyEntry.f15319a == null)) {
                    switch (beautyEntry.f) {
                        case 0:
                            str = "smart_beauty";
                            break;
                        case 1:
                            str = "whiten";
                            break;
                        case 2:
                            str = "dermabrasion";
                            break;
                        case 3:
                            str = "remove_acne";
                            break;
                        case 4:
                            str = "face_lean";
                            break;
                        case 5:
                            str = "big_eye";
                            break;
                        case 6:
                            str = "bright_eye";
                            break;
                        case 7:
                            str = "remove_dark_circle";
                            break;
                        case 8:
                            str = "white_teeth";
                            break;
                        default:
                            str = null;
                            break;
                    }
                    sb.append(str);
                    sb.append(ProxyConfig.MATCH_ALL_SCHEMES);
                    if (beautyEntry.m.equals(BeautyEntry.BeautyState.DISABLE)) {
                        i = -1000;
                    } else {
                        i = beautyEntry.j;
                    }
                    sb.append(i);
                    sb.append("|");
                }
            }
            int length = sb.length();
            if (length != 0) {
                sb.delete(length - 1, length);
            }
        }
        HashMap hashMap2 = xe6.A;
        if (hashMap2 == null || hashMap2.isEmpty()) {
            kg8.o("EditorBeautyState", "clickDone : beautyConfigMaps is null or empty!", null);
            return;
        }
        if (this.g.z()) {
            c9h.e(Integer.parseInt(TrackHelper.VALUE_SOURCE_QQ_1));
        }
        super.o();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.b.E.p = true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new i02();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        this.p = new xe6(this.d, this.f, this);
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.w9e
    public final void d(int i, View view) {
    }
}
