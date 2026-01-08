package com.oplus.aiunit.vision;

import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditUiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter.WatermarkPersonalizedEditPictureAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class jxn implements WatermarkPersonalizedEditPictureAdapter.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkPersonalizedEditSection f6087a;

    /* compiled from: WatermarkPersonalizedEditSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDeleteIconClick] position: " + this.$position;
        }
    }

    public jxn(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
        this.f6087a = watermarkPersonalizedEditSection;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.adapter.WatermarkPersonalizedEditPictureAdapter.a
    public final void a(View view, int i, rwn rwn) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(rwn, MapController.ITEM_LAYER_TAG);
        kg8.c("WatermarkPersonalizedEditSection", 3, new a(i));
        rxn rxn = new rxn(WatermarkPersonalizedEditUiBeanId.PICTURE_DELETE, 67108862);
        rxn.f = i;
        gmd<Unit> gmd = this.f6087a.q;
        if (gmd != null) {
            gmd.a(rxn);
        }
    }
}
