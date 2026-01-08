package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wmc;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExtAlbumModel.kt */
@SourceDebugExtension({"SMAP\nExtAlbumModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtAlbumModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ExtAlbumModel\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,145:1\n17#2,5:146\n22#2:153\n37#3,2:151\n*S KotlinDebug\n*F\n+ 1 ExtAlbumModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ExtAlbumModel\n*L\n93#1:146,5\n93#1:153\n114#1:151,2\n*E\n"})
/* loaded from: classes9.dex */
public final class hl7<T extends wmc> extends yv8<T> {
    public boolean c = true;
    public final fue d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hl7(String str, fue fue, boolean z, fue fue2) {
        super(fue, str, z);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(fue, "path");
        this.d = fue2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00ae, code lost:
        if (r10.W() == true) goto L_0x00b2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(int r10, int r11) {
        /*
        // Method dump skipped, instructions count: 296
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hl7.g(int, int):void");
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final int getCount() {
        g(0, 32);
        return super.getCount();
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final int getIndexOfItem(fue fue, int i) {
        Intrinsics.checkNotNullParameter(fue, "path");
        g(0, 32);
        return super.getIndexOfItem(fue, i);
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final List<qlc> getItems(int i, int i2) {
        g(i, i2);
        return super.getItems(i, i2);
    }
}
