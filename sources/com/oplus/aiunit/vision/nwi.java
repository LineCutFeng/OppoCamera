package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ResolveInfoModel.kt */
@SourceDebugExtension({"SMAP\nResolveInfoModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResolveInfoModel.kt\ncom/oplus/gallery/sharepage/model/ResolveInfoModelImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,297:1\n1747#2,3:298\n1747#2,3:301\n*S KotlinDebug\n*F\n+ 1 ResolveInfoModel.kt\ncom/oplus/gallery/sharepage/model/ResolveInfoModelImpl\n*L\n168#1:298,3\n214#1:301,3\n*E\n"})
/* loaded from: classes10.dex */
public final class nwi {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f7815a = LazyKt.lazy(d.INSTANCE);
    public final Lazy b = LazyKt.lazy(new c(this));
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public Intent e;

    /* compiled from: ResolveInfoModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(ShareUtils.g());
        }
    }

    /* compiled from: ResolveInfoModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ nwi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(nwi nwi) {
            super(0);
            this.this$0 = nwi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean bool;
            this.this$0.getClass();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String d = y11.f.d();
            String[] strArr = ShareUtils.f13714a;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(d, "packageName");
            Intrinsics.checkNotNullParameter("support_oshare_export", "metaDataKey");
            try {
                Result.Companion companion = Result.Companion;
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(d, 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                Bundle bundle = applicationInfo.metaData;
                bool = Result.m99constructorimpl(bundle != null ? Boolean.valueOf(bundle.getBoolean("support_oshare_export")) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                bool = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(bool);
            if (r1 != null) {
                kg8.s("ShareUtils", 3, null, new h9k(r1), 4);
            }
            Boolean bool2 = Boolean.FALSE;
            if (Result.m105isFailureimpl(bool)) {
                bool = bool2;
            }
            boolean areEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
            boolean z = true;
            boolean z2 = !ShareUtils.h();
            if (!areEqual || !z2) {
                z = false;
            }
            StringBuilder b = nx9.b("checkNeedReplaceIOS2Oshare hasMetadata: ", areEqual, ", isExport ", z2, ", result ");
            b.append(z);
            kg8.b("ResolveInfoModel", 3, b.toString());
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: ResolveInfoModel.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ nwi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(nwi nwi) {
            super(0);
            this.this$0 = nwi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((ShareUtils.OShareShowType) this.this$0.f7815a.getValue()) == ShareUtils.OShareShowType.SHOW_IN_APP_LIST);
        }
    }

    /* compiled from: ResolveInfoModel.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<ShareUtils.OShareShowType> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ShareUtils.OShareShowType invoke() {
            return ShareUtils.e();
        }
    }

    public static boolean b(ResolveInfo resolveInfo) {
        if (!Intrinsics.areEqual(resolveInfo.activityInfo.name, "com.oplus.oshare.ui.IOSShareActivity") || (!Intrinsics.areEqual(resolveInfo.activityInfo.packageName, "com.coloros.oshare") && !Intrinsics.areEqual(resolveInfo.activityInfo.packageName, "com.oneplus.oshare"))) {
            return false;
        }
        return true;
    }

    public static boolean c(ResolveInfo resolveInfo) {
        if ((Intrinsics.areEqual(resolveInfo.activityInfo.name, "com.coloros.oshare.ui.ShareActivity") || Intrinsics.areEqual(resolveInfo.activityInfo.name, "com.oplus.oshare.ui.ShareActivity")) && Intrinsics.areEqual(resolveInfo.activityInfo.packageName, y11.f.d())) {
            return true;
        }
        return false;
    }

    public final void a(ArrayList arrayList) {
        boolean z;
        ResolveInfo d2;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (c((ResolveInfo) it.next())) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!z && (d2 = ShareUtils.d(this.e)) != null) {
            arrayList.add(d2);
        }
        u4c.a("checkAndAddOShareComponent hasOShareComponent ", z, "ResolveInfoModel", 3);
    }

    public final void d(ArrayList arrayList) {
        u4c.a("removeOShareComponent ", CollectionsKt.removeAll((List) arrayList, (Function1) new qwi(this)), "ResolveInfoModel", 3);
    }

    @WorkerThread
    public final ArrayList e(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        ResolveInfo resolveInfo = null;
        if (intent == null) {
            kg8.K("ResolveInfoModel", "getSortedResolveInfo: originIntent is null", null);
            return new ArrayList();
        }
        this.e = intent;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            kg8.c("ResolveInfoModel", 3, rwi.INSTANCE);
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(queryIntentActivities, "queryIntentActivities(...)");
        arrayList.addAll(queryIntentActivities);
        Lazy lazy = this.b;
        boolean booleanValue = ((Boolean) lazy.getValue()).booleanValue();
        Lazy lazy2 = this.c;
        Lazy lazy3 = this.d;
        if (booleanValue) {
            d(arrayList);
            if (!((Boolean) lazy3.getValue()).booleanValue() || ((Boolean) lazy2.getValue()).booleanValue()) {
                boolean removeAll = CollectionsKt.removeAll((List) arrayList, (Function1) new owi(this));
                kg8.b("ResolveInfoModel", 3, "removeIOSComponent " + removeAll);
                a(arrayList);
            } else {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (b((ResolveInfo) it.next())) {
                                z = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (!z) {
                    a(arrayList);
                }
            }
        } else {
            d(arrayList);
            if (a71.b(context)) {
                Intent intent2 = this.e;
                if (intent2 != null) {
                    int i = SendByNearbyShare.o;
                    resolveInfo = SendByNearbyShare.a.a(context, intent2);
                }
                if (resolveInfo != null) {
                    u4c.a("removeNearbyShareInfoIfNeed removeResult ", arrayList.removeIf(new mwi(new pwi(resolveInfo), 0)), "ResolveInfoModel", 3);
                }
            }
        }
        k6k.a(context, arrayList);
        kg8.b("ResolveInfoModel", 3, "sortedResolveInfoFromPMS oshareShowInApp " + ((Boolean) lazy.getValue()).booleanValue() + ", iosShowInApp " + ((Boolean) lazy3.getValue()).booleanValue() + ", isNeedHideIOSAndShowOShare " + ((Boolean) lazy2.getValue()).booleanValue() + ' ');
        return arrayList;
    }
}
