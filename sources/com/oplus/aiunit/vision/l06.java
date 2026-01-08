package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nv1;
import com.oplus.aiunit.vision.xck;
import com.oplus.sharealbum.bean.ActivityItem;
import com.oplus.sharealbum.bean.InviteMsg;
import com.oplus.sharealbum.bean.QueryActivityResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: SharedAlbumDynamicViewModel.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumDynamicViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumDynamicViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/DynamicReloadTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1864#2,3:232\n1855#2,2:235\n*S KotlinDebug\n*F\n+ 1 SharedAlbumDynamicViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/DynamicReloadTask\n*L\n213#1:232,3\n225#1:235,2\n*E\n"})
/* loaded from: classes10.dex */
public final class l06 extends kpi<n06> {
    public final ick b;
    public QueryActivityResponse c;
    public boolean d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l06(ick ick) {
        super(0);
        Intrinsics.checkNotNullParameter(ick, "repository");
        this.b = ick;
    }

    @Override // com.oplus.aiunit.vision.kpi
    public final void b(nv1.b bVar, nv1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "successCallback");
        Intrinsics.checkNotNullParameter(bVar, "errorCallback");
        j06 j06 = new j06(this, aVar);
        k06 k06 = new k06(bVar);
        ick ick = this.b;
        ick.getClass();
        Intrinsics.checkNotNullParameter(j06, "successCallback");
        Intrinsics.checkNotNullParameter(k06, "errorCallback");
        String str = xck.b;
        QueryActivityResponse queryActivityResponse = (QueryActivityResponse) BuildersKt__BuildersKt.runBlocking$default(null, new hck(ick, (cma) xck.b.a().a(), null), 1, null);
        if (queryActivityResponse == null) {
            k06.invoke((k06) -1, (int) "");
        } else {
            j06.invoke((j06) queryActivityResponse);
        }
    }

    public final ArrayList d(boolean z) {
        List<InviteMsg> list;
        boolean z2;
        List<ActivityItem> activities;
        List<InviteMsg> msgs;
        List<InviteMsg> msgs2;
        this.d = z;
        ArrayList arrayList = new ArrayList();
        QueryActivityResponse queryActivityResponse = this.c;
        if (queryActivityResponse != null) {
            list = queryActivityResponse.getMsgs();
        } else {
            list = null;
        }
        List<InviteMsg> list2 = list;
        int i = 0;
        if (list2 == null || list2.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            arrayList.add(new dim());
            QueryActivityResponse queryActivityResponse2 = this.c;
            if (queryActivityResponse2 != null && (msgs2 = queryActivityResponse2.getMsgs()) != null) {
                int i2 = 0;
                for (Object obj : msgs2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(new e9b((InviteMsg) obj));
                    if (!z) {
                        break;
                    }
                    i2 = i3;
                }
            }
            QueryActivityResponse queryActivityResponse3 = this.c;
            if (!(queryActivityResponse3 == null || (msgs = queryActivityResponse3.getMsgs()) == null)) {
                i = msgs.size();
            }
            if (i > 1) {
                arrayList.add(new df7(z));
            }
        }
        QueryActivityResponse queryActivityResponse4 = this.c;
        if (!(queryActivityResponse4 == null || (activities = queryActivityResponse4.getActivities()) == null)) {
            for (ActivityItem activityItem : activities) {
                arrayList.add(new du(activityItem));
            }
        }
        return arrayList;
    }
}
