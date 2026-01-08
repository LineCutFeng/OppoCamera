package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ljk;
import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIAntiSpamClient;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AISegmentationClient;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ijk implements ljk.d, AIAntiSpamClient.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f5525a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ijk(Object obj, Object obj2, Bitmap bitmap) {
        this.b = obj;
        this.c = obj2;
        this.f5525a = bitmap;
    }

    @Override // com.oplus.aiunit.vision.ljk.d
    public final void a(boolean z, Bitmap bitmap, yyl yyl) {
        ljk ljk = (ljk) this.b;
        boolean Z = ljk.Z(yyl, bitmap);
        ((ljk.d) this.c).a(Z, bitmap, yyl);
        if (Z) {
            ljk.c.f11337a.b(OperationType.WATERMARK_OPERATION_NONE, ljk.p(), this.f5525a);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIAntiSpamClient.Callback
    public final void onResult(boolean z) {
        ((AISegmentationClient) this.b).lambda$segment$0((AISegmentationClient.SegmentListener) this.c, this.f5525a, z);
    }
}
