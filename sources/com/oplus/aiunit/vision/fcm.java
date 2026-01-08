package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineModel.kt */
/* loaded from: classes9.dex */
public final class fcm extends ux1 {
    public boolean c;
    public final boolean d;

    /* compiled from: TimelineModel.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<? extends qlc>> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $start;
        final /* synthetic */ fcm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fcm fcm, int i, int i2) {
            super(0);
            this.this$0 = fcm;
            this.$start = i;
            this.$count = i2;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.qlc>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends qlc> invoke() {
            fcm fcm = this.this$0;
            if (!fcm.c) {
                return fcm.super.getItems(this.$start, this.$count);
            }
            int count = fcm.getCount() - this.$start;
            int i = this.$count;
            return CollectionsKt.reversed(fcm.super.getItems(count - i, i));
        }
    }

    /* compiled from: TimelineModel.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Bundle> {
        final /* synthetic */ fcm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fcm fcm) {
            super(0);
            this.this$0 = fcm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bundle invoke() {
            return fcm.super.getSpecifiedCount();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fcm(String str, fue fue, boolean z, boolean z2) {
        super(fue, str, false);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(fue, "path");
        this.c = z;
        this.d = z2;
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final List<fue> getAllPath() {
        if (this.c) {
            return CollectionsKt.reversed(super.getAllPath());
        }
        return super.getAllPath();
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final int getIndexOfItem(fue fue, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(fue, "path");
        if (!this.c) {
            return super.getIndexOfItem(fue, i);
        }
        if (i == -1) {
            i2 = -1;
        } else {
            i2 = (getCount() - i) - 1;
        }
        int indexOfItem = super.getIndexOfItem(fue, i2);
        if (indexOfItem == -1) {
            return -1;
        }
        return -1 + (getCount() - indexOfItem);
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final int getIndexOfItemOffset(int i, fue fue, int i2) {
        if (!this.c) {
            return super.getIndexOfItemOffset(i, fue, i2);
        }
        int indexOfItemOffset = super.getIndexOfItemOffset(i, fue, i2);
        if (indexOfItemOffset == -1) {
            return -1;
        }
        return -1 + (getCount() - indexOfItemOffset);
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final List<qlc> getItems(int i, int i2) {
        return (List) qi8.b("getItems[" + i + ", " + i2 + ']', new a(this, i, i2));
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final Bundle getSpecifiedCount() {
        return (Bundle) qi8.b("getSpecifiedCount", new b(this));
    }

    @Override // com.oplus.aiunit.vision.yv8
    public final void setOrderInternal(boolean z) {
        shc shc;
        shc mediaSet = getMediaSet();
        Unit unit = null;
        if (mediaSet instanceof shc) {
            shc = mediaSet;
        } else {
            shc = null;
        }
        if (shc != null) {
            shc.D0(" CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC");
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            super.setOrderInternal(z);
        }
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final void setPositiveOrder(boolean z) {
        if (this.d) {
            this.c = z;
        }
    }
}
