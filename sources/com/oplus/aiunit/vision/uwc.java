package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.h;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class uwc {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoItemViewData f11004a;
    public final h b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;
    public final Boolean f;
    public final Boolean g;
    public final Boolean h;
    public final a i;
    public final AVController.LoadingState j;
    public final Boolean k;
    public final Boolean l;
    public final Integer m;
    public final NetworkMonitor.ConnectType n;
    public final Boolean o;
    public final FuncItem.State p;
    public final int q;

    public uwc() {
        this(0);
    }

    public static uwc b(uwc uwc, PhotoItemViewData photoItemViewData, h hVar, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, a aVar, AVController.LoadingState loadingState, Boolean bool7, Boolean bool8, Integer num, NetworkMonitor.ConnectType connectType, Boolean bool9, FuncItem.State state, int i, int i2) {
        PhotoItemViewData photoItemViewData2 = (i2 & 1) != 0 ? uwc.f11004a : photoItemViewData;
        h hVar2 = (i2 & 2) != 0 ? uwc.b : hVar;
        Boolean bool10 = (i2 & 4) != 0 ? uwc.c : bool;
        Boolean bool11 = (i2 & 8) != 0 ? uwc.d : bool2;
        Boolean bool12 = (i2 & 16) != 0 ? uwc.e : bool3;
        Boolean bool13 = (i2 & 32) != 0 ? uwc.f : bool4;
        Boolean bool14 = (i2 & 64) != 0 ? uwc.g : bool5;
        Boolean bool15 = (i2 & 128) != 0 ? uwc.h : bool6;
        a aVar2 = (i2 & 256) != 0 ? uwc.i : aVar;
        AVController.LoadingState loadingState2 = (i2 & 512) != 0 ? uwc.j : loadingState;
        Boolean bool16 = (i2 & 1024) != 0 ? uwc.k : bool7;
        Boolean bool17 = (i2 & 2048) != 0 ? uwc.l : bool8;
        Integer num2 = (i2 & 4096) != 0 ? uwc.m : num;
        NetworkMonitor.ConnectType connectType2 = (i2 & 8192) != 0 ? uwc.n : connectType;
        Boolean bool18 = (i2 & 16384) != 0 ? uwc.o : bool9;
        FuncItem.State state2 = (i2 & 32768) != 0 ? uwc.p : state;
        int i3 = (i2 & 65536) != 0 ? uwc.q : i;
        uwc.getClass();
        return new uwc(photoItemViewData2, hVar2, bool10, bool11, bool12, bool13, bool14, bool15, aVar2, loadingState2, bool16, bool17, num2, connectType2, bool18, state2, i3);
    }

    @Deprecated(message = "方法设置不合理，后续会删除此方法，并细化变更项加入MenuDependentData中")
    public final uwc a() {
        return b(this, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (this.q + 1) & 7, 65535);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uwc)) {
            return false;
        }
        uwc uwc = (uwc) obj;
        if (Intrinsics.areEqual(this.f11004a, uwc.f11004a) && Intrinsics.areEqual(this.b, uwc.b) && Intrinsics.areEqual(this.c, uwc.c) && Intrinsics.areEqual(this.d, uwc.d) && Intrinsics.areEqual(this.e, uwc.e) && Intrinsics.areEqual(this.f, uwc.f) && Intrinsics.areEqual(this.g, uwc.g) && Intrinsics.areEqual(this.h, uwc.h) && Intrinsics.areEqual(this.i, uwc.i) && this.j == uwc.j && Intrinsics.areEqual(this.k, uwc.k) && Intrinsics.areEqual(this.l, uwc.l) && Intrinsics.areEqual(this.m, uwc.m) && this.n == uwc.n && Intrinsics.areEqual(this.o, uwc.o) && this.p == uwc.p && this.q == uwc.q) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = 0;
        PhotoItemViewData photoItemViewData = this.f11004a;
        if (photoItemViewData == null) {
            i = 0;
        } else {
            i = photoItemViewData.hashCode();
        }
        int i17 = i * 31;
        h hVar = this.b;
        if (hVar == null) {
            i2 = 0;
        } else {
            i2 = hVar.hashCode();
        }
        int i18 = (i17 + i2) * 31;
        Boolean bool = this.c;
        if (bool == null) {
            i3 = 0;
        } else {
            i3 = bool.hashCode();
        }
        int i19 = (i18 + i3) * 31;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            i4 = 0;
        } else {
            i4 = bool2.hashCode();
        }
        int i20 = (i19 + i4) * 31;
        Boolean bool3 = this.e;
        if (bool3 == null) {
            i5 = 0;
        } else {
            i5 = bool3.hashCode();
        }
        int i21 = (i20 + i5) * 31;
        Boolean bool4 = this.f;
        if (bool4 == null) {
            i6 = 0;
        } else {
            i6 = bool4.hashCode();
        }
        int i22 = (i21 + i6) * 31;
        Boolean bool5 = this.g;
        if (bool5 == null) {
            i7 = 0;
        } else {
            i7 = bool5.hashCode();
        }
        int i23 = (i22 + i7) * 31;
        Boolean bool6 = this.h;
        if (bool6 == null) {
            i8 = 0;
        } else {
            i8 = bool6.hashCode();
        }
        int i24 = (i23 + i8) * 31;
        a aVar = this.i;
        if (aVar == null) {
            i9 = 0;
        } else {
            i9 = aVar.hashCode();
        }
        int i25 = (i24 + i9) * 31;
        AVController.LoadingState loadingState = this.j;
        if (loadingState == null) {
            i10 = 0;
        } else {
            i10 = loadingState.hashCode();
        }
        int i26 = (i25 + i10) * 31;
        Boolean bool7 = this.k;
        if (bool7 == null) {
            i11 = 0;
        } else {
            i11 = bool7.hashCode();
        }
        int i27 = (i26 + i11) * 31;
        Boolean bool8 = this.l;
        if (bool8 == null) {
            i12 = 0;
        } else {
            i12 = bool8.hashCode();
        }
        int i28 = (i27 + i12) * 31;
        Integer num = this.m;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i29 = (i28 + i13) * 31;
        NetworkMonitor.ConnectType connectType = this.n;
        if (connectType == null) {
            i14 = 0;
        } else {
            i14 = connectType.hashCode();
        }
        int i30 = (i29 + i14) * 31;
        Boolean bool9 = this.o;
        if (bool9 == null) {
            i15 = 0;
        } else {
            i15 = bool9.hashCode();
        }
        int i31 = (i30 + i15) * 31;
        FuncItem.State state = this.p;
        if (state != null) {
            i16 = state.hashCode();
        }
        return Integer.hashCode(this.q) + ((i31 + i16) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuDependentData(photoItemViewData=");
        sb.append(this.f11004a);
        sb.append(", menuPresent=");
        sb.append(this.b);
        sb.append(", isDownloadable=");
        sb.append(this.c);
        sb.append(", isSystemPlayerAvailable=");
        sb.append(this.d);
        sb.append(", isCasting=");
        sb.append(this.e);
        sb.append(", isLensEnabled=");
        sb.append(this.f);
        sb.append(", isCastingEnable=");
        sb.append(this.g);
        sb.append(", isOliveEnable=");
        sb.append(this.h);
        sb.append(", pageOperationState=");
        sb.append(this.i);
        sb.append(", playerState=");
        sb.append(this.j);
        sb.append(", isAllowSplitAsNewInstance=");
        sb.append(this.k);
        sb.append(", suppressMenuIconShow=");
        sb.append(this.l);
        sb.append(", executingActionSum=");
        sb.append(this.m);
        sb.append(", networkConnectType=");
        sb.append(this.n);
        sb.append(", networkIsValidated=");
        sb.append(this.o);
        sb.append(", googlePassScanState=");
        sb.append(this.p);
        sb.append(", anonChanges=");
        return kj1.a(sb, this.q, ')');
    }

    public /* synthetic */ uwc(int i) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0);
    }

    public uwc(PhotoItemViewData photoItemViewData, h hVar, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, a aVar, AVController.LoadingState loadingState, Boolean bool7, Boolean bool8, Integer num, NetworkMonitor.ConnectType connectType, Boolean bool9, FuncItem.State state, int i) {
        this.f11004a = photoItemViewData;
        this.b = hVar;
        this.c = bool;
        this.d = bool2;
        this.e = bool3;
        this.f = bool4;
        this.g = bool5;
        this.h = bool6;
        this.i = aVar;
        this.j = loadingState;
        this.k = bool7;
        this.l = bool8;
        this.m = num;
        this.n = connectType;
        this.o = bool9;
        this.p = state;
        this.q = i;
    }
}
