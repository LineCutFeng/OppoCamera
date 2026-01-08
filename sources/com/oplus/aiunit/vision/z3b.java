package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.heytap.cloudkit.libsync.bean.CloudGetMetaDataResult;
import com.heytap.cloudkit.libsync.ext.ICloudGetMetaDataCallback;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.rtb;
import com.oplus.aiunit.vision.zv4;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController;
import com.oplus.gallery.photoeditor.editingvvm.text.DoodleTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class z3b implements n2l.a, by2, OnApplyWindowInsetsListener, ICloudGetMetaDataCallback, DoodleTextView.a, r0m.a, rtb.c, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f12829a;

    public /* synthetic */ z3b(Object obj) {
        this.f12829a = obj;
    }

    @Override // com.oplus.aiunit.vision.by2
    public final void a() {
        zv4.a.invokeSuspend$lambda$0((zv4.a.C0612a) this.f12829a);
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) this.f12829a;
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        if (integratePermissionManager.d()) {
            new a7l.a((Object) integratePermissionManager.f13458a, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        } else {
            integratePermissionManager.j();
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return lda.b("cpc close: ", (String) this.f12829a);
    }

    @Override // com.oplus.aiunit.vision.rtb.c
    public final void i() {
        ni6 ni6 = (ni6) this.f12829a;
        Intrinsics.checkNotNullParameter(ni6, "this$0");
        ni6.j.f9614a = null;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        ActivitySystemBarController activitySystemBarController = (ActivitySystemBarController) this.f12829a;
        Intrinsics.checkNotNullParameter(activitySystemBarController, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        activitySystemBarController.b(windowInsetsCompat);
        return ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
    }

    @Override // com.oplus.aiunit.vision.r0m.a
    public final void onCancel() {
        ((o8b) this.f12829a).b = true;
    }

    @Override // com.heytap.cloudkit.libsync.ext.ICloudGetMetaDataCallback
    public final void onResult(CloudGetMetaDataResult cloudGetMetaDataResult) {
        jnl jnl = (jnl) this.f12829a;
        Intrinsics.checkNotNullParameter(jnl, "$syncLock");
        kg8.e("MetadataBackupErrorProcessor", "getCloudMetadataByRecordId, error=" + cloudGetMetaDataResult.getCloudKitError(), null);
        if (!cloudGetMetaDataResult.getCloudKitError().isSuccess()) {
            jnl.a(new lnl(false, 1));
            return;
        }
        List<CloudMetaDataRecord> cloudMetaDataRecords = cloudGetMetaDataResult.getCloudMetaDataRecords();
        Intrinsics.checkNotNullExpressionValue(cloudMetaDataRecords, "getCloudMetaDataRecords(...)");
        ArrayList arrayList = new ArrayList();
        for (CloudMetaDataRecord cloudMetaDataRecord : cloudMetaDataRecords) {
            Intrinsics.checkNotNull(cloudMetaDataRecord);
            arrayList.add(new ykc(cloudMetaDataRecord));
        }
        if (bi8.o()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                kg8.e("MetadataBackupErrorProcessor", "getCloudMetadataByRecordId, metaData=" + ((ykc) it.next()).f11770a, null);
            }
        }
        jnl.a(new lnl(new mii(arrayList, 1)));
    }
}
