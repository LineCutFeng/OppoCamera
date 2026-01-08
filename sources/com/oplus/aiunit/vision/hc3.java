package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.oplus.channel.client.ClientProxy;
import com.oplus.channel.client.data.CommandClient;
import com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class hc3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5013a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hc3(int i, Object obj, Object obj2, Object obj3) {
        this.f5013a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5013a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                ClientProxy.m76processRequest$lambda28((ClientProxy) obj3, (CommandClient) obj2, (byte[]) obj);
                return;
            case 1:
                Context context = (Context) obj3;
                SyncStateInfoCreator.n.a aVar = (SyncStateInfoCreator.n.a) obj2;
                SyncStateInfoCreator.n nVar = (SyncStateInfoCreator.n) obj;
                Intrinsics.checkNotNullParameter(context, "$context");
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                Intrinsics.checkNotNullParameter(nVar, "this$1");
                if (yt4.a((Activity) context)) {
                    kg8.H("SyncStateInfoCreator", 3, new SyncStateInfoCreator.n.a.b(context));
                    return;
                }
                do3.p((FragmentActivity) context, CloudUpgradeDialogFromType.FROM_BAR, null, null, null, 28);
                SyncStateInfoCreator.f(aVar.f13552a, nVar.f13551a, null, false);
                return;
            default:
                Bitmap bitmap = (Bitmap) obj3;
                ibl ibl = (ibl) obj2;
                ie7 ie7 = (ie7) obj;
                Intrinsics.checkNotNullParameter(ibl, "this$0");
                Intrinsics.checkNotNullParameter(ie7, "$callback");
                if (bitmap == null || bitmap.isRecycled()) {
                    ie7.a(false, true);
                    return;
                }
                r52 r52 = new r52(bitmap, false);
                r52.load();
                Job unused = BuildersKt__Builders_commonKt.launch$default(ibl, Dispatchers.getMain(), null, new zbl(ibl, r52, ie7, null), 2, null);
                return;
        }
    }
}
