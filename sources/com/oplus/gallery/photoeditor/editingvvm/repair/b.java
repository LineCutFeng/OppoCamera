package com.oplus.gallery.photoeditor.editingvvm.repair;

import android.content.Context;
import com.oplus.aiunit.vision.b90;
import com.oplus.aiunit.vision.e87;
import com.oplus.aiunit.vision.fkl;
import com.oplus.aiunit.vision.gf2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qd8;
import com.oplus.aiunit.vision.vd8;
import com.oplus.aiunit.vision.w80;
import com.oplus.aiunit.vision.x80;
import com.oplus.aiunit.vision.zae;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.repair.c;
import com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.paramsencrypt.vo.WrappedParamsRequest;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;

/* compiled from: AiRepairEditor.java */
/* loaded from: classes10.dex */
public final class b implements vd8<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.AbstractC0958c f15007a;
    public final /* synthetic */ c b;

    public b(c cVar, c.a aVar) {
        this.b = cVar;
        this.f15007a = aVar;
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final void c(qd8<byte[]> qd8) {
        this.b.getClass();
        c.AbstractC0958c cVar = this.f15007a;
        if (cVar != null) {
            byte[] bArr = null;
            if (qd8 == null || qd8.get() == null) {
                ((c.a) cVar).b.onFail(AnalyticsListener.EVENT_RENDERED_FIRST_FRAME, null);
                kg8.o("AiRepairEditor", "initParamsRequest.  code = 1027", null);
                return;
            }
            c.a aVar = (c.a) cVar;
            kg8.e("AiRepairEditor", "imageProcess. onFinish", null);
            c cVar2 = c.this;
            cVar2.getClass();
            System.currentTimeMillis();
            e87 e87 = cVar2.b;
            int c = e87.c(qd8.get());
            kg8.e("AiRepairEditor", "requestRepair initParamsRequest code=" + c, null);
            zae zae = new zae(aVar.f15009a);
            if (c != 0) {
                if (c == 1028 || c == 1025) {
                    e87.a();
                }
                cVar2.b();
                zae.onFail(c, null);
                gf2.a(new StringBuilder("requestRepair, initParamsRequest failed! code="), c, "AiRepairEditor", null);
            } else if (!fkl.a()) {
                cVar2.b();
                zae.onFail(AnalyticsListener.EVENT_VIDEO_FRAME_PROCESSING_OFFSET, null);
                kg8.o("AiRepairEditor", "requestRepair, repair host is invalid", null);
            } else {
                Context context = cVar2.f15008a;
                IDownloadAbility iDownloadAbility = (IDownloadAbility) ((GalleryApplication) context).a(IDownloadAbility.class);
                if (iDownloadAbility == null) {
                    cVar2.b();
                    zae.onFail(AnalyticsListener.EVENT_PLAYER_RELEASED, null);
                    kg8.o("AiRepairEditor", "requestRepair, download ability not exist", null);
                    return;
                }
                Long[] lArr = new Long[2];
                WrappedParamsRequest wrappedParamsRequest = e87.d;
                if (wrappedParamsRequest == null) {
                    kg8.n("EncryptProtocol", "getEncryptedBytes. mParamsRequest is null.");
                } else {
                    bArr = wrappedParamsRequest.getEncryptedBytes();
                }
                iDownloadAbility.Y(context, new w80(cVar2, zae), new b90(context, bArr, new x80(cVar2, lArr), e87.b()));
            }
        }
    }
}
