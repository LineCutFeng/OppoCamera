package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.bj6;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.GPOptimizationOption;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoMenuAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class xj6 extends Lambda implements Function2<nc9, Boolean, Unit> {
    final /* synthetic */ bj6 this$0;

    /* compiled from: EditorGroupPhotoUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $isNotSupportResolutionOpt;
        final /* synthetic */ nc9 $state;
        final /* synthetic */ bj6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bj6 bj6, boolean z, nc9 nc9) {
            super(0);
            this.this$0 = bj6;
            this.$isNotSupportResolutionOpt = z;
            this.$state = nc9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            bj6 bj6;
            GroupPhotoMenuAdapter groupPhotoMenuAdapter;
            bj6 bj62 = this.this$0;
            EditorLinearListView editorLinearListView = (EditorLinearListView) bj62.g.findViewById(R$id.editor_group_photo_tool_lv);
            int i = R$array.picture3d_editor_array_group_photo_id_array_v1;
            int i2 = R$array.picture3d_editor_array_group_photo_icon_array_v1;
            int i3 = R$array.picture3d_editor_array_group_photo_text_array_v1;
            ni6 K0 = bj62.K0();
            boolean z = true;
            if (K0 != null && K0.z) {
                ni6 K02 = bj62.K0();
                if (K02 != null && K02.A) {
                    i = R$array.picture3d_editor_array_group_photo_id_array;
                    i2 = R$array.picture3d_editor_array_group_photo_icon_array;
                    i3 = R$array.picture3d_editor_array_group_photo_text_array;
                }
            }
            Context context = bj62.c;
            GroupPhotoMenuAdapter groupPhotoMenuAdapter2 = new GroupPhotoMenuAdapter(context, kw6.o(context, i, i2, i3));
            groupPhotoMenuAdapter2.f = new bj6.b();
            bj62.O = groupPhotoMenuAdapter2;
            editorLinearListView.setAdapter(groupPhotoMenuAdapter2);
            editorLinearListView.setOverScrollEnable(false);
            bj62.o = editorLinearListView;
            editorLinearListView.setEnabled(false);
            EditorBottomActionBar editorBottomActionBar = bj62.k;
            if (editorBottomActionBar != null) {
                editorBottomActionBar.f();
            }
            if (this.$isNotSupportResolutionOpt && (groupPhotoMenuAdapter = (bj6 = this.this$0).O) != null) {
                ni6 K03 = bj6.K0();
                sl6 sl6 = (sl6) groupPhotoMenuAdapter.E(K03 != null && K03.z ? GPOptimizationOption.OPTION_RESOLUTION.getPos() : 0);
                if (sl6 != null) {
                    sl6.setSelectable(false);
                }
            }
            this.this$0.U.d(this.$state);
            ni6 K04 = this.this$0.K0();
            if (K04 == null || !K04.z) {
                z = false;
            }
            if (z || this.this$0.U.c() || this.$isNotSupportResolutionOpt) {
                bj6 bj63 = this.this$0;
                bj63.W0(bj63.U);
                return;
            }
            this.this$0.S0(GPOptimizationOption.OPTION_RESOLUTION);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xj6(bj6 bj6) {
        super(2);
        this.this$0 = bj6;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(nc9 nc9, Boolean bool) {
        invoke(nc9, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(nc9 nc9, boolean z) {
        Intrinsics.checkNotNullParameter(nc9, "state");
        fw4.d(new a(this.this$0, z, nc9));
    }
}
