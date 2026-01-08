package com.oplus.gallery.pictureeditorpage.app.preview.section;

import com.oplus.aiunit.vision.bvh;
import com.oplus.aiunit.vision.fia;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kuh;
import com.oplus.aiunit.vision.n0e;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.pictureeditorpage.scene.Scene;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewOliveSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewOliveSection;", "Lcom/oplus/gallery/pictureeditorpage/app/preview/section/BasePreviewSheetSection;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PreviewOliveSection extends BasePreviewSheetSection {
    public final vn6 b;
    public final Function1<Scene, fia> c;
    public Function1<? super Boolean, Unit> d;
    public final n0e e;
    public final Lazy f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewOliveSection(BaseActivity baseActivity, vn6 vn6, bvh bvh) {
        super(baseActivity);
        n0e n0e;
        Intrinsics.checkNotNullParameter(baseActivity, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        Intrinsics.checkNotNullParameter(bvh, "sceneGetter");
        this.b = vn6;
        this.c = bvh;
        fia invoke = bvh.invoke((bvh) Scene.OLIVE_IMAGE);
        if (invoke instanceof n0e) {
            n0e = (n0e) invoke;
        } else {
            n0e = null;
        }
        this.e = n0e;
        this.f = LazyKt.lazy(new kuh(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003b, code lost:
        if (r3 != false) goto L_0x003f;
     */
    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T extends com.oplus.aiunit.vision.zd6> void a(java.lang.Class<T> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "nextState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Class<com.oplus.aiunit.vision.en6> r0 = com.oplus.aiunit.vision.en6.class
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 == 0) goto L_0x0041
            com.oplus.aiunit.vision.n0e r4 = r3.e
            if (r4 != 0) goto L_0x0015
            goto L_0x0041
        L_0x0015:
            kotlin.Lazy r3 = r3.f
            java.lang.Object r0 = r3.getValue()
            com.oplus.aiunit.vision.fq9 r0 = (com.oplus.aiunit.vision.fq9) r0
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0027
            boolean r0 = r0.l
            if (r0 != r1) goto L_0x0027
            r0 = r1
            goto L_0x0028
        L_0x0027:
            r0 = r2
        L_0x0028:
            if (r0 == 0) goto L_0x003e
            java.lang.Object r3 = r3.getValue()
            com.oplus.aiunit.vision.fq9 r3 = (com.oplus.aiunit.vision.fq9) r3
            if (r3 == 0) goto L_0x003a
            boolean r3 = r3.isActive()
            if (r3 != r1) goto L_0x003a
            r3 = r1
            goto L_0x003b
        L_0x003a:
            r3 = r2
        L_0x003b:
            if (r3 == 0) goto L_0x003e
            goto L_0x003f
        L_0x003e:
            r1 = r2
        L_0x003f:
            r4.b = r1
        L_0x0041:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewOliveSection.a(java.lang.Class):void");
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void j() {
        qlc qlc;
        boolean z;
        n0e n0e = this.e;
        if (n0e != null) {
            MediaObject h = this.b.h();
            if (h instanceof qlc) {
                qlc = (qlc) h;
            } else {
                qlc = null;
            }
            if (qlc == null || vlc.r(qlc)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                kg8.e("PreviewOliveSection", "it is not olive photo", null);
                return;
            }
            Function1<? super Boolean, Unit> function1 = this.d;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(!n0e.isActive()));
            }
        }
    }
}
