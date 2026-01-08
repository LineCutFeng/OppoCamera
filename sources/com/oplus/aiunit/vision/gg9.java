package com.oplus.aiunit.vision;

import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.okhttp.extension.gslbconfig.GslbEntity;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GslbLogic.kt */
/* loaded from: classes6.dex */
public final class gg9 {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f4570a;

    /* compiled from: GslbLogic.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function1<List<? extends GslbEntity>, Unit> {
        final /* synthetic */ qx9 $heyCenter;
        final /* synthetic */ gg9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gg9 gg9, qx9 qx9) {
            super(1);
            this.this$0 = gg9;
            this.$heyCenter = qx9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends GslbEntity> list) {
            invoke((List<GslbEntity>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<GslbEntity> list) {
            eg9 eg9;
            Intrinsics.checkNotNullParameter(list, "it");
            gg9 gg9 = this.this$0;
            qx9 qx9 = this.$heyCenter;
            gg9.getClass();
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(qx9, "heyCenter");
            Intrinsics.checkNotNullParameter(list, "list");
            ArrayList arrayList = new ArrayList();
            for (GslbEntity gslbEntity : list) {
                try {
                    for (String str : StringsKt__StringsKt.split$default(gslbEntity.a(), new String[]{Constants.DataMigration.SPLIT_TAG}, false, 0, 6, (Object) null)) {
                        for (String str2 : StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null)) {
                            Long.parseLong(str2);
                        }
                    }
                    arrayList.add(gslbEntity);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            Intrinsics.checkNotNullParameter(arrayList, "list");
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GslbEntity gslbEntity2 = (GslbEntity) it.next();
                if (copyOnWriteArrayList.size() == 0) {
                    copyOnWriteArrayList.add(gslbEntity2);
                } else {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        GslbEntity gslbEntity3 = (GslbEntity) it2.next();
                        if (Intrinsics.areEqual(gslbEntity2.b(), gslbEntity3.b())) {
                            StringBuilder a2 = d61.a(gslbEntity3.a(), ';');
                            a2.append(gslbEntity2.a());
                            gslbEntity3.c(a2.toString());
                        } else {
                            copyOnWriteArrayList.add(gslbEntity2);
                        }
                    }
                }
            }
            Iterator it3 = copyOnWriteArrayList.iterator();
            while (it3.hasNext()) {
                GslbEntity gslbEntity4 = (GslbEntity) it3.next();
                s0a s0a = (s0a) qx9.b(m0a.class);
                if (!(s0a == null || (eg9 = (eg9) s0a.e.getValue()) == null)) {
                    eg9.a(gslbEntity4.b(), gslbEntity4.a());
                }
            }
        }
    }

    public final void a(CloudConfigCtrl cloudConfigCtrl, qx9 qx9) {
        Intrinsics.checkNotNullParameter(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkNotNullParameter(qx9, "heyCenter");
        if (!this.f4570a) {
            synchronized (this) {
                if (!this.f4570a) {
                    this.f4570a = true;
                    Unit unit = Unit.INSTANCE;
                    ((lg9) cloudConfigCtrl.create(lg9.class)).a().subscribe(new a(this, qx9));
                }
            }
        }
    }
}
