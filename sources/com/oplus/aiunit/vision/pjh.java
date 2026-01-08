package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Size;
import com.oplus.gallery.foundation.codec.extend.portraitblur.PortraitBlurDepthData;
import com.oplus.gallery.foundation.codec.extend.portraitblur.PortraitBlurDepthStruct;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.ipu.IpuRecoverType;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PortraitBlurIpuRecover.kt */
@SourceDebugExtension({"SMAP\nPortraitBlurIpuRecover.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortraitBlurIpuRecover.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ipu/portraitblur/PortraitBlurIpuRecover\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,108:1\n45#2,4:109\n45#2,4:113\n45#2,4:117\n*S KotlinDebug\n*F\n+ 1 PortraitBlurIpuRecover.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/ipu/portraitblur/PortraitBlurIpuRecover\n*L\n82#1:109,4\n83#1:113,4\n84#1:117,4\n*E\n"})
/* loaded from: classes10.dex */
public final class pjh implements kab {

    /* renamed from: a  reason: collision with root package name */
    public PortraitBlurDepthData f8533a;
    public EditingVM b;
    public boolean c;
    public final IpuRecoverType d = IpuRecoverType.PORTRAIT_BLUR;

    @Override // com.oplus.aiunit.vision.kab
    public final Bitmap a(Application application, Size size, qlc qlc, Uri uri, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(size, "size");
        return bitmap;
    }

    @Override // com.oplus.aiunit.vision.kab
    public final void b(Application application, EditingVM editingVM, b65 b65, qlc qlc) {
        a0k a0k;
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(editingVM, "viewModel");
        Intrinsics.checkNotNullParameter(b65, "dataSource");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        this.b = editingVM;
        if (editingVM != null && (a0k = editingVM.b) != null) {
            PortraitBlurDepthData portraitBlurDepthData = null;
            if (!a0k.B(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH)) {
                a0k = null;
            }
            if (a0k != null) {
                MetadataType metadataType = MetadataType.EXTENDED;
                PortraitBlurDepthStruct portraitBlurDepthStruct = (PortraitBlurDepthStruct) a0k.v(metadataType, Constant.KEY_PORTRAIT_BLUR_CAMERA_FRONT_CONFIG);
                if (portraitBlurDepthStruct == null) {
                    portraitBlurDepthStruct = (PortraitBlurDepthStruct) a0k.v(metadataType, Constant.KEY_PORTRAIT_BLUR_CAMERA_REAR_CONFIG);
                }
                if (portraitBlurDepthStruct != null) {
                    portraitBlurDepthData = (PortraitBlurDepthData) portraitBlurDepthStruct.a();
                }
            }
            this.f8533a = portraitBlurDepthData;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x003b  */
    @Override // com.oplus.aiunit.vision.kab
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.yde c() {
        /*
            r9 = this;
            com.oplus.gallery.foundation.codec.extend.portraitblur.PortraitBlurDepthData r0 = r9.f8533a
            r1 = 0
            if (r0 == 0) goto L_0x0056
            java.lang.Float r2 = r0.getBlurStrengthParam()
            if (r2 == 0) goto L_0x0056
            float r5 = r2.floatValue()
            java.lang.Float r0 = r0.getFNumber()
            if (r0 == 0) goto L_0x0056
            float r4 = r0.floatValue()
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r0 = r9.b
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0038
            com.oplus.aiunit.vision.xpa r0 = r0.x
            if (r0 == 0) goto L_0x0038
            java.lang.String r3 = "PageManagementVM/StrategyID"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r3 = com.oplus.gallery.photoeditor.R$id.strategy_specific_portrait_blur
            if (r0 != 0) goto L_0x0030
            goto L_0x0038
        L_0x0030:
            int r0 = r0.intValue()
            if (r0 != r3) goto L_0x0038
            r0 = r1
            goto L_0x0039
        L_0x0038:
            r0 = r2
        L_0x0039:
            if (r0 == 0) goto L_0x003d
            r9.c = r1
        L_0x003d:
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r0 = r9.b
            if (r0 == 0) goto L_0x004b
            com.oplus.aiunit.vision.a0k r0 = r0.b
            if (r0 == 0) goto L_0x004b
            boolean r0 = r0.A()
            r8 = r0
            goto L_0x004c
        L_0x004b:
            r8 = r2
        L_0x004c:
            com.oplus.aiunit.vision.qjh r0 = new com.oplus.aiunit.vision.qjh
            boolean r6 = r9.c
            r7 = 1
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r0
        L_0x0056:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pjh.c():com.oplus.aiunit.vision.yde");
    }

    @Override // com.oplus.aiunit.vision.kab
    public final boolean d() {
        boolean z;
        a0k a0k;
        if (!bq4.e("feature_is_support_portraitblur", false, 4)) {
            return false;
        }
        EditingVM editingVM = this.b;
        if (editingVM == null || (a0k = editingVM.b) == null || !ffg.a(a0k.s())) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.kab
    public final boolean e() {
        if (this.f8533a != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.kab
    public final boolean f(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        return true;
    }

    @Override // com.oplus.aiunit.vision.kab
    public final IpuRecoverType getType() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.kab
    public final void release() {
    }
}
