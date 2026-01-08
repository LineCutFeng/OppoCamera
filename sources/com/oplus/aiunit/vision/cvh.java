package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewHdrImageSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewOliveSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewWatermarkSection;
import com.oplus.gallery.pictureeditorpage.scene.Scene;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreviewSheetSectionSet.kt */
@SourceDebugExtension({"SMAP\nPreviewSheetSectionSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewSheetSectionSet.kt\ncom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewSheetSectionSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,156:1\n1#2:157\n1855#3,2:158\n1855#3,2:160\n1855#3,2:162\n1855#3,2:164\n1855#3,2:166\n1855#3,2:168\n1855#3,2:170\n1855#3,2:172\n1855#3,2:174\n1855#3,2:176\n1855#3,2:178\n*S KotlinDebug\n*F\n+ 1 PreviewSheetSectionSet.kt\ncom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewSheetSectionSet\n*L\n80#1:158,2\n87#1:160,2\n94#1:162,2\n101#1:164,2\n109#1:166,2\n117#1:168,2\n124#1:170,2\n131#1:172,2\n138#1:174,2\n145#1:176,2\n152#1:178,2\n*E\n"})
/* loaded from: classes10.dex */
public final class cvh {

    /* renamed from: a  reason: collision with root package name */
    public final PreviewWatermarkSection f3007a;
    public final PreviewMosaicSection b;
    public final PreviewPreCheckSection c;
    public final PreviewOliveSection d;
    public final List<BasePreviewSheetSection> e;

    public cvh(vn6 vn6, PhotoEditorView photoEditorView, BaseActivity baseActivity, orf orf) {
        n0e n0e;
        PreviewOliveSection previewOliveSection;
        fq9 fq9;
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
        Intrinsics.checkNotNullParameter(baseActivity, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(orf, "scenes");
        PreviewWatermarkSection previewWatermarkSection = new PreviewWatermarkSection(baseActivity, vn6, photoEditorView);
        this.f3007a = previewWatermarkSection;
        PreviewMosaicSection previewMosaicSection = new PreviewMosaicSection(baseActivity, this, vn6, photoEditorView);
        this.b = previewMosaicSection;
        PreviewPreCheckSection previewPreCheckSection = new PreviewPreCheckSection(baseActivity, vn6);
        this.c = previewPreCheckSection;
        fia b = orf.b(Scene.OLIVE_IMAGE);
        PreviewHdrImageSection previewHdrImageSection = null;
        if (b instanceof n0e) {
            n0e = (n0e) b;
        } else {
            n0e = null;
        }
        if (n0e != null) {
            previewOliveSection = new PreviewOliveSection(baseActivity, vn6, new bvh(orf));
        } else {
            previewOliveSection = null;
        }
        this.d = previewOliveSection;
        fia b2 = orf.b(Scene.HDR_IMAGE);
        if (b2 instanceof fq9) {
            fq9 = (fq9) b2;
        } else {
            fq9 = null;
        }
        previewHdrImageSection = fq9 != null ? new PreviewHdrImageSection(baseActivity, vn6, fq9) : previewHdrImageSection;
        List<BasePreviewSheetSection> mutableListOf = CollectionsKt.mutableListOf(previewWatermarkSection, previewMosaicSection, previewPreCheckSection);
        if (previewHdrImageSection != null) {
            mutableListOf.add(previewHdrImageSection);
        }
        if (previewOliveSection != null) {
            mutableListOf.add(previewOliveSection);
        }
        this.e = mutableListOf;
    }
}
