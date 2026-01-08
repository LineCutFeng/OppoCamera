package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainTabGroupReloadTask.kt */
/* loaded from: classes8.dex */
public abstract class z4c extends cu1<tf0<?>, pg0, z4c> {
    public int p;
    public final String q = "MainTabGroupReloadTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z4c(int i, a<tf0<?>> aVar, bu1<tf0<?>, pg0> bu1, boolean z, jpi<tf0<?>, pg0, z4c> jpi) {
        super(aVar, bu1, z, jpi);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(bu1, "reloadInfo");
        this.p = i;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final int d() {
        return this.p;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final void j(int i) {
        this.p = i;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.obb' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.obb, int, java.lang.Object, long] */
    @Override // com.oplus.aiunit.vision.cu1
    public final obb<tf0<?>> o(obb<tf0<?>> obb, int i, tf0<?> tf0, long j) {
        tf0<?> tf02;
        tf0<?> tf03 = tf0;
        Intrinsics.checkNotNullParameter(tf03, MapController.ITEM_LAYER_TAG);
        if (obb != null) {
            tf02 = obb.b;
        } else {
            tf02 = null;
        }
        if (Intrinsics.areEqual(tf02, tf03)) {
            return obb;
        }
        return new obb<>(i, j, j, tf03);
    }

    @Override // com.oplus.aiunit.vision.cu1
    public final String q() {
        return this.q;
    }
}
