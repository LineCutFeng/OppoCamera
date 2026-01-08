package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ContentValues;
import android.os.Bundle;
import com.heytap.epona.ITransferCallback;
import com.heytap.epona.Response;
import com.heytap.epona.ipc.local.RemoteTransfer;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.sg0;
import com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class rg0 implements s7a, wv2, n2l.a, haa, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9456a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rg0(Object obj, int i) {
        this.f9456a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public void b() {
        int i = this.f9456a;
        Object obj = this.b;
        switch (i) {
            case 1:
                PrivacyStatementContentFragment.e.invoke$lambda$2((PrivacyStatementContentFragment) obj);
                return;
            default:
                Activity activity = (Activity) obj;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                new a7l.a((Object) activity, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                return;
        }
    }

    @Override // com.oplus.aiunit.vision.haa
    public boolean check() {
        return jle.l7.invoke$lambda$0((jle) this.b);
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        int i = this.f9456a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                sg0.a aVar = (sg0.a) obj2;
                Void r3 = (Void) obj;
                Intrinsics.checkNotNullParameter(aVar, "$albumHideOnTimeLinePageItem");
                ContentValues contentValues = new ContentValues();
                contentValues.put("album_id", Integer.valueOf(aVar.a()));
                contentValues.put("relative_path", aVar.b());
                return contentValues;
            default:
                ContentValues contentValues2 = (ContentValues) obj2;
                Void r32 = (Void) obj;
                Intrinsics.checkNotNullParameter(contentValues2, "$contentValues");
                return contentValues2;
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public Object get() {
        return ((Exception) this.b).toString();
    }

    @Override // com.oplus.aiunit.vision.wv2
    public void onReceive(Response response) {
        RemoteTransfer.lambda$asyncCall$0((ITransferCallback) this.b, response);
    }
}
