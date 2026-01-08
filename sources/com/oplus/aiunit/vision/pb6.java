package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorAiFilterState.kt */
/* loaded from: classes10.dex */
public final class pb6 extends zd6 {
    public pb6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("AiFilter", q8h, viewGroup, photoEditorView);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x003e  */
    @Override // com.oplus.aiunit.vision.zd6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean B() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.pe6 r0 = r5.h
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.ub6
            r2 = 0
            if (r1 == 0) goto L_0x000a
            com.oplus.aiunit.vision.ub6 r0 = (com.oplus.aiunit.vision.ub6) r0
            goto L_0x000b
        L_0x000a:
            r0 = r2
        L_0x000b:
            java.lang.String r1 = "menuAdapter"
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L_0x0021
            com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter r0 = r0.D
            if (r0 != 0) goto L_0x0019
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L_0x0019:
            boolean r0 = r0.W()
            if (r0 != r4) goto L_0x0021
            r0 = r4
            goto L_0x0022
        L_0x0021:
            r0 = r3
        L_0x0022:
            if (r0 == 0) goto L_0x003e
            com.oplus.aiunit.vision.pe6 r5 = r5.h
            boolean r0 = r5 instanceof com.oplus.aiunit.vision.ub6
            if (r0 == 0) goto L_0x002d
            com.oplus.aiunit.vision.ub6 r5 = (com.oplus.aiunit.vision.ub6) r5
            goto L_0x002e
        L_0x002d:
            r5 = r2
        L_0x002e:
            if (r5 != 0) goto L_0x0031
            goto L_0x0041
        L_0x0031:
            com.oplus.gallery.pictureeditorpage.app.aifilter.ui.AiFilterMenuAdapter r5 = r5.D
            if (r5 != 0) goto L_0x0039
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L_0x003a
        L_0x0039:
            r2 = r5
        L_0x003a:
            r2.X(r3)
            goto L_0x0041
        L_0x003e:
            super.B()
        L_0x0041:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pb6.B():boolean");
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        ub6 ub6;
        Boolean bool;
        boolean z;
        super.o();
        pe6 pe6 = this.h;
        if (pe6 instanceof ub6) {
            ub6 = (ub6) pe6;
        } else {
            ub6 = null;
        }
        if (ub6 != null) {
            AiFilterMenuAdapter aiFilterMenuAdapter = ub6.D;
            if (aiFilterMenuAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
                aiFilterMenuAdapter = null;
            }
            List<T> list = aiFilterMenuAdapter.c;
            if (list == 0 || list.size() < 2) {
                z = false;
            } else {
                z = ((sl6) aiFilterMenuAdapter.c.get(1)).isSelected();
            }
            bool = Boolean.valueOf(z);
        } else {
            bool = null;
        }
        kg8.e("EditorAiFilterState", "clickDone, isOriginFilterSelected = " + bool, null);
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            c9h.e(Integer.parseInt("17"));
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new a40();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        return new ub6(q8h, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void v(boolean z) {
        ljk ljk = this.g;
        if (ljk != null) {
            ljk.r(z);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }
}
