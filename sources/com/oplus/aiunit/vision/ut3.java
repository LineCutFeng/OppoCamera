package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.ocloudsync.StatusType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncStatusCache.kt */
@SourceDebugExtension({"SMAP\nCloudSyncStatusCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncStatusCache.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/CloudSyncStatusCache\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,136:1\n13309#2,2:137\n*S KotlinDebug\n*F\n+ 1 CloudSyncStatusCache.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/CloudSyncStatusCache\n*L\n52#1:137,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ut3 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10966a;
    public final HashMap<StatusType, Integer> b = new HashMap<>();

    public ut3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10966a = context;
    }

    public final int a(StatusType statusType) {
        Integer num;
        Integer num2;
        synchronized (this) {
            num = this.b.get(statusType);
        }
        if (num != null) {
            return num.intValue();
        }
        b();
        synchronized (this) {
            num2 = this.b.get(statusType);
        }
        if (num2 != null) {
            return num2.intValue();
        }
        return 0;
    }

    public final void b() {
        kg8.b("CloudSyncStatusCache", 3, "initStatus");
        StatusType[] values = StatusType.values();
        for (StatusType statusType : values) {
            c(statusType, r8j.d(this.f10966a, "cloudSyncStatus", statusType.getSPKey(), statusType.defaultValue));
        }
    }

    public final void c(StatusType statusType, int i) {
        kg8.b("CloudSyncStatusCache", 3, "putMemoryCache, type = " + statusType + ", value = " + i);
        if (statusType.cacheable) {
            synchronized (this) {
                this.b.put(statusType, Integer.valueOf(i));
            }
        }
    }
}
