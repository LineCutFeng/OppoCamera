package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.recyclerview.widget.DiffUtil;
import com.baidu.platform.comapi.map.MapController;
import com.customer.feedback.sdk.model.RequestData;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoReloadTask.kt */
/* loaded from: classes7.dex */
public abstract class otg extends vh0 {
    public static final b u = new b(-1, -1, -1, null);
    public final Function2<qlc, Integer, vbb> t;

    /* compiled from: PhotoReloadTask.kt */
    /* loaded from: classes7.dex */
    public static final class a extends BaseReloadTask.DiffCallback<qlc> {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList, ArrayList arrayList2) {
            super(arrayList, arrayList2);
            Intrinsics.checkNotNullParameter(arrayList, "oldList");
            Intrinsics.checkNotNullParameter(arrayList2, "newList");
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback, androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            String str;
            boolean z;
            boolean z2;
            obb obb = (obb) this.f13730a.get(i);
            obb obb2 = (obb) this.b.get(i2);
            if (!(obb instanceof b) || !(obb2 instanceof b)) {
                return true;
            }
            b bVar = (b) obb2;
            b bVar2 = (b) obb;
            if (bVar2 != null) {
                bVar.getClass();
                str = bVar2.e;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(bVar.e, str) && bVar.f == bVar2.f && Intrinsics.areEqual(bVar.g, bVar2.g) && bVar.h == bVar2.h && bVar.i == bVar2.i && bVar.j == bVar2.j) {
                long j = bVar.l;
                long j2 = bVar2.l;
                if (j != j2) {
                    if ((j & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS) != (j2 & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z = true;
                        if (!z && Intrinsics.areEqual(bVar.k, bVar2.k)) {
                            return true;
                        }
                    }
                }
                z = false;
                if (!z) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask.DiffCallback, com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback, androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areItemsTheSame(int i, int i2) {
            obb obb = (obb) this.f13730a.get(i);
            obb obb2 = (obb) this.b.get(i2);
            if (!(obb instanceof b) || !(obb2 instanceof b)) {
                return super.areItemsTheSame(i, i2);
            }
            if (Intrinsics.areEqual(((b) obb2).e, ((b) obb).e) || obb.b == 0) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: PhotoReloadTask.kt */
    /* loaded from: classes7.dex */
    public static final class b extends obb<qlc> {
        public final String e;
        public final int f;
        public final String g;
        public final long h;
        public final int i;
        public final boolean j;
        public final Boolean k;
        public final long l;

        public b(int i, long j, long j2, qlc qlc) {
            super(i, j, j2, qlc);
            String str;
            int i2;
            String str2;
            long j3;
            int i3;
            boolean z;
            Bundle N;
            fue fue;
            Boolean bool = null;
            if (qlc == null || (fue = qlc.b) == null) {
                str = null;
            } else {
                str = fue.toString();
            }
            String str3 = "";
            this.e = str == null ? str3 : str;
            if (qlc != null) {
                i2 = qlc.F();
            } else {
                i2 = 0;
            }
            this.f = i2;
            if (qlc != null) {
                str2 = qlc.w();
            } else {
                str2 = null;
            }
            this.g = str2 != null ? str2 : str3;
            long j4 = 0;
            if (qlc != null) {
                j3 = qlc.x();
            } else {
                j3 = 0;
            }
            this.h = j3;
            if (qlc != null) {
                i3 = qlc.K();
            } else {
                i3 = 0;
            }
            this.i = i3;
            if (qlc != null) {
                z = qlc.a0();
            } else {
                z = false;
            }
            this.j = z;
            if (!(qlc == null || (N = qlc.N(new Bundle())) == null || !N.containsKey("key_shared_thumbnail_downloaded"))) {
                bool = Boolean.valueOf(N.getBoolean("key_shared_thumbnail_downloaded", false));
            }
            this.k = bool;
            this.l = qlc != null ? qlc.Q() : j4;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.qlc, ? super java.lang.Integer, ? extends com.oplus.aiunit.vision.vbb> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public otg(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, boolean z, int i, fu1<qlc, vbb> fu1, BaseReloadTask.a<qlc, vbb> aVar2, Function2<? super qlc, ? super Integer, ? extends vbb> function2) {
        super(aVar, fu1, z, aVar2, i);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        Intrinsics.checkNotNullParameter(aVar2, "reloadCallback");
        Intrinsics.checkNotNullParameter(function2, "viewDataCreator");
        this.t = function2;
    }

    @Override // com.oplus.aiunit.vision.vh0, com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask
    public final String t() {
        return "PhotoReloadTask";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask
    public final DiffUtil.Callback v(ArrayList arrayList, ArrayList arrayList2) {
        Intrinsics.checkNotNullParameter(arrayList, "oldList");
        Intrinsics.checkNotNullParameter(arrayList2, "newList");
        return new a(arrayList, arrayList2);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask
    public final obb w() {
        return u;
    }

    @Override // com.oplus.aiunit.vision.vh0
    public final vbb x(int i, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        return this.t.invoke(qlc, Integer.valueOf(i));
    }

    @Override // com.oplus.aiunit.vision.vh0
    public final obb y(int i, long j, long j2, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        return new b(i, j, j2, qlc);
    }
}
