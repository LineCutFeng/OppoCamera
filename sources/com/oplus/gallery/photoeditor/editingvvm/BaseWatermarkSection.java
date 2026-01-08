package com.oplus.gallery.photoeditor.editingvvm;

import com.oplus.aiunit.vision.ala;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseWatermarkSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/BaseWatermarkSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseWatermarkSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWatermarkSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/BaseWatermarkSection\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,87:1\n29#2:88\n81#3:89\n*S KotlinDebug\n*F\n+ 1 BaseWatermarkSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/BaseWatermarkSection\n*L\n79#1:88\n79#1:89\n*E\n"})
/* loaded from: classes10.dex */
public class BaseWatermarkSection extends BaseEditingSection {
    public CustomInfoEditDialogHelper q;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseWatermarkSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }
}
